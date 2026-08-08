package com.qa.enums;

public enum AppType {
    WDIO_DEMO("wdio"),
    SETTINGS("settings");

    private final String value;

    AppType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
