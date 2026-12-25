package com.echoes.hollow;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.world.World;

/** Общая основа боссов: полоса здоровья и отсутствие исчезновения. */
public abstract class HollowBossEntity extends HollowEntity {
    private final ServerBossBar bossBar;

    protected HollowBossEntity(EntityType<? extends HollowBossEntity> type, World world, BossBar.Color color) {
        super(type, world);
        this.experiencePoints = 80;
        this.bossBar = new ServerBossBar(this.getDisplayName(), color, BossBar.Style.PROGRESS);
    }

    protected static DefaultAttributeContainer.Builder attributes(double health, double speed, double damage) {
        return HollowEntity.createHollowAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, health)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, speed)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, damage)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 48.0)
                .add(EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE, 0.8);
    }

    protected abstract void abilityTick(ServerWorld world);

    @Override
    protected void mobTick() {
        super.mobTick();
        this.bossBar.setPercent(this.getHealth() / this.getMaxHealth());
        if (this.getWorld() instanceof ServerWorld world) this.abilityTick(world);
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
}
