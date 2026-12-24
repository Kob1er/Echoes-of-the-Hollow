package com.echoes.hollow;

import net.minecraft.item.ToolMaterial;
import net.minecraft.recipe.Ingredient;

public class EchoToolMaterial implements ToolMaterial {
    @Override public int getDurability() { return 1800; }
    @Override public float getMiningSpeedMultiplier() { return 9.0F; }
    @Override public float getAttackDamage() { return 3.0F; }
    @Override public int getMiningLevel() { return 3; }
    @Override public int getEnchantability() { return 18; }
    @Override public Ingredient getRepairIngredient() { return Ingredient.ofItems(EchoesMod.ECHO_RESIDUE); }
}
