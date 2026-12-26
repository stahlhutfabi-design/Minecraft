package dev.voxelplatform.api.minecraft;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record MinecraftManifest(
        Latest latest,
        List<VersionRef> versions
) {
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Latest(String release, String snapshot) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record VersionRef(
            String id,
            String type,
            String url,
            String time,
            String releaseTime,
            String sha1,
            Boolean complianceLevel
    ) {}
}
