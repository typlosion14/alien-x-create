package com.typlosion.alienxcreate.recipe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.typlosion.alienxcreate.ModRegistry;
import com.typlosion.alienxcreate.config.AXCConfig;
import net.minecraft.resources.ResourceLocation;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * When {@link AXCConfig#createOnly} is enabled, removes vanilla crafting-table recipes
 * (minecraft:crafting_shaped / crafting_shapeless) whose output item is also produced by
 * an alienxcreate {@code create:*} recipe. This forces those items to be crafted through
 * Create rather than a crafting table.
 *
 * <p>Operates purely on the raw recipe JSON map handed to {@code RecipeManager#apply},
 * so it needs no RegistryAccess and stays loader-agnostic. Loader-specific mixins simply
 * call {@link #filter(Map)}.
 */
public final class RecipeGating {

    private static final String MODID = "alienxcreate";

    private RecipeGating() {}

    public static Map<ResourceLocation, JsonElement> filter(Map<ResourceLocation, JsonElement> in) {
        if (!AXCConfig.createOnly) {
            return in;
        }

        // Pass 1: items produced by an alienxcreate Create recipe.
        Set<String> gatedItems = new HashSet<>();
        for (Map.Entry<ResourceLocation, JsonElement> entry : in.entrySet()) {
            if (!MODID.equals(entry.getKey().getNamespace())) {
                continue;
            }
            JsonObject obj = asObject(entry.getValue());
            if (obj == null) {
                continue;
            }
            String type = optString(obj, "type");
            if (type == null || !type.startsWith("create:")) {
                continue;
            }
            collectOutputs(obj, gatedItems);
        }

        if (gatedItems.isEmpty()) {
            return in;
        }

        // Pass 2: drop vanilla crafting-table recipes producing a gated item.
        Map<ResourceLocation, JsonElement> out = new HashMap<>(in);
        int removed = 0;
        for (Map.Entry<ResourceLocation, JsonElement> entry : in.entrySet()) {
            JsonObject obj = asObject(entry.getValue());
            if (obj == null) {
                continue;
            }
            String type = optString(obj, "type");
            if (!"minecraft:crafting_shaped".equals(type) && !"minecraft:crafting_shapeless".equals(type)) {
                continue;
            }
            String result = craftingResultItem(obj);
            if (result != null && gatedItems.contains(result)) {
                out.remove(entry.getKey());
                removed++;
            }
        }

        ModRegistry.LOGGER.info("[alienxcreate] create_only: removed {} vanilla crafting recipe(s) for {} Create-gated item(s)",
                removed, gatedItems.size());
        return out;
    }

    /** Adds the output item ids of a Create recipe (results[] array and/or single result). */
    private static void collectOutputs(JsonObject obj, Set<String> sink) {
        if (obj.has("results") && obj.get("results").isJsonArray()) {
            JsonArray results = obj.getAsJsonArray("results");
            for (JsonElement el : results) {
                String item = itemId(el);
                if (item != null) {
                    sink.add(item);
                }
            }
        }
        if (obj.has("result")) {
            String item = itemId(obj.get("result"));
            if (item != null) {
                sink.add(item);
            }
        }
    }

    /** Output item of a vanilla crafting recipe: result is an object {item,count} (or a bare string). */
    private static String craftingResultItem(JsonObject obj) {
        return obj.has("result") ? itemId(obj.get("result")) : null;
    }

    /** Extracts an item id from a result element: {"item":"id"}, {"id":"id"} or a bare "id" string. */
    private static String itemId(JsonElement el) {
        if (el == null) {
            return null;
        }
        if (el.isJsonPrimitive()) {
            return el.getAsString();
        }
        if (el.isJsonObject()) {
            JsonObject o = el.getAsJsonObject();
            if (o.has("item")) {
                return optString(o, "item");
            }
            if (o.has("id")) {
                return optString(o, "id");
            }
        }
        return null;
    }

    private static JsonObject asObject(JsonElement el) {
        return (el != null && el.isJsonObject()) ? el.getAsJsonObject() : null;
    }

    private static String optString(JsonObject obj, String key) {
        return (obj.has(key) && obj.get(key).isJsonPrimitive()) ? obj.get(key).getAsString() : null;
    }
}
