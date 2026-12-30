# Our Mods — Fabric 1.20.1

This folder contains original Minecraft Realistic mod development.

## Current module

- [Realistic Core](realistic-core/) — original Fabric client mod.
- Current feature: press **H** in-game to toggle Cinematic Mode (hide/restore the HUD).
- Target: Minecraft Java 1.20.1, Fabric, Java 17.

## Build

Open the `realistic-core` folder and run `gradle build` with Java 17 and Gradle 8.6. GitHub Actions also builds the mod and publishes the JAR as a workflow artifact when the module changes.

Only original project code belongs here. Do not add third-party mods.
