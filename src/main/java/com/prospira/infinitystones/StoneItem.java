package com.prospira.infinitystones;

import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/** Base item: dropped copies never despawn and can only be destroyed by the void. */
public class StoneItem extends Item {
    public StoneItem(Properties properties) {
        super(properties);
    }

    @Override
    public boolean onEntityItemUpdate(ItemStack stack, ItemEntity entity) {
        entity.setUnlimitedLifetime();
        entity.setInvulnerable(true);
        return false;
    }
}