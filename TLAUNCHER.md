# TLauncher setup — Minecraft Realistic

This pack targets **Minecraft Java 1.20.1 + Fabric**.

## Create the profile

1. Open TLauncher.
2. If your launcher version supports it, open **TL MODS**.
3. Choose **Create**.
4. Set the loader/type to **Fabric**.
5. Set the Minecraft version to **1.20.1**.
6. Name the pack `Minecraft Realistic 1.20.1` and create it.
7. Select the new pack and launch it once. Close the game.

TLauncher's Russian guide says automatic TL MODS pack creation is available in launcher versions above 2.87. If your menu differs, follow the manual Fabric installation instructions in the official guide:
https://tlauncher.ru/how-install-fabric.html

## Add this project's mods

1. Select your new Fabric profile.
2. Open its game folder using TLauncher's folder / **Open folder** control.
3. Open or create the `mods` folder inside that profile's game directory.
4. Download the Fabric 1.20.1 files listed in [MODS.md](MODS.md).
5. Copy the downloaded mod JAR files into that profile's `mods` folder.
6. Do not mix Fabric files with Forge or NeoForge files.

For TL MODS packs, use the pack-specific directory opened by TLauncher. The global `.minecraft/mods` folder may not be the active folder for an isolated pack.

## Add textures and shaders

- Shader ZIP → `shaderpacks`
- Resource-pack ZIP → `resourcepacks`

See [RESOURCEPACKS.md](RESOURCEPACKS.md) for the recommended visual packs.

## Notes

- Fabric API is a separate mod/library; install it if the selected mods require it. TLauncher may add it automatically when creating a TL MODS Fabric pack.
- Add mods a few at a time and test launch after each group.
- Back up worlds before changing mods.
- This repository provides links and instructions; it does not redistribute third-party mod files.

Official instructions:
- [TLauncher: Fabric setup](https://tlauncher.ru/how-install-fabric.html)
- [TLauncher: installing mods](https://tlauncher.ru/install-mods.html)
