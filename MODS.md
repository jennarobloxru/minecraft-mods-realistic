# Mods — Fabric 1.20.1

All entries below are intended for **Minecraft Java 1.20.1 / Fabric**. Use the linked version page and select the Fabric file for 1.20.1. Do not install Forge/NeoForge builds.

## Core visual setup

| Mod | Suggested version for 1.20.1 | Purpose |
|---|---:|---|
| [Sodium](https://modrinth.com/mod/sodium/version/mc1.20.1-0.5.13-fabric) | 0.5.13 | Rendering performance |
| [Iris](https://modrinth.com/mod/iris/version/1.7.6%2B1.20.1) | 1.7.6+1.20.1 | Shader support; this release supports Sodium 0.5.12+ |
| [Continuity](https://modrinth.com/mod/continuity/version/qGTDcjHM) | 3.0.0+1.20.1 | Connected textures |
| [LambDynamicLights](https://modrinth.com/mod/lambdynamiclights/version/4.4.0%2B1.20.1) | 4.4.0+1.20.1 | Dynamic light from held items |
| [Presence Footsteps](https://modrinth.com/mod/presence-footsteps/version/HwGHderf) | 1.9.3 | More detailed movement sounds |
| [Not Enough Animations](https://modrinth.com/mod/not-enough-animations/version/PdFmKT5K) | 1.12.7 (1.20.1 Fabric file) | Additional player animations |
| [Entity Texture Features (ETF)](https://modrinth.com/mod/entitytexturefeatures/version/7.1-fabric-1.20.1) | 7.1-fabric-1.20.1 | Random/emissive entity textures |
| [Entity Model Features (EMF)](https://modrinth.com/mod/entity-model-features/version/3.3.17-fabric-1.20.1) | 3.3.17-fabric-1.20.1 | Custom entity models; pair with ETF for packs such as Fresh Animations |

## Optional

| Mod | Suggested version | Notes |
|---|---:|---|
| [Distant Horizons](https://modrinth.com/mod/distanthorizons/version/3.5.0-1.20.1) | 3.5.0-1.20.1 | Adds distant terrain LOD. Install only after the base profile works; shader compatibility can depend on the exact Iris/DH combination. |

## Dependencies and compatibility notes

- Install **Fabric API** if a selected mod page lists it as a required dependency.
- Sodium 0.5.13's release notes specify Iris 1.7.6 or newer and Indium 1.0.36 or newer for users who need Indium.
- Continuity may need Indium for rendering integration with Sodium. If connected textures fail, check Continuity's current 1.20.1 instructions and use a matching Indium build; don't add random versions.
- ETF and EMF are a pair for resource packs that use OptiFine-style custom entity textures/models.
- Keep a copy of the working mods folder. Add optional mods one at a time so crashes are easier to diagnose.

## Verification status

The version pages above identify files for Minecraft 1.20.1 and Fabric where stated. This repository has not yet been runtime-tested as one complete pack. Check each project's release notes before updating.
