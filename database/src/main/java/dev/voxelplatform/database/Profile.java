package dev.voxelplatform.database;

public record Profile(
        String id,
        String name,
        String minecraftVersion,
        String loader,
        String loaderVersion,
        String directory
) {
}
