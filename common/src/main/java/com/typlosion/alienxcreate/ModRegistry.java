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
import java.util.function.Supplier;

public class ModRegistry {
    public static final String MODID = "alienxcreate";
    public static final Logger LOGGER = LogUtils.getLogger();

    /**
     * Référence paresseuse vers un objet de registre. La construction de l'instance est
     * différée au premier {@link #get()} puis mémorisée. C'est essentiel sur Forge : un
     * {@code new Block(...)} crée un holder de registre intrusif et n'est autorisé que pendant
     * le RegisterEvent du registre concerné (le registre vanilla est gelé le reste du temps).
     */
    public static final class Entry<T> implements Supplier<T> {
        private final Supplier<T> factory;
        private T value;

        Entry(Supplier<T> factory) {
            this.factory = factory;
        }

        @Override
        public T get() {
            T v = value;
            if (v == null) {
                v = factory.get();
                value = v;
            }
            return v;
        }
    }

    // Registres ordonnés peuplés par les helpers ci-dessous. L'enregistrement effectif
    // est délégué à chaque loader : Forge passe par RegisterEvent (registres vanilla
    // verrouillés pendant le chargement des mods), Fabric par Registry.register direct.
    // Les entrées sont paresseuses : l'instance n'est construite qu'à l'enregistrement.
    private static final Map<ResourceLocation, Entry<? extends Block>> BLOCKS = new LinkedHashMap<>();
    private static final Map<ResourceLocation, Entry<? extends Item>> ITEMS = new LinkedHashMap<>();
    private static final Map<ResourceLocation, Entry<? extends CreativeModeTab>> TABS = new LinkedHashMap<>();

    private static <T extends Block> Entry<T> regBlock(String name, Supplier<T> factory) {
        Entry<T> entry = new Entry<>(factory);
        BLOCKS.put(id(name), entry);
        return entry;
    }

    private static <T extends Item> Entry<T> regItem(String name, Supplier<T> factory) {
        Entry<T> entry = new Entry<>(factory);
        ITEMS.put(id(name), entry);
        return entry;
    }

    private static <T extends CreativeModeTab> Entry<T> regTab(String name, Supplier<T> factory) {
        Entry<T> entry = new Entry<>(factory);
        TABS.put(id(name), entry);
        return entry;
    }

    // Titanium blocks
    public static final Entry<Block> SMALL_TITANIUM_BUD = regBlock("small_titanium_bud",
            () -> new AmethystClusterBlock(3, 4, BlockBehaviour.Properties.copy(Blocks.SMALL_AMETHYST_BUD)));
    public static final Entry<Block> MEDIUM_TITANIUM_BUD = regBlock("medium_titanium_bud",
            () -> new AmethystClusterBlock(4, 3, BlockBehaviour.Properties.copy(Blocks.MEDIUM_AMETHYST_BUD)));
    public static final Entry<Block> LARGE_TITANIUM_BUD = regBlock("large_titanium_bud",
            () -> new AmethystClusterBlock(5, 3, BlockBehaviour.Properties.copy(Blocks.LARGE_AMETHYST_BUD)));
    public static final Entry<Block> TITANIUM_CLUSTER = regBlock("titanium_cluster",
            () -> new AmethystClusterBlock(7, 3, BlockBehaviour.Properties.copy(Blocks.AMETHYST_CLUSTER)));
    public static final Entry<Block> BUDDING_TITANIUM = regBlock("budding_titanium",
            () -> new BuddingTitaniumBlock(BlockBehaviour.Properties.copy(Blocks.BUDDING_AMETHYST)));

    public static final Entry<Item> BUDDING_TITANIUM_ITEM = regItem("budding_titanium",
            () -> new BlockItem(BUDDING_TITANIUM.get(), new Item.Properties()));
    public static final Entry<Item> TITANIUM_CLUSTER_ITEM = regItem("titanium_cluster",
            () -> new BlockItem(TITANIUM_CLUSTER.get(), new Item.Properties()));

