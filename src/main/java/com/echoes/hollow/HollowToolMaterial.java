package com.echoes.hollow;

import net.minecraft.item.ToolMaterial;
import net.minecraft.recipe.Ingredient;

public class HollowToolMaterial implements ToolMaterial {
    @Override public int getDurability() { return 750; }
    @Override public float getMiningSpeedMultiplier() { return 6.0F; }
    @Override public float getAttackDamage() { return 2.0F; }
    @Override public int getMiningLevel() { return 2; }
    @Override public int getEnchantability() { return 18; }
    @Override public Ingredient getRepairIngredient() { return Ingredient.ofItems(EchoesMod.HOLLOW_SHARD); }
}
