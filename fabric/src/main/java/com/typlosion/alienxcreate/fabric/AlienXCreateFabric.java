package com.typlosion.alienxcreate.fabric;

import com.typlosion.alienxcreate.AlienXCreateCommon;
import net.fabricmc.api.ModInitializer;

public class AlienXCreateFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        AlienXCreateCommon.init();
        ModEventsFabric.register();
    }
}
