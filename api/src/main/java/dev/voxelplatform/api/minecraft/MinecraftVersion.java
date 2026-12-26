package dev.voxelplatform.api.minecraft;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.JsonNode;

@JsonIgnoreProperties(ignoreUnknown = true)
public record MinecraftVersion(
        String id,
        String type,
        String mainClass,
        String minecraftArguments,
        JsonNode arguments,
        JsonNode assetIndex,
        JsonNode downloads,
        JsonNode libraries,
        String assets,
        String inheritsFrom,
        JsonNode javaVersion
) {
}
