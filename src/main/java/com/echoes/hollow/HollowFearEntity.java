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

public class HollowFearEntity extends HollowBossEntity {
    public HollowFearEntity(EntityType<? extends HollowFearEntity> type, World world) {
        super(type, world, BossBar.Color.PURPLE);
    }

    public static DefaultAttributeContainer.Builder createBossAttributes() {
        return HollowBossEntity.attributes(150.0, 0.3, 8.0);
    }

    private boolean calledHelp = false;

    @Override
    protected void abilityTick(ServerWorld world) {
        // Волна ужаса каждые 10 секунд
        if (this.age % 200 == 0) {
            for (ServerPlayerEntity player : world.getPlayers()) {
                if (player.squaredDistanceTo(this) < 400) {
                    player.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 100, 0));
                }
            }
            this.playSound(EchoesSounds.HEARTBEAT, 2.0F, 0.5F);
        }

        // Прыжок сквозь тень к далёкой цели
        if (this.age % 140 == 0 && this.getTarget() != null && this.squaredDistanceTo(this.getTarget()) > 36) {
            this.teleport(this.getTarget().getX(), this.getTarget().getY(), this.getTarget().getZ(), true);
        }

        // На половине здоровья зовёт помощь
        if (!this.calledHelp && this.getHealth() < this.getMaxHealth() / 2) {
            this.calledHelp = true;
            for (int i = 0; i < 3; i++) {
                EchoesMod.HOLLOW.spawn(world, this.getBlockPos(), SpawnReason.MOB_SUMMONED);
            }
        }
    }

    @Override
    public void writeCustomDataToNbt(NbtCompound nbt) {
        super.writeCustomDataToNbt(nbt);
        nbt.putBoolean("CalledHelp", this.calledHelp);
    }

    @Override
    public void readCustomDataFromNbt(NbtCompound nbt) {
        super.readCustomDataFromNbt(nbt);
        this.calledHelp = nbt.getBoolean("CalledHelp");
    }
}
