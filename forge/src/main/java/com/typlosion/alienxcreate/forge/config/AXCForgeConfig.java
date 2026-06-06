package com.typlosion.alienxcreate.forge.config;

import com.typlosion.alienxcreate.config.AXCConfig;
import net.minecraftforge.common.ForgeConfigSpec;

/**
 * Forge config (TOML) exposing {@code create_only}. Registered as a COMMON config so it is
 * editable from the main-menu config screen — including via MrCrayfish's Configured, which
 * auto-detects any mod using {@link ForgeConfigSpec} (no API dependency needed).
 *
 * <p>The runtime source of truth read by RecipeGating stays {@link AXCConfig#createOnly};
 * {@link #sync()} mirrors the spec value into it on config load/reload.
 */
public final class AXCForgeConfig {

    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.BooleanValue CREATE_ONLY;

    static {
        ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
        builder.push("recipes");
        CREATE_ONLY = builder
                .comment("When true, vanilla crafting-table recipes whose output is also produced by an "
                        + "Alien X Create (Create) recipe are disabled, forcing those items to be crafted through Create.")
                .translation("config.alienxcreate.create_only")
                .define("create_only", false);
        builder.pop();
        SPEC = builder.build();
    }

    private AXCForgeConfig() {}

    /** Mirror the spec value into the loader-agnostic flag read by RecipeGating. */
    public static void sync() {
        AXCConfig.createOnly = CREATE_ONLY.get();
    }
}
