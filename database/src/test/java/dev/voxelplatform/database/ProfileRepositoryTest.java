package dev.voxelplatform.database;

import dev.voxelplatform.core.AppDirectories;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ProfileRepositoryTest {
    @Test
    void createsAndListsIndependentProfile() throws Exception {
        AppDirectories directories = AppDirectories.fromSystem();
        try (ApplicationDatabase database = new ApplicationDatabase(directories)) {
            ProfileRepository repository = new ProfileRepository(database, directories.profiles());
            Profile profile = repository.create("Test Fabric", "1.21.4", "Fabric", "0.16.9");
            assertEquals(1, repository.list().stream()
                    .filter(item -> item.id().equals(profile.id()))
                    .count());
            assertTrue(Files.isDirectory(directories.profiles().resolve(profile.id())));
            repository.delete(profile.id());
        }
    }
}
