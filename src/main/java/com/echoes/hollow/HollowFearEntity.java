package com.echoes.hollow;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;

/** Босс: вырезанный из мира страх. */
public class HollowFearEntity extends HollowEntity {
    private final ServerBossBar bossBar;
    private boolean calledHelp = false;

    public HollowFearEntity(EntityType<? extends HollowFearEntity> type, World world) {
        super(type, world);
        this.experiencePoints = 80;
        this.bossBar = new ServerBossBar(this.getDisplayName(), BossBar.Color.PURPLE, BossBar.Style.PROGRESS);
    }

    public static DefaultAttributeContainer.Builder createFearAttributes() {
        return HollowEntity.createHollowAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 150.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.3)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 8.0)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 48.0)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.8);
    }

    @Override
    protected void mobTick() {
        super.mobTick();
        this.bossBar.setPercent(this.getHealth() / this.getMaxHealth());
        if (!(this.getWorld() instanceof ServerWorld world)) return;

        // Волна ужаса каждые 10 секунд
        if (this.age % 200 == 0) {
            for (ServerPlayerEntity player : world.getPlayers()) {
                if (player.squaredDistanceTo(this) < 400) {
                    player.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS, 100, 0));
                }
            }
            this.playSound(SoundEvents.ENTITY_WARDEN_HEARTBEAT, 2.0F, 0.5F);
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
    public void onStartedTrackingBy(ServerPlayerEntity player) {
        super.onStartedTrackingBy(player);
        this.bossBar.addPlayer(player);
    }

    @Override
    public void onStoppedTrackingBy(ServerPlayerEntity player) {
        super.onStoppedTrackingBy(player);
        this.bossBar.removePlayer(player);
    }

    @Override
    public boolean cannotDespawn() {
        return true;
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
