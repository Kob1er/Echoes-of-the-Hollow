package com.echoes.hollow;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;

public class FacelessEntity extends HollowBossEntity {
    public FacelessEntity(EntityType<? extends FacelessEntity> type, World world) {
        super(type, world, BossBar.Color.BLUE);
    }

    public static DefaultAttributeContainer.Builder createBossAttributes() {
        return HollowBossEntity.attributes(240.0, 0.3, 10.0);
    }

    // Меняется местами с целью и путает взгляд
    @Override
    protected void abilityTick(ServerWorld world) {
        if (this.age % 150 == 0 && this.getTarget() instanceof ServerPlayerEntity player) {
            double x = this.getX();
            double y = this.getY();
            double z = this.getZ();
            this.refreshPositionAfterTeleport(player.getX(), player.getY(), player.getZ());
            player.requestTeleport(x, y, z);
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 140, 0));
            this.playSound(SoundEvents.ENTITY_ENDERMAN_TELEPORT, 1.5F, 0.6F);
        }
    }
}
