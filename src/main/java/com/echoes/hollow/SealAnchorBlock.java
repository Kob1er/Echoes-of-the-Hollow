package com.echoes.hollow;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class SealAnchorBlock extends Block {
    public SealAnchorBlock(Settings settings) {
        super(settings);
    }

    @Override
    public void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
        world.scheduleBlockTick(pos, this, 20);
    }

    // Раз в секунду очищает несколько случайных блоков вокруг
    @Override
    public void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        int r = Corruption.SEAL_RADIUS;
        int h = Corruption.SEAL_HEIGHT;
        for (int i = 0; i < 48; i++) {
            BlockPos target = pos.add(random.nextInt(r * 2 + 1) - r,
                    random.nextInt(h * 2 + 1) - h, random.nextInt(r * 2 + 1) - r);
            BlockState found = world.getBlockState(target);
            if (!Corruption.isCorrupted(found)) continue;

            BlockState clean = found.isOf(EchoesBlocks.HOLLOW_STONE)
                    ? Blocks.STONE.getDefaultState() : Blocks.DIRT.getDefaultState();
            if (found.isOf(EchoesContent.HOLLOW_LOG)) clean = Blocks.OAK_LOG.getDefaultState();
            if (found.isOf(EchoesBlocks.BLACK_WATER_BLOCK)) clean = Blocks.WATER.getDefaultState();
            world.setBlockState(target, clean);
            world.spawnParticles(ParticleTypes.END_ROD, target.getX() + 0.5, target.getY() + 1.1,
                    target.getZ() + 0.5, 4, 0.3, 0.2, 0.3, 0.01);
        }
        world.scheduleBlockTick(pos, this, 20);
    }
}
