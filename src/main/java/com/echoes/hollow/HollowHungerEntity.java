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

public class HollowHungerEntity extends HollowBossEntity {
    public HollowHungerEntity(EntityType<? extends HollowHungerEntity> type, World world) {
        super(type, world, BossBar.Color.RED);
    }

    public static DefaultAttributeContainer.Builder createBossAttributes() {
        return HollowBossEntity.attributes(200.0, 0.27, 9.0);
    }

    @Override
    protected void abilityTick(ServerWorld world) {
        // Волна голода каждые 5 секунд
        if (this.age % 100 == 0) {
            for (ServerPlayerEntity player : world.getPlayers()) {
                if (player.squaredDistanceTo(this) < 256) {
                    player.addStatusEffect(new StatusEffectInstance(StatusEffects.HUNGER, 100, 2));
                }
            }
        }
    }

    // Пожирает жизнь: лечится с каждым ударом
    @Override
    public boolean tryAttack(Entity target) {
        boolean hit = super.tryAttack(target);
        if (hit) this.heal(8.0F);
        return hit;
    }
}
