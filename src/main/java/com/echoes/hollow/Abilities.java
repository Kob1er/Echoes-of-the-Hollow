package com.echoes.hollow;

import net.fabricmc.fabric.api.entity.event.v1.ServerEntityCombatEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public final class Abilities {
    public static void init() {
        // Пустотность 75+: присесть и нажать пустой рукой по заражённому блоку, чтобы пройти сквозь стену
        UseBlockCallback.EVENT.register((user, world, hand, hit) -> {
            if (hand != Hand.MAIN_HAND || !(user instanceof ServerPlayerEntity player) || !player.isSneaking()
                    || !player.getStackInHand(hand).isEmpty()
                    || !Corruption.isCorrupted(world.getBlockState(hit.getBlockPos()))
                    || HollownessState.get(player.getServer()).get(player.getUuid()) < 75) {
                return ActionResult.PASS;
            }
            Direction direction = player.getHorizontalFacing();
            boolean passedWall = false;
            for (int i = 1; i <= 4; i++) {
                BlockPos next = player.getBlockPos().offset(direction, i);
                boolean free = world.getBlockState(next).isAir() && world.getBlockState(next.up()).isAir();
                if (!free) {
                    passedWall = true;
                } else if (passedWall) {
                    player.requestTeleport(next.getX() + 0.5, next.getY(), next.getZ() + 0.5);
                    return ActionResult.SUCCESS;
                }
            }
            return ActionResult.PASS;
        });

        // Жертва: животное, убитое Кинжалом Завесы у алтаря
        ServerEntityCombatEvents.AFTER_KILLED_OTHER_ENTITY.register((world, killer, killed) -> {
            if (!(killer instanceof ServerPlayerEntity player) || !(killed instanceof AnimalEntity)
                    || !player.getMainHandStack().isOf(EchoesMod.VEIL_DAGGER)) return;
            for (BlockPos pos : BlockPos.iterate(killed.getBlockPos().add(-4, -2, -4),
                    killed.getBlockPos().add(4, 2, 4))) {
                if (world.getBlockState(pos).isOf(EchoesBlocks.HOLLOW_ALTAR) && AltarBlock.hasPillars(world, pos)) {
                    killed.dropStack(new ItemStack(EchoesMod.ECHO_RESIDUE));
                    HollownessState.get(world.getServer()).add(player.getUuid(), 10);
                    world.spawnParticles(ParticleTypes.SCULK_SOUL, pos.getX() + 0.5, pos.getY() + 1.2,
                            pos.getZ() + 0.5, 20, 0.4, 0.4, 0.4, 0.03);
                    return;
                }
            }
        });

        // В Эхо обычные мобы искажены
        ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
            if (world.getRegistryKey().equals(EchoRiftBlock.ECHO) && entity instanceof HostileEntity mob
                    && !(entity instanceof HollowEntity)) {
                mob.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, -1, 0));
                mob.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, -1, 0));
                mob.setCustomName(Text.translatable("entity.echoes.distorted", mob.getType().getName()));
            }
        });
    }
}
