package com.typlosion.alienxcreate.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.typlosion.alienxcreate.ModRegistry;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Tiny JSON config stored at {@code <configDir>/alienxcreate.json} (dependency-free; Gson is
 * bundled with Minecraft). It is the standalone backend on <b>Fabric</b>: {@link #load(Path)} at
 * init, and an optional in-game GUI (Mod Menu + Cloth Config) edits the same value via {@link #save()}.
 *
 * <p>On <b>Forge</b> this JSON is NOT used: the value comes from a {@code ForgeConfigSpec}
 * (see {@code forge}'s {@code AXCForgeConfig}, editable via Configured). Either way,
 * {@link #createOnly} is the runtime flag read by RecipeGating.
 */
public final class AXCConfig {

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final String FILE_NAME = "alienxcreate.json";
    private static final String KEY_CREATE_ONLY = "create_only";

    /**
     * When true, vanilla crafting-table recipes whose output is also produced by an
     * alienxcreate Create recipe are removed at recipe load (see RecipeGating).
     */
    public static boolean createOnly = false;

    /** Resolved config file, remembered at {@link #load(Path)} so {@link #save()} can write back. */
    private static Path configFile;

    private AXCConfig() {}

    public static void load(Path configDir) {
        configFile = configDir.resolve(FILE_NAME);
        try {
            if (Files.exists(configFile)) {
                JsonObject json = GSON.fromJson(Files.newBufferedReader(configFile), JsonObject.class);
                if (json != null && json.has(KEY_CREATE_ONLY)) {
                    createOnly = json.get(KEY_CREATE_ONLY).getAsBoolean();
                }
            } else {
                save();
            }
        } catch (Exception e) {
            ModRegistry.LOGGER.error("[alienxcreate] Failed to read {}, using defaults", configFile, e);
        }
    }

    /** Persists the current {@link #createOnly} value to the config file (used by the optional GUI). */
    public static void save() {
        if (configFile == null) {
            return;
        }
        JsonObject json = new JsonObject();
        json.addProperty(KEY_CREATE_ONLY, createOnly);
        try {
            Files.createDirectories(configFile.getParent());
            Files.writeString(configFile, GSON.toJson(json));
        } catch (IOException e) {
            ModRegistry.LOGGER.error("[alienxcreate] Failed to write config to {}", configFile, e);
        }
    }
}
