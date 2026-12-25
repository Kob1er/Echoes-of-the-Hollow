package com.echoes.hollow;

import net.minecraft.entity.EntityType;
import net.minecraft.world.World;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;

public class WhispererEntity extends HollowEntity {
    public WhispererEntity(EntityType<? extends WhispererEntity> type, World world) {
        super(type, world);
    }

    // Шёпот рядом с ним наполняет Пустотой
    @Override
    protected void mobTick() {
        super.mobTick();
        if (this.age % 100 != 0 || !(this.getWorld() instanceof ServerWorld world)) return;
        for (ServerPlayerEntity player : world.getPlayers()) {
            if (player.squaredDistanceTo(this) < 144 && !player.isCreative() && !player.isSpectator()) {
                HollownessState.get(world.getServer()).add(player.getUuid(), 3);
                player.playSound(SoundEvents.ENTITY_VEX_AMBIENT, this.getSoundCategory(), 1.0F, 0.4F);
            }
        }
    }
}
