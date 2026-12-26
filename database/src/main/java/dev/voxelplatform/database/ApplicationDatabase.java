package dev.voxelplatform.database;

import dev.voxelplatform.core.AppDirectories;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public final class ApplicationDatabase implements AutoCloseable {
    private final Connection connection;

    public ApplicationDatabase(AppDirectories directories) {
        try {
            this.connection = DriverManager.getConnection(
                    "jdbc:sqlite:" + directories.data().resolve("voxel-platform.db"));
            initializeSchema();
        } catch (SQLException exception) {
            throw new IllegalStateException("Could not open application database", exception);
        }
    }

    private void initializeSchema() throws SQLException {
        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS settings (
                        key TEXT PRIMARY KEY,
                        value TEXT NOT NULL
                    )
                    """);
            statement.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS profiles (
                        id TEXT PRIMARY KEY,
                        name TEXT NOT NULL,
                        minecraft_version TEXT,
                        loader TEXT,
                        loader_version TEXT,
                        directory TEXT NOT NULL,
                        created_at TEXT NOT NULL,
                        updated_at TEXT NOT NULL
                    )
                    """);
            statement.executeUpdate("""
                    CREATE TABLE IF NOT EXISTS downloads (
                        id TEXT PRIMARY KEY,
                        url TEXT NOT NULL,
                        destination TEXT NOT NULL,
                        status TEXT NOT NULL,
                        total_bytes INTEGER,
                        downloaded_bytes INTEGER NOT NULL DEFAULT 0,
                        checksum TEXT,
                        error TEXT,
                        created_at TEXT NOT NULL,
                        updated_at TEXT NOT NULL
                    )
                    """);
        }
    }

    public Connection connection() {
        return connection;
    }

    @Override
    public void close() {
        try {
            connection.close();
        } catch (SQLException exception) {
            throw new IllegalStateException("Could not close application database", exception);
        }
    }
}
