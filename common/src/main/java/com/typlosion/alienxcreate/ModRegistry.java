package com.typlosion.alienxcreate;

import com.mojang.logging.LogUtils;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import org.slf4j.Logger;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class ModRegistry {
    public static final String MODID = "alienxcreate";
    public static final Logger LOGGER = LogUtils.getLogger();

    // Registres ordonnés peuplés par les helpers ci-dessous. L'enregistrement effectif
    // est délégué à chaque loader : Forge passe par RegisterEvent (registres vanilla
    // verrouillés pendant le chargement des mods), Fabric par Registry.register direct.
    private static final Map<ResourceLocation, Block> BLOCKS = new LinkedHashMap<>();
    private static final Map<ResourceLocation, Item> ITEMS = new LinkedHashMap<>();
    private static final Map<ResourceLocation, CreativeModeTab> TABS = new LinkedHashMap<>();

    private static <T extends Block> T regBlock(String name, T block) {
        BLOCKS.put(id(name), block);
        return block;
    }

    private static <T extends Item> T regItem(String name, T item) {
        ITEMS.put(id(name), item);
        return item;
    }

    private static <T extends CreativeModeTab> T regTab(String name, T tab) {
        TABS.put(id(name), tab);
        return tab;
    }

    // Titanium blocks
    public static final Block SMALL_TITANIUM_BUD = regBlock("small_titanium_bud",
            new AmethystClusterBlock(3, 4, BlockBehaviour.Properties.copy(Blocks.SMALL_AMETHYST_BUD)));
    public static final Block MEDIUM_TITANIUM_BUD = regBlock("medium_titanium_bud",
            new AmethystClusterBlock(4, 3, BlockBehaviour.Properties.copy(Blocks.MEDIUM_AMETHYST_BUD)));
    public static final Block LARGE_TITANIUM_BUD = regBlock("large_titanium_bud",
            new AmethystClusterBlock(5, 3, BlockBehaviour.Properties.copy(Blocks.LARGE_AMETHYST_BUD)));
    public static final Block TITANIUM_CLUSTER = regBlock("titanium_cluster",
            new AmethystClusterBlock(7, 3, BlockBehaviour.Properties.copy(Blocks.AMETHYST_CLUSTER)));
    public static final Block BUDDING_TITANIUM = regBlock("budding_titanium",
            new BuddingTitaniumBlock(BlockBehaviour.Properties.copy(Blocks.BUDDING_AMETHYST)));

    public static final Item BUDDING_TITANIUM_ITEM = regItem("budding_titanium",
            new BlockItem(BUDDING_TITANIUM, new Item.Properties()));
    public static final Item TITANIUM_CLUSTER_ITEM = regItem("titanium_cluster",
            new BlockItem(TITANIUM_CLUSTER, new Item.Properties()));

    // Galvan blocks
    public static final Block SMALL_GALVAN_BUD = regBlock("small_galvan_bud",
            new AmethystClusterBlock(3, 4, BlockBehaviour.Properties.copy(Blocks.SMALL_AMETHYST_BUD)));
    public static final Block MEDIUM_GALVAN_BUD = regBlock("medium_galvan_bud",
            new AmethystClusterBlock(4, 3, BlockBehaviour.Properties.copy(Blocks.MEDIUM_AMETHYST_BUD)));
    public static final Block LARGE_GALVAN_BUD = regBlock("large_galvan_bud",
            new AmethystClusterBlock(5, 3, BlockBehaviour.Properties.copy(Blocks.LARGE_AMETHYST_BUD)));
    public static final Block GALVAN_CLUSTER = regBlock("galvan_cluster",
            new AmethystClusterBlock(7, 3, BlockBehaviour.Properties.copy(Blocks.AMETHYST_CLUSTER)));
    public static final Block BUDDING_GALVAN = regBlock("budding_galvan",
            new BuddingGalvanBlock(BlockBehaviour.Properties.copy(Blocks.BUDDING_AMETHYST)));

    public static final Item BUDDING_GALVAN_ITEM  = regItem("budding_galvan",
            new BlockItem(BUDDING_GALVAN, new Item.Properties()));
    public static final Item GALVAN_CLUSTER_ITEM  = regItem("galvan_cluster",
            new BlockItem(GALVAN_CLUSTER, new Item.Properties()));

    // Items
    public static final Item TITANIUM_NUGGET                   = regItem("titanium_nugget", new Item(new Item.Properties()));
    public static final Item INCOMPLETE_GALVAN_PLATE           = regItem("incomplete_galvan_plate", new Item(new Item.Properties()));
    public static final Item INCOMPLETE_GALVAN_CIRCUIT         = regItem("incomplete_galvan_circuit", new Item(new Item.Properties()));
    public static final Item INCOMPLETE_OMNITRIX               = regItem("incomplete_omnitrix", new Item(new Item.Properties()));
    public static final Item INCOMPLETE_OMNIVERSE_OMNITRIX     = regItem("incomplete_omniverse_omnitrix", new Item(new Item.Properties()));
    public static final Item INCOMPLETE_REINFORCED_GALVAN_PLATE = regItem("incomplete_reinforced_galvan_plate", new Item(new Item.Properties()));
    public static final Item INCOMPLETE_CODE_TABLET            = regItem("incomplete_tablet", new Item(new Item.Properties()));

    // Creative tab
    public static final CreativeModeTab TITANIUM_TAB = regTab("titanium_tab", CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
            .title(Component.translatable("creativetab.alienxcreate.titanium_tab"))
            .icon(() -> new ItemStack(INCOMPLETE_OMNITRIX))
            .displayItems((params, output) -> {
                output.accept(BUDDING_TITANIUM_ITEM);
                output.accept(TITANIUM_CLUSTER_ITEM);
                output.accept(BUDDING_GALVAN_ITEM);
                output.accept(GALVAN_CLUSTER_ITEM);
                output.accept(TITANIUM_NUGGET);
            })
            .build());

    // Worldgen resource keys
    public static final ResourceKey<PlacedFeature> TITANIUM_GEODE_PLACED =
            ResourceKey.create(Registries.PLACED_FEATURE,
                    new ResourceLocation(MODID, "titanium_geode_placed"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> TITANIUM_GEODE_KEY =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    new ResourceLocation(MODID, "titanium_geode"));

    /** Force le chargement de la classe (initialisation des champs statiques et des maps). */
    public static void touch() {}

    public static void forEachBlock(BiConsumer<ResourceLocation, Block> consumer) {
        BLOCKS.forEach(consumer);
    }

    public static void forEachItem(BiConsumer<ResourceLocation, Item> consumer) {
        ITEMS.forEach(consumer);
    }

    public static void forEachTab(BiConsumer<ResourceLocation, CreativeModeTab> consumer) {
        TABS.forEach(consumer);
    }

    private static ResourceLocation id(String path) {
        return new ResourceLocation(MODID, path);
    }
}