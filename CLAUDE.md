# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## What this is

**Alien X Create** (`mod_id = alienxcreate`) is a Minecraft **1.20.1** addon that bridges the **Alien Evolution** (Ben 10) mods and **Create**. It adds Titanium and Galvan geodes (amethyst-style budding blocks/buds/clusters) and Create-based recipes to refine them into Omnitrix components. See `README.md` for the player-facing feature/gameplay description.

## Build & run

Java **17** is required. Use the Gradle wrapper (`./gradlew` / `gradlew.bat`).

```bash
./gradlew :forge:build          # build the Forge jar   -> forge/build/libs/
./gradlew :fabric:build         # build the Fabric jar  -> fabric/build/libs/

./gradlew :forge:runClient      # launch a dev client (Forge)
./gradlew :forge:runServer
./gradlew :forge:runData        # datagen -> forge/src/generated/resources/
```

Fabric worldgen is driven purely by datapack JSON (no `runData`); Forge worldgen is datagenned by `ModWorldGenProvider` via `:forge:runData`.

There is **no test suite and no linter** configured — "verifying" a change means it compiles (`:forge:build` / `:fabric:build`) and, when behavior matters, loading it via `runClient`.

## Multi-loader architecture (read this first)

This is a manual multi-loader setup — **NOT Architectury**. There are no `DeferredRegister`/`RegistrySupplier` helpers available.

- **`common/`** — shared code + all assets/data/recipes/worldgen JSON. Compiled against **Mojang mappings** with the `fabric-loom` plugin.
- **`forge/`** and **`fabric/`** — loader entry points. Neither has a real Gradle dependency on `common`; instead each **folds the common source in** via `sourceSets.main { java.srcDirs += project(':common')... }`. Fabric additionally shadows `common` into its jar.
- Root `build.gradle` declares all plugins `apply false` on a shared buildscript classpath so **common and fabric share a single loom instance** (avoids a `LoomGradleExtension` ClassCastException). `settings.gradle` maps the `fabric-loom` plugin id to its module manually.
- **Create must be major version 6 on both loaders** (Forge: `create-1.20.1:...:slim`; Fabric: `create-fabric-1.20.1:...`). `common` imports Create classes directly, so a version mismatch breaks compilation. Versions live in `gradle.properties`.
- 1.20.1 API notes when editing `common`: use `new ResourceLocation(ns, path)` (not `ResourceLocation.fromNamespaceAndPath`, added in 1.21); `CreativeModeTab.builder()` with no args is Forge-only — use `CreativeModeTab.builder(Row, int)`.

## Registration: the lazy `Entry<T>` pattern (critical)

`common/.../ModRegistry.java` is the single source of truth for blocks/items/tabs. **Content instances are never constructed at class-load time.** Each `public static final` field is a `ModRegistry.Entry<T>` — a memoizing supplier — and content is only built when the loader iterates and registers it:

- Forge: `AlienXCreateForge#onRegister` → `RegisterEvent` → `ModRegistry.forEachBlock/Item/Tab(...)`.
- Fabric: `AlienXCreateFabric#onInitialize` → `Registry.register(...)`.

**Why it must stay lazy:** on Forge, `new Block(...)` creates an intrusive registry holder and only works during that registry's `RegisterEvent` (vanilla registries are frozen otherwise). References to other content anywhere else (e.g. `BuddingTitaniumBlock`, `GeodeTitanium`) must call `.get()`, never hold a pre-built instance. Regressing any field to eager construction (`= new XBlock(...)`) causes a `Registry is already frozen` crash at mod-construct time. `AlienXCreateCommon.init()` calls `ModRegistry.touch()` only to load the class.

## Worldgen

`common/.../worldgen/GeodeTitanium.java` builds the `GeodeConfiguration` (andesite shell, budding Titanium + Galvan). The configured/placed features themselves are registered per loader: Forge in `AlienXCreateForge.ModConfiguredFeatures/ModPlacedFeatures` bootstraps + a `forge:biome_modifier` JSON; Fabric via the `data/alienxcreate/worldgen/**` JSON. Geodes: Overworld, Y −58..30, rarity 1/50 chunks.

## Config + recipe gating (Mixin)

Cross-loader config `config/alienxcreate.json` (`{"create_only": false}`) is read by `common/.../config/AXCConfig.java` (Gson). Each loader passes its config dir into init (Forge `FMLPaths.CONFIGDIR`, Fabric `FabricLoader.getConfigDir()`); Forge also exposes it through `AXCForgeConfig` (Configured), Fabric through Mod Menu + Cloth (`fabric/.../client/`).

When `create_only=true`, `common/.../recipe/RecipeGating.filter(map)` strips vanilla `crafting_shaped/shapeless` recipes whose result is also produced by a `create:*` recipe from this mod. This is applied via a **Mixin on `RecipeManager#apply`**, duplicated per loader (`forge/.../forge/mixin/RecipeManagerMixin`, `fabric/.../fabric/mixin/RecipeManagerMixin`) because the build is hybrid.

Mixin wiring is subtle — if you touch it: both loaders declare `alienxcreate.mixins.json` with `refmap: alienxcreate.refmap.json`. Forge uses the `org.spongepowered.mixin` plugin + `mixin { add sourceSets.main, 'alienxcreate.refmap.json' }` + `annotationProcessor org.spongepowered:mixin:0.8.5:processor` + a `[[mixins]]` entry in `mods.toml`. Fabric **must** set `loom { mixin { defaultRefmapName = 'alienxcreate.refmap.json' } }` (otherwise a refmap-name mismatch fails mixins only in production) + an entry in `fabric.mod.json`.

## Cross-loader tags & recipes

Recipes live in `common` and reference **`c:` tags** (not `forge:`). Because a plain `forge:`→`c:` rename breaks Forge in 1.20.1 (Forge populates `forge:`, Fabric populates `c:`), each `c:` tag is **self-defined** in `common/src/main/resources/data/c/tags/items/` with explicit vanilla/Palladium items plus an optional `{ "id": "#forge:...", "required": false }` include. Palladium runs on both loaders with the same IDs.
