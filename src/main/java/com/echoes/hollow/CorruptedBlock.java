package com.echoes.hollow;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class CorruptedBlock extends Block {
    public CorruptedBlock(Settings settings) {
        super(settings);
    }

    @Override
    public void randomTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        // Изредка сильная порча сама рвёт реальность
        if (world.getRegistryKey().equals(World.OVERWORLD) && random.nextInt(1500) == 0
                && world.getBlockState(pos.up()).isAir()
                && world.getGameRules().getBoolean(EchoesMod.CORRUPTION_SPREAD)) {
            world.setBlockState(pos.up(), EchoesBlocks.ECHO_RIFT.getDefaultState());
        }
        if (random.nextInt(2) == 0) {
            Corruption.corrupt(world, pos.add(
                    random.nextInt(3) - 1, random.nextInt(3) - 1, random.nextInt(3) - 1));
        }
    }
}
