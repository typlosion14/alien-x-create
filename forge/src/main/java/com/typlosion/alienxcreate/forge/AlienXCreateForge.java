package com.typlosion.alienxcreate.forge;

import com.typlosion.alienxcreate.AlienXCreateCommon;
import com.typlosion.alienxcreate.ModRegistry;
import com.typlosion.alienxcreate.forge.worldgen.ModWorldGenProvider;
import com.typlosion.alienxcreate.worldgen.GeodeTitanium;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.*;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

import java.util.List;

@Mod(ModRegistry.MODID)
public class AlienXCreateForge {

    public AlienXCreateForge(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();
        modEventBus.addListener(this::gatherData);
        AlienXCreateCommon.init();
    }

    private void gatherData(GatherDataEvent event) {
        event.getGenerator().addProvider(event.includeServer(),
                new ModWorldGenProvider(event.getGenerator().getPackOutput(), event.getLookupProvider()));
    }

    public static class ModConfiguredFeatures {
        public static void bootstrap(BootstapContext<ConfiguredFeature<?, ?>> context) {
            GeodeTitanium.init();
            context.register(
                    ModRegistry.TITANIUM_GEODE_KEY,
                    new ConfiguredFeature<>(Feature.GEODE, GeodeTitanium.TITANIUM_GEODE_CONFIG)
            );
        }
    }

    public static class ModPlacedFeatures {
        public static void bootstrap(BootstapContext<PlacedFeature> context) {
            HolderGetter<ConfiguredFeature<?, ?>> configured = context.lookup(Registries.CONFIGURED_FEATURE);
            Holder<ConfiguredFeature<?, ?>> geode = configured.getOrThrow(ModRegistry.TITANIUM_GEODE_KEY);
            context.register(
                    ModRegistry.TITANIUM_GEODE_PLACED,
                    new PlacedFeature(geode, List.of(
                            RarityFilter.onAverageOnceEvery(50),
                            InSquarePlacement.spread(),
                            HeightRangePlacement.uniform(
                                    VerticalAnchor.absolute(-58),
                                    VerticalAnchor.absolute(30)
                            ),
                            BiomeFilter.biome()
                    ))
            );
        }
    }
}
