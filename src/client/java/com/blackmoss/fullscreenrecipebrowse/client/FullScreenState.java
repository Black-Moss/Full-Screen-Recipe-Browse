package com.blackmoss.fullscreenrecipebrowse.client;

public final class FullScreenState {
    private static boolean active;

    public static boolean isActive() {
        return active;
    }

    public static void setActive(boolean value) {
        active = value;
    }
}
