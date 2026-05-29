package com.typlosion.alienxcreate.fabric.client;

import com.typlosion.alienxcreate.config.AXCConfig;
import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/**
 * Builds the Cloth Config screen for the mod's settings. Referenced only via a method reference
 * from {@link AXCModMenuIntegration}, so this class (and the Cloth API) is only loaded when both
 * Mod Menu and Cloth Config are present and the screen is opened.
 *
 * <p>Edits the same value as the standalone JSON backend ({@link AXCConfig}) and persists via
 * {@link AXCConfig#save()}.
 */
public final class AXCClothScreen {

    private AXCClothScreen() {}

    public static Screen create(Screen parent) {
        ConfigBuilder builder = ConfigBuilder.create()
                .setParentScreen(parent)
                .setTitle(Component.translatable("title.alienxcreate.config"));

        ConfigEntryBuilder entries = builder.entryBuilder();
        ConfigCategory general = builder.getOrCreateCategory(
                Component.translatable("config.alienxcreate.category.general"));

        general.addEntry(entries
                .startBooleanToggle(Component.translatable("config.alienxcreate.create_only"), AXCConfig.createOnly)
                .setDefaultValue(false)
                .setTooltip(Component.translatable("config.alienxcreate.create_only.tooltip"))
                .setSaveConsumer(value -> {
                    AXCConfig.createOnly = value;
                    AXCConfig.save();
                })
                .build());

        return builder.build();
    }
}
