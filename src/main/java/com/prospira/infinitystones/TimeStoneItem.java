package com.prospira.infinitystones;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;

public class TimeStoneItem extends StoneItem {
    public TimeStoneItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player.getCooldowns().isOnCooldown(this)) {
            return InteractionResultHolder.fail(stack);
        }
        if (!level.isClientSide && player.getServer() != null) {
            for (ServerPlayer p : player.getServer().getPlayerList().getPlayers()) {
                if (p == player && !StoneConfig.TIME_AFFECTS_USER) continue;
                p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, StoneConfig.TIME_SLOW_TICKS, 7));
            }
            player.getCooldowns().addCooldown(this, StoneConfig.TIME_COOLDOWN_TICKS);
            level.playSound(null, player.blockPosition(), SoundEvents.BEACON_ACTIVATE, SoundSource.PLAYERS, 1.0F, 0.5F);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}