    // Galvan blocks
    public static final Entry<Block> SMALL_GALVAN_BUD = regBlock("small_galvan_bud",
            () -> new AmethystClusterBlock(3, 4, BlockBehaviour.Properties.copy(Blocks.SMALL_AMETHYST_BUD)));
    public static final Entry<Block> MEDIUM_GALVAN_BUD = regBlock("medium_galvan_bud",
            () -> new AmethystClusterBlock(4, 3, BlockBehaviour.Properties.copy(Blocks.MEDIUM_AMETHYST_BUD)));
    public static final Entry<Block> LARGE_GALVAN_BUD = regBlock("large_galvan_bud",
            () -> new AmethystClusterBlock(5, 3, BlockBehaviour.Properties.copy(Blocks.LARGE_AMETHYST_BUD)));
    public static final Entry<Block> GALVAN_CLUSTER = regBlock("galvan_cluster",
            () -> new AmethystClusterBlock(7, 3, BlockBehaviour.Properties.copy(Blocks.AMETHYST_CLUSTER)));
    public static final Entry<Block> BUDDING_GALVAN = regBlock("budding_galvan",
            () -> new BuddingGalvanBlock(BlockBehaviour.Properties.copy(Blocks.BUDDING_AMETHYST)));

    public static final Entry<Item> BUDDING_GALVAN_ITEM  = regItem("budding_galvan",
            () -> new BlockItem(BUDDING_GALVAN.get(), new Item.Properties()));
    public static final Entry<Item> GALVAN_CLUSTER_ITEM  = regItem("galvan_cluster",
            () -> new BlockItem(GALVAN_CLUSTER.get(), new Item.Properties()));

    // Items
    public static final Entry<Item> TITANIUM_NUGGET                   = regItem("titanium_nugget", () -> new Item(new Item.Properties()));
    public static final Entry<Item> INCOMPLETE_GALVAN_PLATE           = regItem("incomplete_galvan_plate", () -> new Item(new Item.Properties()));
    public static final Entry<Item> INCOMPLETE_GALVAN_CIRCUIT         = regItem("incomplete_galvan_circuit", () -> new Item(new Item.Properties()));
    public static final Entry<Item> INCOMPLETE_OMNITRIX               = regItem("incomplete_omnitrix", () -> new Item(new Item.Properties()));
    public static final Entry<Item> INCOMPLETE_OMNIVERSE_OMNITRIX     = regItem("incomplete_omniverse_omnitrix", () -> new Item(new Item.Properties()));
    public static final Entry<Item> INCOMPLETE_REINFORCED_GALVAN_PLATE = regItem("incomplete_reinforced_galvan_plate", () -> new Item(new Item.Properties()));
    public static final Entry<Item> INCOMPLETE_CODE_TABLET            = regItem("incomplete_tablet", () -> new Item(new Item.Properties()));

    // Creative tab
    public static final Entry<CreativeModeTab> TITANIUM_TAB = regTab("titanium_tab", () -> CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
            .title(Component.translatable("creativetab.alienxcreate.titanium_tab"))
            .icon(() -> new ItemStack(INCOMPLETE_OMNITRIX.get()))
            .displayItems((params, output) -> {
                output.accept(BUDDING_TITANIUM_ITEM.get());
                output.accept(TITANIUM_CLUSTER_ITEM.get());
                output.accept(BUDDING_GALVAN_ITEM.get());
                output.accept(GALVAN_CLUSTER_ITEM.get());
                output.accept(TITANIUM_NUGGET.get());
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
        BLOCKS.forEach((id, entry) -> consumer.accept(id, entry.get()));
    }

    public static void forEachItem(BiConsumer<ResourceLocation, Item> consumer) {
        ITEMS.forEach((id, entry) -> consumer.accept(id, entry.get()));
    }

    public static void forEachTab(BiConsumer<ResourceLocation, CreativeModeTab> consumer) {
        TABS.forEach((id, entry) -> consumer.accept(id, entry.get()));
    }

    private static ResourceLocation id(String path) {
        return new ResourceLocation(MODID, path);
    }
}