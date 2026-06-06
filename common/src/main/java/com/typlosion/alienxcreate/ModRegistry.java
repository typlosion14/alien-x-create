package com.typlosion.alienxcreate;

import com.mojang.logging.LogUtils;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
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

public class ModRegistry {
    public static final String MODID = "alienxcreate";
    public static final Logger LOGGER = LogUtils.getLogger();

    // Titanium blocks
    public static final Block SMALL_TITANIUM_BUD =
            new AmethystClusterBlock(3, 4, BlockBehaviour.Properties.copy(Blocks.SMALL_AMETHYST_BUD));
    public static final Block MEDIUM_TITANIUM_BUD =
            new AmethystClusterBlock(4, 3, BlockBehaviour.Properties.copy(Blocks.MEDIUM_AMETHYST_BUD));
    public static final Block LARGE_TITANIUM_BUD =
            new AmethystClusterBlock(5, 3, BlockBehaviour.Properties.copy(Blocks.LARGE_AMETHYST_BUD));
    public static final Block TITANIUM_CLUSTER =
            new AmethystClusterBlock(7, 3, BlockBehaviour.Properties.copy(Blocks.AMETHYST_CLUSTER));
    public static final Block BUDDING_TITANIUM =
            new BuddingTitaniumBlock(BlockBehaviour.Properties.copy(Blocks.BUDDING_AMETHYST));

    public static final Item BUDDING_TITANIUM_ITEM = new BlockItem(BUDDING_TITANIUM, new Item.Properties());
    public static final Item TITANIUM_CLUSTER_ITEM = new BlockItem(TITANIUM_CLUSTER, new Item.Properties());

    // Galvan blocks
    public static final Block SMALL_GALVAN_BUD =
            new AmethystClusterBlock(3, 4, BlockBehaviour.Properties.copy(Blocks.SMALL_AMETHYST_BUD));
    public static final Block MEDIUM_GALVAN_BUD =
            new AmethystClusterBlock(4, 3, BlockBehaviour.Properties.copy(Blocks.MEDIUM_AMETHYST_BUD));
    public static final Block LARGE_GALVAN_BUD =
            new AmethystClusterBlock(5, 3, BlockBehaviour.Properties.copy(Blocks.LARGE_AMETHYST_BUD));
    public static final Block GALVAN_CLUSTER =
            new AmethystClusterBlock(7, 3, BlockBehaviour.Properties.copy(Blocks.AMETHYST_CLUSTER));
    public static final Block BUDDING_GALVAN =
            new BuddingGalvanBlock(BlockBehaviour.Properties.copy(Blocks.BUDDING_AMETHYST));

    public static final Item BUDDING_GALVAN_ITEM  = new BlockItem(BUDDING_GALVAN, new Item.Properties());
    public static final Item GALVAN_CLUSTER_ITEM  = new BlockItem(GALVAN_CLUSTER, new Item.Properties());

    // Items
    public static final Item TITANIUM_NUGGET                   = new Item(new Item.Properties());
    public static final Item INCOMPLETE_GALVAN_PLATE           = new Item(new Item.Properties());
    public static final Item INCOMPLETE_GALVAN_CIRCUIT         = new Item(new Item.Properties());
    public static final Item INCOMPLETE_OMNITRIX               = new Item(new Item.Properties());
    public static final Item INCOMPLETE_OMNIVERSE_OMNITRIX     = new Item(new Item.Properties());
    public static final Item INCOMPLETE_REINFORCED_GALVAN_PLATE = new Item(new Item.Properties());
    public static final Item INCOMPLETE_CODE_TABLET            = new Item(new Item.Properties());

