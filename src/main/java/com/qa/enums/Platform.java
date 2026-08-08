package com.qa.enums;

public enum Platform {
    ANDROID("android"),
    IOS("ios");

    private final String value;

    Platform(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static Platform fromString(String text) {
        for (Platform p : Platform.values()) {
            if (p.value.equalsIgnoreCase(text)) return p;
        }
        throw new IllegalArgumentException("Unknown platform: " + text);
    }
}
