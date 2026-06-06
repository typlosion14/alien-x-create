package com.typlosion.alienxcreate.fabric;

import com.typlosion.alienxcreate.AlienXCreateCommon;
import com.typlosion.alienxcreate.ModRegistry;
import com.typlosion.alienxcreate.config.AXCConfig;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;

public class AlienXCreateFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        AXCConfig.load(FabricLoader.getInstance().getConfigDir());
        AlienXCreateCommon.init();
        registerContent();
        ModEventsFabric.register();
    }

    private static void registerContent() {
        ModRegistry.forEachBlock((id, block) -> Registry.register(BuiltInRegistries.BLOCK, id, block));
        ModRegistry.forEachItem((id, item) -> Registry.register(BuiltInRegistries.ITEM, id, item));
        ModRegistry.forEachTab((id, tab) -> Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, id, tab));
    }
}
