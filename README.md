# Spawner Finder (client-side)

Target: Minecraft 1.21.1, NeoForge 21.1.268, Java 21.

## What it does
- Scans already-loaded client chunks for vanilla mob spawner blocks.
- Draws an orange outline around found spawners, including through walls.
- Press **O** (rebindable in Controls) to toggle the overlay.
- Scans a square of 8 chunks in each direction around the player every 40 ticks.
- Uses `getChunkNow`; it does not request or force-load chunks.

## Tectonic
The finder checks the actual block state in received chunks, not terrain-generation coordinates, so it is independent of Tectonic's terrain layout. It will find spawners only after the relevant chunk has been sent to the client.

## Build
1. Install a Java 21 JDK.
2. From this folder run `gradle build` (or generate/use a Gradle wrapper).
3. Copy `build/libs/SpawnerFinder-1.0.0.jar` into your Minecraft `mods` folder.

## Notes
This is a source project, not a precompiled/tested JAR. It is intended for single-player or servers where client-side visual overlays are permitted. It detects vanilla `minecraft:spawner` blocks; modded custom spawner blocks are not included. Server anti-cheat rules may prohibit ESP-style overlays.


## Build automatically with GitHub Actions
1. Create a new GitHub repository and upload the contents of this project.
2. Push the files to the `main` branch.
3. Open the repository's **Actions** tab and select **Build SpawnerFinder**.
4. When the workflow finishes successfully, open its run and download the artifact named `SpawnerFinder-Minecraft-1.21.1-NeoForge-21.1.268`.
5. Put the JAR from the downloaded artifact into your Minecraft `mods` folder.

The workflow builds with Java 21 and Gradle 8.10.2 and uploads the resulting JAR. A successful workflow run is required before installing it.
