package dev.voxelplatform.core;

public enum Platform {
    WINDOWS,
    MACOS,
    LINUX,
    UNKNOWN;

    public static Platform current() {
        String os = System.getProperty("os.name").toLowerCase();
        if (os.contains("win")) return WINDOWS;
        if (os.contains("mac")) return MACOS;
        if (os.contains("nux")) return LINUX;
        return UNKNOWN;
    }
}
