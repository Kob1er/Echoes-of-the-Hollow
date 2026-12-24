package com.echoes.hollow;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;

public class CorruptedBlock extends Block {
    public CorruptedBlock(Settings settings) {
        super(settings);
    }

    @Override
    public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        if (random.nextInt(2) == 0) {
            Corruption.corrupt(world, pos.add(
                    random.nextInt(3) - 1, random.nextInt(3) - 1, random.nextInt(3) - 1));
        }
    }
}
