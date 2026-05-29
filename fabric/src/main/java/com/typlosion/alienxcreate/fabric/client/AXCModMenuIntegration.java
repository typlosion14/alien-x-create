package com.typlosion.alienxcreate.fabric.client;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.fabricmc.loader.api.FabricLoader;

/**
 * Mod Menu integration (optional). This class is only loaded when Mod Menu is present, because
 * Mod Menu is what invokes the {@code modmenu} entrypoint. Cloth Config classes are referenced
 * only inside {@link AXCClothScreen}, which is loaded lazily and only when Cloth is installed.
 */
public class AXCModMenuIntegration implements ModMenuApi {

    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        if (!FabricLoader.getInstance().isModLoaded("cloth-config2")) {
            // No Cloth Config -> no config screen (button hidden). Avoids loading Cloth classes.
            return parent -> null;
        }
        return AXCClothScreen::create;
    }
}
