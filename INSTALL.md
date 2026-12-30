# Installation — Windows / TLauncher

## 1. Create a Fabric 1.20.1 profile

1. Open TLauncher and update it if it offers an update.
2. Create or select a profile that uses **Fabric** and **Minecraft 1.20.1**. TLauncher versions above 2.7 support automatic Fabric installation; TL MODS modpack creation is available in versions above 2.87 according to TLauncher's guide.
3. Give the profile a clear name, such as Minecraft Realistic 1.20.1.
4. Launch this profile once, then close Minecraft.

Official guide: [TLauncher — installing Fabric](https://tlauncher.ru/how-install-fabric.html).

## 2. Install mods into the correct profile

1. Select the Fabric 1.20.1 profile you created.
2. Use TLauncher's **Open folder** button or the folder icon to open the active game directory.
3. If you created a separate TL MODS modpack, use that pack's own game directory. Do not assume the global .minecraft/mods folder is the active one.
4. Open or create a folder named `mods`.
5. Put only the downloaded Fabric 1.20.1 mod JAR files into it. Do not mix Forge/NeoForge mods with Fabric.
6. Check [MODS.md](MODS.md) for dependencies and compatibility notes.

TLauncher official guide: [How to install mods](https://tlauncher.ru/install-mods.html).

## 3. Add shaders and resource packs

- Put shader ZIP files in `shaderpacks`.
- Put texture/resource-pack ZIP files in `resourcepacks`.
- Do not put shader ZIP files in `mods`.
- Select resource packs in **Options → Resource Packs**.
- Select shaders in Iris' **Shader Packs** menu under Video Settings.

See [RESOURCEPACKS.md](RESOURCEPACKS.md).

## 4. First launch checks

- Confirm the selected profile is Fabric 1.20.1.
- Start with Sodium and Iris, then add other mods gradually.
- Enable one resource pack at a time.
- Test in a new temporary world before opening an important save.

## Troubleshooting

- **Mods do not load:** confirm you opened the active profile's folder and used Fabric 1.20.1 JARs.
- **Game crashes:** remove the last mod added and check its required dependencies.
- **Shader menu is missing:** confirm Iris is installed in the active profile.
- **Connected textures do not work:** check Continuity and Indium compatibility notes in [MODS.md](MODS.md).
- **Entity animations are missing:** check EMF, ETF, and the resource pack versions.

Always back up worlds before changing the mod list.