    // Creative tab
    public static final CreativeModeTab TITANIUM_TAB = CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
            .title(Component.translatable("creativetab.alienxcreate.titanium_tab"))
            .icon(() -> new ItemStack(INCOMPLETE_OMNITRIX))
            .displayItems((params, output) -> {
                output.accept(BUDDING_TITANIUM_ITEM);
                output.accept(TITANIUM_CLUSTER_ITEM);
                output.accept(BUDDING_GALVAN_ITEM);
                output.accept(GALVAN_CLUSTER_ITEM);
                output.accept(TITANIUM_NUGGET);
            })
            .build();

    // Worldgen resource keys
    public static final ResourceKey<PlacedFeature> TITANIUM_GEODE_PLACED =
            ResourceKey.create(Registries.PLACED_FEATURE,
                    new ResourceLocation(MODID, "titanium_geode_placed"));
    public static final ResourceKey<ConfiguredFeature<?, ?>> TITANIUM_GEODE_KEY =
            ResourceKey.create(Registries.CONFIGURED_FEATURE,
                    new ResourceLocation(MODID, "titanium_geode"));

    public static void init() {
        Registry.register(BuiltInRegistries.BLOCK, id("small_titanium_bud"),  SMALL_TITANIUM_BUD);
        Registry.register(BuiltInRegistries.BLOCK, id("medium_titanium_bud"), MEDIUM_TITANIUM_BUD);
        Registry.register(BuiltInRegistries.BLOCK, id("large_titanium_bud"),  LARGE_TITANIUM_BUD);
        Registry.register(BuiltInRegistries.BLOCK, id("titanium_cluster"),    TITANIUM_CLUSTER);
        Registry.register(BuiltInRegistries.BLOCK, id("budding_titanium"),    BUDDING_TITANIUM);
        Registry.register(BuiltInRegistries.BLOCK, id("small_galvan_bud"),    SMALL_GALVAN_BUD);
        Registry.register(BuiltInRegistries.BLOCK, id("medium_galvan_bud"),   MEDIUM_GALVAN_BUD);
        Registry.register(BuiltInRegistries.BLOCK, id("large_galvan_bud"),    LARGE_GALVAN_BUD);
        Registry.register(BuiltInRegistries.BLOCK, id("galvan_cluster"),      GALVAN_CLUSTER);
        Registry.register(BuiltInRegistries.BLOCK, id("budding_galvan"),      BUDDING_GALVAN);

        Registry.register(BuiltInRegistries.ITEM, id("budding_titanium"),                   BUDDING_TITANIUM_ITEM);
        Registry.register(BuiltInRegistries.ITEM, id("titanium_cluster"),                   TITANIUM_CLUSTER_ITEM);
        Registry.register(BuiltInRegistries.ITEM, id("budding_galvan"),                     BUDDING_GALVAN_ITEM);
        Registry.register(BuiltInRegistries.ITEM, id("galvan_cluster"),                     GALVAN_CLUSTER_ITEM);
        Registry.register(BuiltInRegistries.ITEM, id("titanium_nugget"),                    TITANIUM_NUGGET);
        Registry.register(BuiltInRegistries.ITEM, id("incomplete_galvan_plate"),            INCOMPLETE_GALVAN_PLATE);
        Registry.register(BuiltInRegistries.ITEM, id("incomplete_galvan_circuit"),          INCOMPLETE_GALVAN_CIRCUIT);
        Registry.register(BuiltInRegistries.ITEM, id("incomplete_omnitrix"),                INCOMPLETE_OMNITRIX);
        Registry.register(BuiltInRegistries.ITEM, id("incomplete_omniverse_omnitrix"),      INCOMPLETE_OMNIVERSE_OMNITRIX);
        Registry.register(BuiltInRegistries.ITEM, id("incomplete_reinforced_galvan_plate"), INCOMPLETE_REINFORCED_GALVAN_PLATE);
        Registry.register(BuiltInRegistries.ITEM, id("incomplete_tablet"),                  INCOMPLETE_CODE_TABLET);

        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, id("titanium_tab"), TITANIUM_TAB);
    }

    private static ResourceLocation id(String path) {
        return new ResourceLocation(MODID, path);
    }
}