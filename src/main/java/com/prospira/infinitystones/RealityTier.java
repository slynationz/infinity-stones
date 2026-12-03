package com.prospira.infinitystones;

import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;

public class RealityTier implements Tier {
    public static final RealityTier INSTANCE = new RealityTier();

    @Override public int getUses() { return 5; }
    @Override public float getSpeed() { return 8.0F; }
    @Override public float getAttackDamageBonus() { return 4.0F; }
    @Override public int getLevel() { return 4; }
    @Override public int getEnchantmentValue() { return 15; }
    @Override public Ingredient getRepairIngredient() { return Ingredient.EMPTY; }
}
