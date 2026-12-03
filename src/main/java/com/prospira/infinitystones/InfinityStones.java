package com.prospira.infinitystones;

import com.mojang.logging.LogUtils;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(InfinityStones.MODID)
public class InfinityStones {
    public static final String MODID = "infinitystones";
    public static final Logger LOGGER = LogUtils.getLogger();

    public InfinityStones() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.ITEMS.register(modBus);
        ModCreativeTabs.TABS.register(modBus);
        ModLootModifiers.LOOT_MODIFIERS.register(modBus);
        ModNetwork.register();
    }
}