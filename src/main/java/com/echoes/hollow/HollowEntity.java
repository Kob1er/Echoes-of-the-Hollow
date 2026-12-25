package com.echoes.hollow;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.ai.goal.ActiveTargetGoal;
import net.minecraft.entity.ai.goal.LookAtEntityGoal;
import net.minecraft.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.entity.ai.goal.RevengeGoal;
import net.minecraft.entity.ai.goal.SwimGoal;
import net.minecraft.entity.ai.goal.WanderAroundFarGoal;
import net.minecraft.entity.attribute.DefaultAttributeContainer;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundEvent;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundEvents;
import net.minecraft.world.World;

public class HollowEntity extends HostileEntity {
    public HollowEntity(EntityType<? extends HollowEntity> type, World world) {
        super(type, world);
        this.experiencePoints = 8;
    }

    public static DefaultAttributeContainer.Builder createHollowAttributes() {
        return HostileEntity.createHostileAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 24.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.27)
                .add(EntityAttributes.GENERIC_ATTACK_DAMAGE, 4.0)
                .add(EntityAttributes.GENERIC_FOLLOW_RANGE, 32.0);
    }

    @Override
    protected void initGoals() {
        this.goalSelector.add(0, new SwimGoal(this));
        this.goalSelector.add(2, new MeleeAttackGoal(this, 1.0, false));
        this.goalSelector.add(7, new WanderAroundFarGoal(this, 0.8));
        this.goalSelector.add(8, new LookAtEntityGoal(this, PlayerEntity.class, 12.0F));
        this.targetSelector.add(1, new RevengeGoal(this));
        this.targetSelector.add(2, new ActiveTargetGoal<>(this, PlayerEntity.class, true));
    }

    // Идущего путём Пустоты обычные Полые считают своим
    @Override
    public boolean canTarget(LivingEntity target) {
        if (!(this instanceof HollowBossEntity) && target instanceof ServerPlayerEntity player
                && HollownessState.get(player.getServer()).getPath(player.getUuid()) == HollownessState.DARK) {
            return false;
        }
        if (!(this instanceof HollowBossEntity)
                && target.getEquippedStack(EquipmentSlot.HEAD).isOf(EchoesContent.FACELESS_MASK)) {
            return false;
        }
        return super.canTarget(target);
    }

    // Удар Полого добавляет игроку Пустотность
    @Override
    public boolean tryAttack(Entity target) {
        boolean hit = super.tryAttack(target);
        if (hit && target instanceof ServerPlayerEntity player) {
            HollownessState.get(player.getServer()).add(player.getUuid(), 10);
        }
        return hit;
    }

    // Иногда после смерти Полый оставляет очаг порчи
    @Override
    public void onDeath(DamageSource source) {
        super.onDeath(source);
        if (this.getWorld() instanceof ServerWorld world && this.random.nextInt(4) == 0) {
            Corruption.corrupt(world, this.getBlockPos().down());
        }
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return EchoesSounds.HOLLOW_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return EchoesSounds.HOLLOW_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return EchoesSounds.HOLLOW_DEATH;
    }
}
