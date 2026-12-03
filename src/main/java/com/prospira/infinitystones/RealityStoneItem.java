package com.prospira.infinitystones;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;

public class RealityStoneItem extends StoneItem {
    public RealityStoneItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (player.getCooldowns().isOnCooldown(this)) {
            return InteractionResultHolder.fail(stack);
        }
        if (!level.isClientSide) {
            player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, StoneConfig.REALITY_EFFECT_TICKS, 4));
            ItemStack sword = new ItemStack(ModItems.REALITY_SWORD.get());
            sword.enchant(Enchantments.SHARPNESS, 5);
            if (!player.getInventory().add(sword)) {
                player.drop(sword, false);
            }
            player.getCooldowns().addCooldown(this, StoneConfig.REALITY_COOLDOWN_TICKS);
            level.playSound(null, player.blockPosition(), SoundEvents.BEACON_POWER_SELECT, SoundSource.PLAYERS, 1.0F, 0.8F);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
