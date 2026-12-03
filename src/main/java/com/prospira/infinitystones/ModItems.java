package com.prospira.infinitystones;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.SwordItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, InfinityStones.MODID);

    private static Item.Properties props() {
        return new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC);
    }

    private static RegistryObject<Item> basic(String name) {
        return ITEMS.register(name, () -> new StoneItem(props()));
    }

    public static final RegistryObject<Item> REALITY_STONE = ITEMS.register("reality_stone", () -> new RealityStoneItem(props()));
    public static final RegistryObject<Item> TIME_STONE = ITEMS.register("time_stone", () -> new TimeStoneItem(props()));
    public static final RegistryObject<Item> SPACE_STONE = ITEMS.register("space_stone", () -> new SpaceStoneItem(props()));
    public static final RegistryObject<Item> POWER_STONE = basic("power_stone");
    public static final RegistryObject<Item> MIND_STONE = basic("mind_stone");
    public static final RegistryObject<Item> SOUL_STONE = basic("soul_stone");
    public static final RegistryObject<Item> INFINITY_GAUNTLET = ITEMS.register("infinity_gauntlet", () -> new GauntletItem(props()));
    public static final RegistryObject<Item> REALITY_SWORD = ITEMS.register("reality_sword",
            () -> new SwordItem(RealityTier.INSTANCE, 3, -2.4F, new Item.Properties().rarity(Rarity.EPIC)));
}
