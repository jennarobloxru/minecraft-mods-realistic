# Our Mods — Fabric 1.20.1

This folder contains original Minecraft Realistic mod development.

## Current modules

- [Realistic Core](realistic-core/) — original Fabric client mod.
- [Transparent Panorama](transparent-panorama/) — replaces menu dirt backgrounds with the rotating vanilla panorama and removes list background bands.
- Target: Minecraft Java 1.20.1, Fabric, Java 17.

## Build

Open the individual module folder and run `gradle wrapper` once if the Gradle wrapper scripts are not present, then run `gradlew.bat build` with Java 17. The resulting JAR is written to that module's `build/libs` directory.

Only original project code belongs here. Do not add third-party mods.
