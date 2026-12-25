package com.echoes.hollow;

import net.minecraft.item.Item;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;

public class CorruptionSeedItem extends Item {
    public CorruptionSeedItem(Settings settings) {
        super(settings);
    }

    // Намеренно сеет порчу 3x3
    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        if (context.getWorld() instanceof ServerWorld world) {
            for (BlockPos pos : BlockPos.iterate(context.getBlockPos().add(-1, 0, -1),
                    context.getBlockPos().add(1, 0, 1))) {
                Corruption.corrupt(world, pos.toImmutable());
            }
            context.getStack().decrement(1);
        }
        return ActionResult.SUCCESS;
    }
}
