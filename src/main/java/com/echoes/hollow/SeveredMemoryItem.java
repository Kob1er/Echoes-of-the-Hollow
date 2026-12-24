package com.echoes.hollow;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.world.World;

public class SeveredMemoryItem extends Item {
    public SeveredMemoryItem(Settings settings) {
        super(settings);
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        if (!world.isClient) {
            user.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 1800, 0));
            user.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 1800, 0));
            user.addStatusEffect(new StatusEffectInstance(StatusEffects.BLINDNESS, 100, 0));
            if (user instanceof ServerPlayerEntity player) {
                HollownessState.get(player.getServer()).add(player.getUuid(), 15);
            }
        }
        return super.finishUsing(stack, world, user);
    }
}
