package com.prospira.infinitystones;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingChangeTargetEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = InfinityStones.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class StoneEvents {

    /** True if the item is directly in the inventory, armor or offhand. Items inside a bundle do NOT count. */
    public static boolean has(Player player, Item item) {
        int size = player.getInventory().getContainerSize();
        for (int i = 0; i < size; i++) {
            ItemStack s = player.getInventory().getItem(i);
            if (s.is(item)) return true;
        }
        return false;
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Player player = event.player;
        if (player.level().isClientSide) return;
        if (player.tickCount % 20 != 0) return;
        // Power Stone: Wither III while in inventory (not in a bundle)
        if (has(player, ModItems.POWER_STONE.get())) {
            player.addEffect(new MobEffectInstance(MobEffects.WITHER, 60, 2, false, true, true));
        }
        // Gauntlet: Regeneration III while held in the main hand
        if (player.getMainHandItem().is(ModItems.INFINITY_GAUNTLET.get())) {
            player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 60, 2, false, false, true));
        }
    }

    // Mind Stone: mobs cannot target the holder
    @SubscribeEvent
    public static void onChangeTarget(LivingChangeTargetEvent event) {
        if (event.getNewTarget() instanceof Player player && has(player, ModItems.MIND_STONE.get())) {
            event.setCanceled(true);
        }
    }

    // Soul Stone: acts as a totem of undying, with a cooldown
    @SubscribeEvent
    public static void onDeath(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        if (event.getSource().is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return;
        Item soul = ModItems.SOUL_STONE.get();
        if (!has(player, soul)) return;
        if (player.getCooldowns().isOnCooldown(soul)) return;

        event.setCanceled(true);
        player.setHealth(1.0F);
        player.removeAllEffects();
        player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 900, 1));
        player.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 100, 1));
        player.addEffect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, 800, 0));
        player.level().broadcastEntityEvent(player, (byte) 35);
        player.getCooldowns().addCooldown(soul, StoneConfig.SOUL_COOLDOWN_TICKS);
    }
}
