package com.qa.core.driver;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.qa.exceptions.FrameworkException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Loads and parses devices.json to provide platform-specific device configurations.
 * Supports indexed access for parallel test execution where each thread picks a device.
 */
public class DeviceConfigLoader {

    private static final Logger log = LogManager.getLogger(DeviceConfigLoader.class);
    private static final String DEVICES_JSON_PATH = "src/main/resources/configs/devices.json";
    private static final ObjectMapper mapper = new ObjectMapper();

    private DeviceConfigLoader() {}

    /**
     * Returns a list of all device configs for the given platform.
     *
     * @param platform "android" or "ios"
     * @return List of DeviceConfig objects
     */
    public static List<DeviceConfig> getDevices(String platform) {
        List<DeviceConfig> devices = new ArrayList<>();
        try {
            File file = new File(DEVICES_JSON_PATH);
            if (!file.exists()) {
                throw new FrameworkException("devices.json not found at: " + DEVICES_JSON_PATH);
            }
            JsonNode root = mapper.readTree(file);
            JsonNode platformNode = root.get(platform.toLowerCase());
            if (platformNode == null || !platformNode.isArray()) {
                throw new FrameworkException("No devices defined for platform: " + platform);
            }
            for (JsonNode node : platformNode) {
                devices.add(mapper.treeToValue(node, DeviceConfig.class));
            }
            log.info("Loaded {} device(s) for platform: {}", devices.size(), platform);
        } catch (IOException e) {
            throw new FrameworkException("Failed to parse devices.json", e);
        }
        return devices;
    }

    /**
     * Returns a specific device by index for parallel execution.
     * Each parallel thread is assigned an index (0-based).
     *
     * @param platform    "android" or "ios"
     * @param deviceIndex index of the device to pick
     * @return DeviceConfig for the specified index
     */
    public static DeviceConfig getDevice(String platform, int deviceIndex) {
        List<DeviceConfig> devices = getDevices(platform);
        if (deviceIndex >= devices.size()) {
            log.warn("Device index {} out of range, defaulting to index 0", deviceIndex);
            deviceIndex = 0;
        }
        DeviceConfig device = devices.get(deviceIndex);
        log.info("Selected device [{}]: {} ({})", deviceIndex, device.getDeviceName(), device.getUdid());
        return device;
    }

    /**
     * Returns the first available device for the platform (default for single execution).
     */
    public static DeviceConfig getDefaultDevice(String platform) {
        return getDevice(platform, 0);
    }
}
