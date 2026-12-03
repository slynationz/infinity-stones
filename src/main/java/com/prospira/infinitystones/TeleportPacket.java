package com.prospira.infinitystones;

import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class TeleportPacket {
    private final int x;
    private final int y;
    private final int z;

    public TeleportPacket(int x, int y, int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public static void encode(TeleportPacket m, FriendlyByteBuf buf) {
        buf.writeInt(m.x);
        buf.writeInt(m.y);
        buf.writeInt(m.z);
    }

    public static TeleportPacket decode(FriendlyByteBuf buf) {
        return new TeleportPacket(buf.readInt(), buf.readInt(), buf.readInt());
    }

    public static void handle(TeleportPacket m, Supplier<NetworkEvent.Context> ctx) {
        NetworkEvent.Context c = ctx.get();
        c.enqueueWork(() -> {
            ServerPlayer player = c.getSender();
            if (player == null) return;
            // Only works while the player actually holds the Space Stone
            if (!player.getMainHandItem().is(ModItems.SPACE_STONE.get())
                    && !player.getOffhandItem().is(ModItems.SPACE_STONE.get())) return;
            ServerLevel level = player.serverLevel();
            int ty = Mth.clamp(m.y, level.getMinBuildHeight(), level.getMaxBuildHeight() - 2);
            BlockPos target = new BlockPos(m.x, ty, m.z);
            if (!level.getWorldBorder().isWithinBounds(target)) return;
            player.teleportTo(m.x + 0.5, ty, m.z + 0.5);
            player.fallDistance = 0;
            level.playSound(null, player.blockPosition(), SoundEvents.ENDERMAN_TELEPORT,
                    SoundSource.PLAYERS, 1.0F, 1.0F);
        });
        c.setPacketHandled(true);
    }
}