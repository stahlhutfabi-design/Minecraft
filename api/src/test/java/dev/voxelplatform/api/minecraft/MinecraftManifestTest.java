package dev.voxelplatform.api.minecraft;

import dev.voxelplatform.core.JsonFiles;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MinecraftManifestTest {
    @Test
    void readsOfficialManifestShape() throws Exception {
        String json = """
                {"latest":{"release":"1.21.4","snapshot":"1.21.5"},
                 "versions":[{"id":"1.21.4","type":"release","url":"https://example.test/1.21.4.json"}]}
                """;
        MinecraftManifest manifest = JsonFiles.MAPPER.readValue(json, MinecraftManifest.class);
        assertEquals("1.21.4", manifest.latest().release());
        assertEquals("1.21.4", manifest.versions().getFirst().id());
    }

    @Test
    void readsInheritedVersionShape() throws Exception {
        String json = """
                {"id":"fabric-loader","mainClass":"net.fabricmc.loader.impl.launch.knot.KnotClient",
                 "inheritsFrom":"1.21.4","javaVersion":{"component":"java-runtime-delta","majorVersion":21}}
                """;
        MinecraftVersion version = JsonFiles.MAPPER.readValue(json, MinecraftVersion.class);
        assertEquals("1.21.4", version.inheritsFrom());
        assertEquals("net.fabricmc.loader.impl.launch.knot.KnotClient", version.mainClass());
    }
}
