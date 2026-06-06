package com.typlosion.alienxcreate.forge;

import com.simibubi.create.content.kinetics.crank.HandCrankBlock;
import com.simibubi.create.content.processing.burner.BlazeBurnerBlock;
import com.simibubi.create.content.processing.burner.BlazeBurnerBlockEntity;
import com.typlosion.alienxcreate.ModEvents;
import com.typlosion.alienxcreate.ModRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.lang.reflect.Method;
import java.util.Set;

@Mod.EventBusSubscriber(modid = ModRegistry.MODID)
public class ModEventsForge {
    @SubscribeEvent
    public static void isUsingWhileBeingAlien(PlayerInteractEvent.RightClickBlock event) {
        Level level = event.getLevel();
        if (level.isClientSide) return;

        BlockState state = level.getBlockState(event.getPos());
        Player player = event.getEntity();
        BlockPos pos = event.getPos();
        BlockEntity be = level.getBlockEntity(pos);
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
