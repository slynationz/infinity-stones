package com.prospira.infinitystones;

import net.minecraft.client.Minecraft;

public class ClientHooks {
    public static void openSpaceScreen() {
        Minecraft.getInstance().setScreen(new SpaceScreen());
    }
}