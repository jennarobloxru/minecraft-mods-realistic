# Transparent Panorama

Client-side Fabric mod for Minecraft 1.20.1 (Java 17).

## Features in 1.0.6

- Original custom sunset panorama rendered by the mod.
- Replaces the title-screen vanilla cube-map background at the original panorama draw position.
- Replaces both Screen.renderBackground and direct Screen.renderBackgroundTexture calls on menu screens while no world is open.
- Hides list dirt backgrounds and horizontal list shadows without changing list entries.
- Leaves the in-world pause background unchanged.

## Installation

1. Install Fabric Loader for Minecraft 1.20.1 and Java 17.
2. Remove older Transparent Panorama JARs from `.minecraft/mods`.
3. Put `transparent-panorama-1.0.6.jar` in `.minecraft/mods`.
4. Launch the Fabric 1.20.1 profile.

Client-side only. It changes menu rendering and does not change gameplay or world generation.
