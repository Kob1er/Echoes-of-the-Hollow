package com.echoes.hollow;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class MemoryLanternBlock extends Block {
    public MemoryLanternBlock(Settings settings) {
        super(settings);
    }

    @Override
    public void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
        world.scheduleBlockTick(pos, this, 40);
    }

    // Свет памяти понемногу убирает Пустотность у тех, кто рядом
    @Override
    public void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        HollownessState data = HollownessState.get(world.getServer());
        for (ServerPlayerEntity player : world.getPlayers()) {
            if (player.getBlockPos().isWithinDistance(pos, 8.0) && data.get(player.getUuid()) > 0) {
                data.add(player.getUuid(), -2);
            }
        }
        world.scheduleBlockTick(pos, this, 40);
    }
}
