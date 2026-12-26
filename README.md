# Minecraft Voxel Platform

[Open the project website](https://stahlhutfabi-design.github.io/Minecraft/)

[Download the Linux launcher](https://stahlhutfabi-design.github.io/Minecraft/VoxelPlatform-Linux.zip)

## Run the downloaded launcher

1. Download and extract `VoxelPlatform-Linux.zip`.
2. Run `VoxelPlatform/bin/VoxelPlatform`.
3. The launcher uses official Minecraft metadata and requires a separately authorized Minecraft account and game installation.

Minecraft game files are not distributed in this download.

Genuine Minecraft Java Edition launcher and server management platform.

This repository currently contains the modular Phase 1 foundation. It is being developed
incrementally toward official Minecraft installation and mod-loader compatibility.
Proprietary Minecraft game files are never included or redistributed.

## Phase 1 modules

- `core` - application directories, configuration, process and platform abstractions
- `database` - SQLite-backed application state
- `api` - shared HTTP and API infrastructure
- `launcher` - desktop application entry point and JavaFX navigation shell

See `docs/ROADMAP.md` for the implementation phases.