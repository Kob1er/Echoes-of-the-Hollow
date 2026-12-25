package com.echoes.hollow;

import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;

public class VeilDaggerItem extends SwordItem {
    public VeilDaggerItem(ToolMaterial material, int attackDamage, float attackSpeed, Settings settings) {
        super(material, attackDamage, attackSpeed, settings);
    }

    // Удар в спину наносит намного больше урона
    @Override
    public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (!attacker.getWorld().isClient
                && target.getRotationVec(1.0F).dotProduct(attacker.getRotationVec(1.0F)) > 0.5) {
            target.timeUntilRegen = 0;
            target.damage(target.getDamageSources().magic(), 6.0F);
        }
        return super.postHit(stack, target, attacker);
    }
}
