package com.prospira.infinitystones;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;

public class SpaceScreen extends Screen {
    private EditBox xBox;
    private EditBox yBox;
    private EditBox zBox;

    public SpaceScreen() {
        super(Component.literal("Raumstein / Space Stone"));
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int top = this.height / 2 - 30;
        BlockPos p = this.minecraft.player.blockPosition();

        xBox = makeBox(cx - 100, top + 15, "X", p.getX());
        yBox = makeBox(cx - 30, top + 15, "Y", p.getY());
        zBox = makeBox(cx + 40, top + 15, "Z", p.getZ());
        this.addRenderableWidget(xBox);
        this.addRenderableWidget(yBox);
        this.addRenderableWidget(zBox);

        this.addRenderableWidget(Button.builder(Component.literal("Teleport"), b -> onTeleport())
                .bounds(cx - 50, top + 50, 100, 20).build());
    }

    private EditBox makeBox(int x, int y, String label, int value) {
        EditBox box = new EditBox(this.font, x, y, 60, 20, Component.literal(label));
        box.setFilter(s -> s.matches("-?\\d{0,8}"));
        box.setValue(Integer.toString(value));
        return box;
    }

    private void onTeleport() {
        try {
            int x = Integer.parseInt(xBox.getValue());
            int y = Integer.parseInt(yBox.getValue());
            int z = Integer.parseInt(zBox.getValue());
            ModNetwork.CHANNEL.sendToServer(new TeleportPacket(x, y, z));
            this.onClose();
        } catch (NumberFormatException ignored) {
            // empty or "-" only: do nothing
        }
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(g);
        int cx = this.width / 2;
        int top = this.height / 2 - 30;
        g.drawCenteredString(this.font, this.title, cx, top - 12, 0xFFFFFF);
        g.drawString(this.font, "X", cx - 100, top + 4, 0xA0A0A0);
        g.drawString(this.font, "Y", cx - 30, top + 4, 0xA0A0A0);
        g.drawString(this.font, "Z", cx + 40, top + 4, 0xA0A0A0);
        super.render(g, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}