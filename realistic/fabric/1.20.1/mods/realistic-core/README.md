# Minecraft Realistic Core

Original client-side Fabric mod for Minecraft Java 1.20.1.

## Current feature

**Cinematic Mode** — press **H** in-game to hide or restore the HUD. The toggle state is shown in the action bar.

## Build

Requirements:
- Java 17
- Gradle 8.6 (the GitHub Actions workflow installs it automatically)

From this directory run:

```bash
gradle build
```

The compiled JAR is created in `build/libs/`. GitHub Actions also uploads it as a build artifact after a successful workflow run.

## Development rules

This module is original project code. Do not add third-party mods, shaders, textures, or copied source code.
