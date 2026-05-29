package com.typlosion.alienxcreate.forge.worldgen;

import com.typlosion.alienxcreate.ModRegistry;
import com.typlosion.alienxcreate.forge.AlienXCreateForge;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.DatapackBuiltinEntriesProvider;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class ModWorldGenProvider extends DatapackBuiltinEntriesProvider {
    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, AlienXCreateForge.ModConfiguredFeatures::bootstrap)
            .add(Registries.PLACED_FEATURE, AlienXCreateForge.ModPlacedFeatures::bootstrap);

    public ModWorldGenProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Set.of(ModRegistry.MODID));
    }
}
