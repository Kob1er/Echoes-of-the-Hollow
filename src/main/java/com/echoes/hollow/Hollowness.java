package com.echoes.hollow;

import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Item;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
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

    public static final Identifier SYNC = new Identifier(EchoesMod.MOD_ID, "hollowness");

    private static void applyWorldEffects(MinecraftServer server, ServerPlayerEntity player,
                                          int value, int light, int path) {
        // Тени слушаются того, в ком много Пустоты
        if (value >= 75 && light <= 7) {
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 60, 0, true, false));
            if (player.isSneaking()) {
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.INVISIBILITY, 60, 0, true, false));
            }
        }
        // Галлюцинации: эти звуки слышишь только ты
        if (value >= 75 && player.getRandom().nextInt(20) == 0) {
            SoundEvent[] sounds = {SoundEvents.ENTITY_CREEPER_PRIMED, SoundEvents.ENTITY_ZOMBIE_AMBIENT,
                    SoundEvents.BLOCK_WOODEN_DOOR_OPEN, SoundEvents.ENTITY_ENDERMAN_STARE};
            player.playSound(sounds[player.getRandom().nextInt(sounds.length)], SoundCategory.AMBIENT, 0.6F, 0.8F);
        }
        // Странная гравитация Эхо
        if (player.getWorld().getRegistryKey().equals(EchoRiftBlock.ECHO) && player.getRandom().nextInt(30) == 0) {
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.JUMP_BOOST, 120, 1, true, false));
            player.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOW_FALLING, 120, 0, true, false));
        }
        // Хранитель Печати ослабляет Полых вокруг себя
        if (path == HollownessState.LIGHT) {
            for (HollowEntity hollow : player.getWorld().getEntitiesByClass(HollowEntity.class,
                    player.getBoundingBox().expand(8.0), entity -> entity.isAlive())) {
                hollow.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 60, 0));
                hollow.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS, 60, 0));
            }
        }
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
            MemoryInfusion.tick(player);
            // Чёрная вода вязкая
            if (player.getWorld().getBlockState(player.getBlockPos()).isOf(EchoesBlocks.BLACK_WATER_BLOCK)) {
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 40, 1, true, false));
                state.add(player.getUuid(), 2);
            }

            int path = state.getPath(player.getUuid());
            if (path == HollownessState.LIGHT) {
                if (state.get(player.getUuid()) > 25) state.set(player.getUuid(), 25);
                if (light >= 8) {
                    player.addStatusEffect(new StatusEffectInstance(StatusEffects.RESISTANCE, 60, 0, true, false));
                }
            } else if (path == HollownessState.DARK) {
                state.set(player.getUuid(), 100);
                if (light <= 7) {
                    player.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH, 60, 0, true, false));
                } else if (light >= 12) {
                    player.addStatusEffect(new StatusEffectInstance(StatusEffects.WEAKNESS, 60, 0, true, false));
                }
            }

            int value = state.get(player.getUuid());
            PacketByteBuf buf = PacketByteBufs.create();
            buf.writeInt(value);
            ServerPlayNetworking.send(player, SYNC, buf);
            applyWorldEffects(server, player, value, light, path);
            if (value == 0) continue;

            if (value >= 50) {
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 260, 0, true, false));
            }
            if (value >= 75 && path != HollownessState.DARK && player.getRandom().nextInt(12) == 0) {
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.SLOWNESS, 80, 0, true, false));
                player.playSound(EchoesSounds.HEARTBEAT, SoundCategory.AMBIENT, 1.0F, 0.7F);
            }
        }
    }
}
