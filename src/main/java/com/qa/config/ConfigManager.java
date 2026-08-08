package com.qa.config;

import org.aeonbits.owner.ConfigCache;

/**
 * ConfigManager — thread-safe singleton wrapper for FrameworkConfig.
 * Usage: ConfigManager.getConfig().platform()
 */
public final class ConfigManager {

    private ConfigManager() {}

    public static FrameworkConfig getConfig() {
        return ConfigCache.getOrCreate(FrameworkConfig.class);
    }
}
