package dev.voxelplatform.api.minecraft;

import dev.voxelplatform.api.HttpClientProvider;
import dev.voxelplatform.core.JsonFiles;

import java.net.URI;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public final class MinecraftManifestClient {
    public static final URI VERSION_MANIFEST =
            URI.create("https://piston-meta.mojang.com/mc/game/version_manifest_v2.json");

    private final java.net.http.HttpClient http;

    public MinecraftManifestClient() {
        this(HttpClientProvider.create());
    }

    public MinecraftManifestClient(java.net.http.HttpClient http) {
        this.http = http;
    }

    public MinecraftManifest catalog() {
        return get(VERSION_MANIFEST, MinecraftManifest.class);
    }

    public MinecraftVersion version(String manifestUrl) {
        return get(URI.create(manifestUrl), MinecraftVersion.class);
    }

    private <T> T get(URI uri, Class<T> type) {
        HttpRequest request = HttpRequest.newBuilder(uri)
                .header("Accept", "application/json")
                .GET()
                .build();
        try {
            HttpResponse<String> response = http.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() != 200) {
                throw new IllegalStateException(
                        "Minecraft metadata request failed: HTTP " + response.statusCode());
            }
            return JsonFiles.MAPPER.readValue(response.body(), type);
        } catch (Exception exception) {
            throw new IllegalStateException("Could not retrieve Minecraft metadata: " + uri, exception);
        }
    }
}
