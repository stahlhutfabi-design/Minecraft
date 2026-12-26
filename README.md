# Minecraft Voxel Platform

[Open the project website](https://stahlhutfabi-design.github.io/Minecraft/)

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