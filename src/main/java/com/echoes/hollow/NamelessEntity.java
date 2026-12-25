package com.echoes.hollow;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;

public class NamelessEntity extends HollowBossEntity {
    public NamelessEntity(EntityType<? extends NamelessEntity> type, World world) {
        super(type, world, BossBar.Color.WHITE);
    }

    public static DefaultAttributeContainer.Builder createBossAttributes() {
        return HollowBossEntity.attributes(220.0, 0.32, 10.0);
    }

    @Override
    protected void abilityTick(ServerWorld world) {
        // Появляется вплотную и на миг стирает зрение
        if (this.age % 160 == 0 && this.getTarget() instanceof ServerPlayerEntity player) {
            this.teleport(player.getX(), player.getY(), player.getZ(), true);
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 40, 0));
            this.playSound(EchoesSounds.HEARTBEAT, 2.0F, 1.4F);
        }
    }

    // Крадёт память: каждый удар отнимает уровень опыта
    @Override
    public boolean tryAttack(Entity target) {
        boolean hit = super.tryAttack(target);
        if (hit && target instanceof ServerPlayerEntity player && player.experienceLevel > 0) {
            player.addExperienceLevels(-1);
        }
        return hit;
    }
}
