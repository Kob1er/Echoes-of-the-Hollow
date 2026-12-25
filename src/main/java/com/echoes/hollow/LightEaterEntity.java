package com.echoes.hollow;

import net.minecraft.entity.EntityType;
import net.minecraft.world.World;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.GameRules;

public class LightEaterEntity extends HollowEntity {
    public LightEaterEntity(EntityType<? extends LightEaterEntity> type, World world) {
        super(type, world);
    }

    // Гасит факелы и фонари (они выпадают предметами)
    @Override
    protected void mobTick() {
        super.mobTick();
        if (this.age % 40 != 0 || !(this.getWorld() instanceof ServerWorld world)) return;
        if (!world.getGameRules().getBoolean(GameRules.DO_MOB_GRIEFING)) return;
        for (BlockPos pos : BlockPos.iterate(this.getBlockPos().add(-4, -2, -4), this.getBlockPos().add(4, 3, 4))) {
            BlockState state = world.getBlockState(pos);
            if (state.isOf(Blocks.TORCH) || state.isOf(Blocks.WALL_TORCH) || state.isOf(Blocks.LANTERN)
                    || state.isOf(Blocks.SOUL_TORCH) || state.isOf(Blocks.SOUL_WALL_TORCH)
                    || state.isOf(Blocks.SOUL_LANTERN)) {
                world.breakBlock(pos, true);
                return;
            }
        }
    }
}
