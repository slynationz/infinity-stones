package com.prospira.infinitystones;

import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = InfinityStones.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class StoneCommands {
    @SubscribeEvent
    public static void onRegister(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("infinitystones")
                .requires(src -> src.hasPermission(2))
                .then(Commands.literal("reset").executes(ctx -> {
                    StoneWorldData.get(ctx.getSource().getServer()).clear();
                    ctx.getSource().sendSuccess(() -> Component.literal("Stone drop record reset."), true);
                    return 1;
                }))
                .then(Commands.literal("status").executes(ctx -> {
                    String s = String.join(", ", StoneWorldData.get(ctx.getSource().getServer()).getClaimed());
                    ctx.getSource().sendSuccess(() -> Component.literal("Already dropped: " + (s.isEmpty() ? "none" : s)), false);
                    return 1;
                })));
    }
}