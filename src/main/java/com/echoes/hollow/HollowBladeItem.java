package com.echoes.hollow;

import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;

public class HollowBladeItem extends SwordItem {
    private static final int DARK_LIGHT_LEVEL = 7;
    private static final float DARK_BONUS_DAMAGE = 4.0F;

    public HollowBladeItem(ToolMaterial material, int attackDamage, float attackSpeed, Settings settings) {
        super(material, attackDamage, attackSpeed, settings);
    }

    @Override
    public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        if (attacker.getWorld() instanceof ServerWorld world
                && world.getLightLevel(attacker.getBlockPos().up()) <= DARK_LIGHT_LEVEL) {
            // Сбрасываем неуязвимость после обычного удара, иначе бонус не пройдёт
            target.timeUntilRegen = 0;
            target.damage(target.getDamageSources().magic(), DARK_BONUS_DAMAGE);
            world.spawnParticles(ParticleTypes.SCULK_SOUL,
                    target.getX(), target.getBodyY(0.5), target.getZ(), 6, 0.3, 0.3, 0.3, 0.02);

            // Клинок кормит Пустоту внутри владельца
            if (attacker instanceof ServerPlayerEntity player) {
                // У Полого клинок крадёт часть Пустоты и лечит владельца
                boolean stolen = target instanceof HollowEntity;
                if (stolen) player.heal(1.0F);
                HollownessState.get(player.getServer()).add(player.getUuid(), stolen ? 5 : 3);
            }
        }
        return super.postHit(stack, target, attacker);
    }
}
