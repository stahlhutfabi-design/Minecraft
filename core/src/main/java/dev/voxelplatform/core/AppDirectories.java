package dev.voxelplatform.core;

import java.nio.file.Files;
import java.nio.file.Path;

public record AppDirectories(
        Path root,
        Path config,
        Path data,
        Path cache,
        Path logs,
        Path profiles,
        Path downloads,
        Path runtimes,
        Path servers
) {
    public static AppDirectories fromSystem() {
        String os = System.getProperty("os.name").toLowerCase();
        String userHome = System.getProperty("user.home");
        Path root;

        if (os.contains("win")) {
            root = Path.of(System.getenv().getOrDefault("APPDATA", userHome), "VoxelPlatform");
        } else if (os.contains("mac")) {
            root = Path.of(userHome, "Library", "Application Support", "VoxelPlatform");
        } else {
            root = Path.of(System.getenv().getOrDefault("XDG_DATA_HOME", Path.of(userHome, ".local", "share").toString()),
                    "VoxelPlatform");
        }

        Path config = os.contains("win")
                ? Path.of(System.getenv().getOrDefault("APPDATA", userHome), "VoxelPlatform")
                : Path.of(System.getenv().getOrDefault("XDG_CONFIG_HOME", Path.of(userHome, ".config").toString()),
                        "VoxelPlatform");

        AppDirectories directories = new AppDirectories(
                root,
                config,
                root,
                root.resolve("cache"),
                root.resolve("logs"),
                root.resolve("profiles"),
                root.resolve("downloads"),
                root.resolve("runtimes"),
                root.resolve("servers")
        );
        directories.create();
        return directories;
    }

    public void create() {
        for (Path path : new Path[]{root, config, data, cache, logs, profiles, downloads, runtimes, servers}) {
            try {
                Files.createDirectories(path);
            } catch (Exception exception) {
                throw new IllegalStateException("Could not create application directory: " + path, exception);
            }
        }
    }
}
