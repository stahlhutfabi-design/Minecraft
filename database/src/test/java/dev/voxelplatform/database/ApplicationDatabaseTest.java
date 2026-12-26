package dev.voxelplatform.database;

import dev.voxelplatform.core.AppDirectories;
import org.junit.jupiter.api.Test;

import java.sql.ResultSet;

import static org.junit.jupiter.api.Assertions.assertTrue;

class ApplicationDatabaseTest {
    @Test
    void initializesSchema() throws Exception {
        try (ApplicationDatabase database = new ApplicationDatabase(AppDirectories.fromSystem())) {
            ResultSet tables = database.connection().getMetaData().getTables(
                    null, null, "profiles", null);
            assertTrue(tables.next());
        }
    }
}
