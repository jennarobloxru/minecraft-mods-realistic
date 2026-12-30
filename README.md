# Minecraft Realistic — TLauncher / Fabric 1.20.1

A client-side visual Minecraft setup for **Minecraft Java 1.20.1 + Fabric**, with instructions for TLauncher.

## Start here

1. Open [TLAUNCHER.md](TLAUNCHER.md) to create the correct launcher profile.
2. Open [the version folder](realistic/fabric/1.20.1/) to browse the organized pack.
3. Check [MODS.md](MODS.md) for mod names, version links, and dependencies.
4. Check [RESOURCEPACKS.md](RESOURCEPACKS.md) for textures, entity animations, and shaders.
5. Use [INSTALL.md](INSTALL.md) for installation and troubleshooting.

## Folder layout

```text
realistic/
└── fabric/
    └── 1.20.1/
        ├── mods/
        ├── shaders/
        └── resourcepacks/
```

The folders in the repository are for organizing downloaded files. For the game to load them, copy the files into the matching folders inside the **active TLauncher profile's game directory**.

| Repository folder | TLauncher game folder | What belongs there |
|---|---|---|
| `mods/` | `mods/` | Fabric mod `.jar` files |
| `shaders/` | `shaderpacks/` | Shader-pack `.zip` files |
| `resourcepacks/` | `resourcepacks/` | Resource-pack `.zip` files |

## Target profile

| Component | Target |
|---|---|
| Minecraft | Java 1.20.1 |
| Launcher | TLauncher |
| Mod loader | Fabric |
| Renderer | Sodium |
| Shader loader | Iris |
| Shader | Complementary Reimagined |
| Main texture pack | Patrix 32x |

## Important

This repository contains organization folders, setup notes, and links — **not third-party mod or resource-pack downloads**. Download files from their creators' official project pages and check that each file supports Minecraft 1.20.1 and Fabric where applicable.

The listed mods have not been runtime-tested together as one complete pack. Add mods gradually, read dependency notes, and back up worlds before changing the setup.
