package dev.voxelplatform.core;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppDirectoriesTest {
    @Test
    void createsApplicationDirectories() {
        AppDirectories directories = AppDirectories.fromSystem();
        assertTrue(directories.root().toFile().isDirectory());
        assertTrue(directories.config().toFile().isDirectory());
        assertTrue(directories.profiles().toFile().isDirectory());
        assertTrue(directories.runtimes().toFile().isDirectory());
        assertTrue(directories.servers().toFile().isDirectory());
    }

    @Test
    void identifiesCurrentPlatform() {
        assertNotEquals(Platform.UNKNOWN, Platform.current());
    }
}
