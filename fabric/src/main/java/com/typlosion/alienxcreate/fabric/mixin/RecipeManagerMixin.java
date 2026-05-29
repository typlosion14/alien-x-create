package com.typlosion.alienxcreate.fabric.mixin;

import com.google.gson.JsonElement;
import com.typlosion.alienxcreate.recipe.RecipeGating;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.Map;

@Mixin(RecipeManager.class)
public class RecipeManagerMixin {

    @ModifyVariable(method = "apply", at = @At("HEAD"), argsOnly = true, index = 1)
    private Map<ResourceLocation, JsonElement> alienxcreate$filter(Map<ResourceLocation, JsonElement> map) {
        return RecipeGating.filter(map);
    }
}
