package com.echoes.hollow;

import net.minecraft.block.BlockState;
import net.minecraft.block.FluidBlock;
import net.minecraft.fluid.FlowableFluid;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.state.StateManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;

public abstract class BlackWaterFluid extends FlowableFluid {
    @Override public Fluid getStill() { return EchoesBlocks.BLACK_WATER; }
    @Override public Fluid getFlowing() { return EchoesBlocks.FLOWING_BLACK_WATER; }
    @Override public Item getBucketItem() { return Items.AIR; }
    @Override protected boolean isInfinite(World world) { return false; }
    @Override protected void beforeBreakingBlock(WorldAccess world, BlockPos pos, BlockState state) {}
    @Override protected int getFlowSpeed(WorldView world) { return 2; }
    @Override protected int getLevelDecreasePerBlock(WorldView world) { return 2; }
    @Override public int getTickRate(WorldView world) { return 30; }
    @Override protected float getBlastResistance() { return 100.0F; }

    @Override
    public boolean matchesType(Fluid fluid) {
        return fluid == getStill() || fluid == getFlowing();
    }

    @Override
    protected boolean canBeReplacedWith(FluidState state, BlockView world, BlockPos pos, Fluid fluid,
                                        Direction direction) {
        return false;
    }

    @Override
    protected BlockState toBlockState(FluidState state) {
        return EchoesBlocks.BLACK_WATER_BLOCK.getDefaultState()
                .with(FluidBlock.LEVEL, getBlockStateLevel(state));
    }

    public static class Still extends BlackWaterFluid {
        @Override public int getLevel(FluidState state) { return 8; }
        @Override public boolean isStill(FluidState state) { return true; }
    }

    public static class Flowing extends BlackWaterFluid {
        @Override
        protected void appendProperties(StateManager.Builder<Fluid, FluidState> builder) {
            super.appendProperties(builder);
            builder.add(LEVEL);
        }

        @Override public int getLevel(FluidState state) { return state.get(LEVEL); }
        @Override public boolean isStill(FluidState state) { return false; }
    }
}
