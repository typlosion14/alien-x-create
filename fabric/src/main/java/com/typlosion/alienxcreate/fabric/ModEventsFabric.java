package com.typlosion.alienxcreate.fabric;

import com.simibubi.create.content.kinetics.crank.HandCrankBlock;
import com.simibubi.create.content.processing.burner.BlazeBurnerBlock;
import com.simibubi.create.content.processing.burner.BlazeBurnerBlockEntity;
import com.typlosion.alienxcreate.ModEvents;
import com.typlosion.alienxcreate.ModRegistry;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.GenerationStep;

import java.lang.reflect.Method;
import java.util.Set;

public class ModEventsFabric {
    public static void register() {
        UseBlockCallback.EVENT.register((player, world, hand, hitResult) -> {
            if (world.isClientSide()) return InteractionResult.PASS;

            BlockPos pos = hitResult.getBlockPos();
            BlockState state = world.getBlockState(pos);
            BlockEntity be = world.getBlockEntity(pos);
            Set<String> playerTags = player.getTags();

            if (playerTags.contains(ModEvents.AlienTransformedTag)) {
                if (state.getBlock() instanceof HandCrankBlock
                        && ModEvents.setContainsArray(playerTags, ModEvents.StrongAlien)) {
                    player.getFoodData().setExhaustion(0.0F);
                } else if (state.getBlock() instanceof BlazeBurnerBlock
                        && be instanceof BlazeBurnerBlockEntity burner
                        && hasBlazeAndCanBeFuel(burner)
                        && ModEvents.setContainsArray(playerTags, ModEvents.HeatAlien)) {
                    onBlazeBurnerUse(burner, player, pos);
                }
            }
            return InteractionResult.PASS;
        });

        BiomeModifications.addFeature(
                BiomeSelectors.foundInOverworld(),
                GenerationStep.Decoration.UNDERGROUND_DECORATION,
                ModRegistry.TITANIUM_GEODE_PLACED
        );
    }

    private static void onBlazeBurnerUse(BlazeBurnerBlockEntity burner, Player player, BlockPos pos) {
        ItemStack fuel = new ItemStack(Items.BLAZE_ROD);
        try {
            Method method = BlazeBurnerBlockEntity.class.getDeclaredMethod("tryUpdateFuel", ItemStack.class, boolean.class, boolean.class);
            method.setAccessible(true);
            method.invoke(burner, fuel, false, false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static boolean hasBlazeAndCanBeFuel(BlazeBurnerBlockEntity burner) {
        return burner.getRemainingBurnTime() < BlazeBurnerBlockEntity.MAX_HEAT_CAPACITY;
    }
}
