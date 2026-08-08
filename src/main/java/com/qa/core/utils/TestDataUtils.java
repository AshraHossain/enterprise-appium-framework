package com.qa.core.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.qa.exceptions.FrameworkException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.IOException;

/**
 * TestDataUtils — reads test data from JSON files in src/test/resources/testdata/.
 */
public class TestDataUtils {

    private static final Logger log = LogManager.getLogger(TestDataUtils.class);
    private static final ObjectMapper mapper = new ObjectMapper();
    private static final String TESTDATA_DIR = "src/test/resources/testdata/";

    private TestDataUtils() {}

    public static JsonNode getTestData(String fileName) {
        try {
            File file = new File(TESTDATA_DIR + fileName);
            if (!file.exists()) {
                throw new FrameworkException("Test data file not found: " + file.getAbsolutePath());
            }
            log.info("Loading test data: {}", fileName);
            return mapper.readTree(file);
        } catch (IOException e) {
            throw new FrameworkException("Failed to parse test data: " + fileName, e);
        }
    }

    public static String getString(String fileName, String key) {
        return getTestData(fileName).get(key).asText();
    }

    public static int getInt(String fileName, String key) {
        return getTestData(fileName).get(key).asInt();
    }

    public static boolean getBoolean(String fileName, String key) {
        return getTestData(fileName).get(key).asBoolean();
    }
}
