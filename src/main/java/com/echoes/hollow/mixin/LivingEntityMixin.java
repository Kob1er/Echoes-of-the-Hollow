package com.echoes.hollow.mixin;

import com.echoes.hollow.EchoesMod;
import com.echoes.hollow.HollowEntity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.registry.tag.DamageTypeTags;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

// Броня Полых: защищает от Полых, но боится огня
@Mixin(LivingEntity.class)
public class LivingEntityMixin {
    @ModifyVariable(method = "damage", at = @At("HEAD"), argsOnly = true)
    private float echoes$hollowArmor(float amount, DamageSource source) {
        if (!((Object) this instanceof PlayerEntity player)) return amount;

        int pieces = 0;
        if (player.getEquippedStack(EquipmentSlot.HEAD).isOf(EchoesMod.HOLLOW_HELMET)) pieces++;
        if (player.getEquippedStack(EquipmentSlot.CHEST).isOf(EchoesMod.HOLLOW_CHESTPLATE)) pieces++;
        if (player.getEquippedStack(EquipmentSlot.LEGS).isOf(EchoesMod.HOLLOW_LEGGINGS)) pieces++;
        if (player.getEquippedStack(EquipmentSlot.FEET).isOf(EchoesMod.HOLLOW_BOOTS)) pieces++;

        if (source.getAttacker() instanceof HollowEntity) return amount * (1.0F - 0.1F * pieces);
        if (source.isIn(DamageTypeTags.IS_FIRE)) return amount * (1.0F + 0.15F * pieces);
        return amount;
    }
}
