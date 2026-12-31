# Transparent Panorama

Client-side Fabric mod for Minecraft 1.20.1 (Java 17).

## Features in 1.0.4

- Draws an original sunset landscape panorama directly in the mod, with no external texture dependency.
- Replaces the rotating vanilla panorama on the title screen while keeping vanilla buttons and text.
- Replaces the dirt background on menu screens that use `Screen.renderBackground(DrawContext)`, including world creation, world selection, and options.
- Disables list dirt backgrounds and horizontal list shadows.
- Scales the panorama to the current GUI size.
- Leaves the in-world pause background unchanged.

## Installation

1. Install Fabric Loader for Minecraft 1.20.1 and Java 17.
2. Put `transparent-panorama-1.0.4.jar` into `.minecraft/mods`.
3. Launch the Fabric 1.20.1 profile.

Client-side only. This mod changes menu rendering; it does not change gameplay or world generation.
