package com.prospira.infinitystones;

import com.mojang.serialization.Codec;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModLootModifiers {
    public static final DeferredRegister<Codec<? extends IGlobalLootModifier>> LOOT_MODIFIERS =
            DeferredRegister.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, InfinityStones.MODID);

    public static final RegistryObject<Codec<? extends IGlobalLootModifier>> CHEST_STONE =
            LOOT_MODIFIERS.register("chest_stone", ChestStoneModifier.CODEC);
}