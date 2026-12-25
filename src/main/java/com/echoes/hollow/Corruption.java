package com.echoes.hollow;

import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.PillarBlock;
import net.minecraft.block.PlantBlock;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public final class Corruption {
    public static final int SEAL_RADIUS = 8;
    public static final int SEAL_HEIGHT = 4;

    public static boolean isCorrupted(BlockState state) {
        return state.isOf(EchoesBlocks.BLACK_WATER_BLOCK) || state.isOf(EchoesBlocks.HOLLOW_SOIL) || state.isOf(EchoesBlocks.HOLLOW_STONE)
                || state.isOf(EchoesContent.HOLLOW_LOG);
    }

    public static void corrupt(ServerWorld world, BlockPos pos) {
        if (!world.getGameRules().getBoolean(EchoesMod.CORRUPTION_SPREAD)) return;

        BlockState state = world.getBlockState(pos);
        BlockState result;
        if (state.isOf(Blocks.WATER) && state.getFluidState().isStill()) {
            if (!isSealed(world, pos)) world.setBlockState(pos, EchoesBlocks.BLACK_WATER_BLOCK.getDefaultState());
            return;
        }
        if (state.isIn(BlockTags.DIRT)) {
            result = EchoesBlocks.HOLLOW_SOIL.getDefaultState();
        } else if (state.isIn(BlockTags.BASE_STONE_OVERWORLD)) {
            result = EchoesBlocks.HOLLOW_STONE.getDefaultState();
        } else if (state.isIn(BlockTags.LOGS)) {
            result = EchoesContent.HOLLOW_LOG.getDefaultState();
            if (state.contains(PillarBlock.AXIS)) {
                result = result.with(PillarBlock.AXIS, state.get(PillarBlock.AXIS));
            }
        } else {
            return;
        }
        // Порча ползёт только по поверхности (в том числе по стенам пещер)
        if (!isExposed(world, pos) || isSealed(world, pos)) return;

        world.setBlockState(pos, result);
        // Растения вянут
        if (world.getBlockState(pos.up()).getBlock() instanceof PlantBlock) {
            world.breakBlock(pos.up(), false);
        }
    }

    private static boolean isExposed(ServerWorld world, BlockPos pos) {
        for (Direction direction : Direction.values()) {
            if (!world.getBlockState(pos.offset(direction)).isOpaque()) return true;
        }
        return false;
    }

    private static boolean isSealed(ServerWorld world, BlockPos pos) {
        for (BlockPos check : BlockPos.iterate(
                pos.add(-SEAL_RADIUS, -SEAL_HEIGHT, -SEAL_RADIUS),
                pos.add(SEAL_RADIUS, SEAL_HEIGHT, SEAL_RADIUS))) {
            if (world.getBlockState(check).isOf(EchoesBlocks.SEAL_ANCHOR)) return true;
        }
        return false;
    }
}
