# Classic Baby Mobs (Forge, Minecraft Java 26.1 to 26.1.2)

By ZacMods.

This is the Minecraft Forge version. Client-side mod that restores the pre-Tiny Takeover (1.21.11) look of baby mobs, chosen per mob in an options screen. See `CURSEFORGE.md` for the user-facing description.

## Building the jar

1. Open the repository's **Actions** tab, choose the `build` workflow, and run it on this branch (it also runs on every push).
2. When it finishes, open the run and download **classic-baby-mobs-forge** under *Artifacts*. Inside is `classic-baby-mobs-forge-1.0.0+26.1.jar`, the file you upload to CurseForge.

To build locally instead, install JDK 25 and run `./gradlew build` (on Windows, `gradlew.bat build`). The jar appears in `build/libs/`. `./gradlew runClient` starts the game with the mod.

## How it works

The rendering code and mixins are the same as in the Fabric and NeoForge versions; only the loader layer differs.

- `ClassicBabyMobs` is the Forge client entry point. It registers the key binding and the Config button in Forge's mod list. `mods.toml` marks the mod `clientSideOnly`, so dedicated servers skip it.
- `pack.mcmeta` is required on Forge: without it Forge doesn't load the mod's assets (lang file, rabbit textures). Its format numbers match Forge's own `pack.mcmeta` for that Minecraft version.
- The mixin config is named in the jar manifest (`MixinConfigs`), because Forge's `mods.toml` has no mixins entry. Dev runs get it from `--mixin.config` in `build.gradle`.
- Forge 26.x bundles Sponge Mixin 0.8.7, which knows compatibility levels up to `JAVA_21`, so `classic_baby_mobs.mixins.json` says `JAVA_21` here instead of `JAVA_25`. That is the only change to a shared file.
- `ClassicBabies` maps each entity type to its classic baby model, built from the 1.21.11 meshes in `model/ClassicMeshes`.
- `LivingEntityRendererMixin` swaps the model in while a classic baby is drawn, looks up the texture as if the mob were an adult, and tells certain render layers to use classic layer models.
- Small mixins handle layers with their own baby models (wool, undercoat, collars, llama blankets, drowned outer layer, armor, villager outfits), held-item placement, and the cat and wolf textures.
- `ClassicConfigScreen` is the options screen, built from vanilla option widgets.

## Credits and license

Code: MIT, © 2026 ZacMods (see `LICENSE`). Model geometry values come from Minecraft 1.21.11. The bundled rabbit textures in `assets/classic_baby_mobs/textures/entity/rabbit` are Mojang's original 1.21.11 textures. They are needed because Tiny Takeover also replaced the adult rabbit. Minecraft assets belong to Mojang Studios / Microsoft. Not an official Minecraft product.

## Versions

| Minecraft | Fabric branch | NeoForge branch | Forge branch |
|---|---|---|---|
| 26.4 | `main` | `neoforge` | `forge` (26.4, 26.4.1) |
| 26.3 | `26.3` | `neoforge-26.3` | `forge-26.3` |
| 26.2 | `26.2` | `neoforge-26.2` | `forge-26.2` |
| 26.1 | `26.1` | `neoforge-26.1` (needs 26.1.2) | `forge-26.1` (26.1, 26.1.1, 26.1.2) |

The boot test starts the game once for every Minecraft version in the Forge column. To move a Forge branch to a newer Forge build, change `forge_version` in `gradle.properties` (and the matching line in `.github/workflows/boot-test.yml`).
