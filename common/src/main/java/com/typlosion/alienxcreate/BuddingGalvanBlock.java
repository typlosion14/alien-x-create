package com.typlosion.alienxcreate;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class BuddingGalvanBlock extends Block {
    private static final Direction[] DIRECTIONS = Direction.values();

    public BuddingGalvanBlock(Properties properties) {
        super(properties);
    }

    @Override
    public boolean isRandomlyTicking(BlockState state) {
        return true;
    }

    @Override
    public void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (random.nextInt(4) == 0) {
            Direction direction = DIRECTIONS[random.nextInt(DIRECTIONS.length)];
            BlockPos targetPos = pos.relative(direction);
            BlockState targetState = level.getBlockState(targetPos);

            Block block = null;
            boolean canGrow = canGrowInto(targetState);

            if (canGrow) {
                block = ModRegistry.SMALL_GALVAN_BUD.get();
            } else if (targetState.is(ModRegistry.SMALL_GALVAN_BUD.get())
                    && targetState.getValue(AmethystClusterBlock.FACING) == direction) {
                block = ModRegistry.MEDIUM_GALVAN_BUD.get();
            } else if (targetState.is(ModRegistry.MEDIUM_GALVAN_BUD.get())
                    && targetState.getValue(AmethystClusterBlock.FACING) == direction) {
                block = ModRegistry.LARGE_GALVAN_BUD.get();
            } else if (targetState.is(ModRegistry.LARGE_GALVAN_BUD.get())
                    && targetState.getValue(AmethystClusterBlock.FACING) == direction) {
                block = ModRegistry.GALVAN_CLUSTER.get();
            }

            if (block != null) {
                level.setBlockAndUpdate(targetPos,
                        block.defaultBlockState()
                                .setValue(AmethystClusterBlock.FACING, direction)
                                .setValue(AmethystClusterBlock.WATERLOGGED, false)
                );
            }
        }
    }

    private boolean canGrowInto(BlockState state) {
        return state.isAir() || state.is(Blocks.WATER);
    }
}
