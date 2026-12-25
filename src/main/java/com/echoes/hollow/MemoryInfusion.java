package com.echoes.hollow;

import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;

/** Память, вплетённая в броню: сила ценой забвения. */
public final class MemoryInfusion {
    public static boolean has(ItemStack stack) {
        return stack.getNbt() != null && stack.getNbt().getBoolean("EchoMemory");
    }

    public static void tick(ServerPlayerEntity player) {
        int count = 0;
        count += apply(player, EquipmentSlot.HEAD, StatusEffects.NIGHT_VISION, 260);
        count += apply(player, EquipmentSlot.CHEST, StatusEffects.RESISTANCE, 60);
        count += apply(player, EquipmentSlot.LEGS, StatusEffects.SPEED, 60);
        count += apply(player, EquipmentSlot.FEET, StatusEffects.JUMP_BOOST, 60);

        // Раз в две минуты за каждую вставку забывается один уровень
        if (count > 0 && player.experienceLevel > 0 && player.getRandom().nextInt(120) < count) {
            player.addExperienceLevels(-1);
        }
    }

    private static int apply(ServerPlayerEntity player, EquipmentSlot slot, StatusEffect effect, int duration) {
        if (!has(player.getEquippedStack(slot))) return 0;
        player.addStatusEffect(new StatusEffectInstance(effect, duration, 0, true, false));
        return 1;
    }
}
