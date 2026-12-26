package dev.voxelplatform.database;

import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public final class ProfileRepository {
    private final ApplicationDatabase database;
    private final Path profilesRoot;

    public ProfileRepository(ApplicationDatabase database, Path profilesRoot) {
        this.database = database;
        this.profilesRoot = profilesRoot;
    }

    public Profile create(String name, String minecraftVersion, String loader, String loaderVersion)
            throws SQLException, IOException {
        String id = UUID.randomUUID().toString();
        Path directory = profilesRoot.resolve(id);
        Files.createDirectories(directory);

        String sql = """
                INSERT INTO profiles
                (id,name,minecraft_version,loader,loader_version,directory,created_at,updated_at)
                VALUES (?,?,?,?,?,?,?,?)
                """;
        try (PreparedStatement statement = database.connection().prepareStatement(sql)) {
            String now = Instant.now().toString();
            statement.setString(1, id);
            statement.setString(2, name);
            statement.setString(3, minecraftVersion);
            statement.setString(4, loader);
            statement.setString(5, loaderVersion);
            statement.setString(6, directory.toString());
            statement.setString(7, now);
            statement.setString(8, now);
            statement.executeUpdate();
        }
        return new Profile(id, name, minecraftVersion, loader, loaderVersion, directory.toString());
    }

    public List<Profile> list() throws SQLException {
        List<Profile> profiles = new ArrayList<>();
        try (Statement statement = database.connection().createStatement();
             ResultSet result = statement.executeQuery("""
                     SELECT id,name,minecraft_version,loader,loader_version,directory
                     FROM profiles ORDER BY name
                     """)) {
            while (result.next()) {
                profiles.add(new Profile(
                        result.getString("id"),
                        result.getString("name"),
                        result.getString("minecraft_version"),
                        result.getString("loader"),
                        result.getString("loader_version"),
                        result.getString("directory")
                ));
            }
        }
        return profiles;
    }

    public void delete(String id) throws SQLException {
        try (PreparedStatement statement = database.connection().prepareStatement(
                "DELETE FROM profiles WHERE id=?")) {
            statement.setString(1, id);
            statement.executeUpdate();
        }
    }
}
