package com.prospira.infinitystones;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, InfinityStones.MODID);

    public static final RegistryObject<CreativeModeTab> MAIN = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.infinitystones.main"))
                    .icon(() -> new ItemStack(ModItems.INFINITY_GAUNTLET.get()))
                    .displayItems((params, output) -> {
                        output.accept(ModItems.REALITY_STONE.get());
                        output.accept(ModItems.TIME_STONE.get());
                        output.accept(ModItems.SPACE_STONE.get());
                        output.accept(ModItems.POWER_STONE.get());
                        output.accept(ModItems.MIND_STONE.get());
                        output.accept(ModItems.SOUL_STONE.get());
                        output.accept(ModItems.INFINITY_GAUNTLET.get());
                    })
                    .build());
}