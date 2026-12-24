package com.echoes.hollow;

import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Item;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public final class Hollowness {
    // Полный комплект: в темноте скрывает и защищает, на ярком свету ослабляет
    private static void applyArmorSet(ServerPlayerEntity player, int light) {
        if (!wears(player, EquipmentSlot.HEAD, EchoesMod.HOLLOW_HELMET)
                || !wears(player, EquipmentSlot.CHEST, EchoesMod.HOLLOW_CHESTPLATE)
                || !wears(player, EquipmentSlot.LEGS, EchoesMod.HOLLOW_LEGGINGS)
                || !wears(player, EquipmentSlot.FEET, EchoesMod.HOLLOW_BOOTS)) return;

        if (light <= 7) {
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.INVISIBILITY, 60, 0, true, false));
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 60, 0, true, false));
        } else if (light >= 12) {
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS, 60, 0, true, false));
        }
    }

    private static boolean wears(ServerPlayerEntity player, EquipmentSlot slot, Item item) {
        return player.getEquippedStack(slot).isOf(item);
    }

    public static void tick(MinecraftServer server) {
        if (server.getTicks() % 20 != 0) return; // раз в секунду

        HollownessState state = HollownessState.get(server);
        for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
            if (player.isSpectator() || !player.isAlive()) continue;

            int light = player.getWorld().getLightLevel(player.getBlockPos().up());
            int before = state.get(player.getUuid());
            boolean onCorruption = Corruption.isCorrupted(
                    player.getWorld().getBlockState(player.getBlockPos().down()));
            if (onCorruption) {
                state.add(player.getUuid(), 2);
            } else if (light <= 4) {
                state.add(player.getUuid(), 1);
            } else if (light >= 8 && before > 0) {
                state.add(player.getUuid(), -2);
            }
            applyArmorSet(player, light);

            int value = state.get(player.getUuid());
            if (value == 0) continue;

            Formatting color = value >= 75 ? Formatting.DARK_RED
                    : value >= 50 ? Formatting.DARK_PURPLE : Formatting.GRAY;
            player.sendMessage(Text.translatable("hud.echoes.hollowness", value).formatted(color), true);

            if (value >= 50) {
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 260, 0, true, false));
            }
            if (value >= 75 && player.getRandom().nextInt(12) == 0) {
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 80, 0, true, false));
                player.playSound(SoundEvents.ENTITY_WARDEN_HEARTBEAT, SoundCategory.AMBIENT, 1.0F, 0.7F);
            }
        }
    }
}
