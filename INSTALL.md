# Installation — Windows

## 1. Create a clean instance

1. Install Minecraft Java Edition 1.20.1 and run it once.
2. Install Fabric Loader for **Minecraft 1.20.1**.
3. In the launcher, create or select a Fabric 1.20.1 installation and start it once.
4. Close Minecraft before copying files.

## 2. Add mods

Open the game directory for the Fabric instance and place the downloaded Fabric 1.20.1 JAR files into the mods folder.

Start with the core mods in [MODS.md](MODS.md). Confirm the game launches before adding optional Distant Horizons.

## 3. Add visual packs

- Put shader .zip files into shaderpacks.
- Put texture/resource-pack .zip files into resourcepacks.
- Do not place shader packs in mods.

In Minecraft, choose the resource packs under **Options → Resource Packs** and shaders under **Options → Video Settings → Shader Packs** (menu wording can vary by version).

## 4. First launch checks

- Confirm the title screen shows Minecraft 1.20.1 with Fabric.
- Check that Sodium and Iris load.
- Enable one resource pack at a time.
- Create a temporary test world before opening an important save.

## Troubleshooting

- **Game crashes on startup:** remove the last mod added and check its dependency/version page.
- **Shader option is missing:** confirm Iris is installed in mods and the game was launched with Fabric.
- **Connected textures do not work:** check Continuity's requirements and Indium compatibility notes in [MODS.md](MODS.md).
- **Entity animations are missing:** check that EMF, ETF, and the resource pack are mutually compatible.
- **Very low FPS:** lower shader quality and render distance; test without Distant Horizons.

Always back up worlds before changing the mod list.
