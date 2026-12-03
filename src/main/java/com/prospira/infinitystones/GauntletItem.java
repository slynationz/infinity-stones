package com.prospira.infinitystones;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import net.minecraft.advancements.Advancement;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class GauntletItem extends StoneItem {
    private static final UUID HEALTH_UUID = UUID.fromString("7d1c2a3e-5b4f-4a6d-9c8e-1f2a3b4c5d6e");

    public GauntletItem(Properties properties) {
        super(properties);
    }

    @Override
    public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot slot) {
        if (slot != EquipmentSlot.MAINHAND) {
            return super.getDefaultAttributeModifiers(slot);
        }
        ImmutableMultimap.Builder<Attribute, AttributeModifier> builder = ImmutableMultimap.builder();
        builder.put(Attributes.ATTACK_DAMAGE,
                new AttributeModifier(BASE_ATTACK_DAMAGE_UUID, "Gauntlet damage", 9.0, AttributeModifier.Operation.ADDITION));
        builder.put(Attributes.ATTACK_SPEED,
                new AttributeModifier(BASE_ATTACK_SPEED_UUID, "Gauntlet speed", -2.4, AttributeModifier.Operation.ADDITION));
        builder.put(Attributes.MAX_HEALTH,
                new AttributeModifier(HEALTH_UUID, "Gauntlet health", 20.0, AttributeModifier.Operation.ADDITION));
        return builder.build();
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (hand != InteractionHand.MAIN_HAND || player.getCooldowns().isOnCooldown(this)) {
            return InteractionResultHolder.fail(stack);
        }
        if (level instanceof ServerLevel serverLevel && player instanceof ServerPlayer sp) {
            MinecraftServer server = serverLevel.getServer();
            List<LivingEntity> targets = new ArrayList<>();
            for (ServerLevel l : server.getAllLevels()) {
                for (Entity e : l.getAllEntities()) {
                    if (!(e instanceof LivingEntity le)) continue;
                    if (e == player || e instanceof ArmorStand || !le.isAlive()) continue;
                    if (StoneConfig.SNAP_SPARES_OWN_PETS && e instanceof TamableAnimal t
                            && player.getUUID().equals(t.getOwnerUUID())) continue;
                    targets.add(le);
                }
            }
            Collections.shuffle(targets);
            int kills = targets.size() / 2;
            for (int i = 0; i < kills; i++) {
                targets.get(i).kill();
            }
            player.getCooldowns().addCooldown(this, StoneConfig.SNAP_COOLDOWN_TICKS);
            level.playSound(null, player.blockPosition(), SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.PLAYERS, 1.0F, 0.6F);
            Advancement adv = server.getAdvancements().getAdvancement(new ResourceLocation(InfinityStones.MODID, "i_am_ironman"));
            if (adv != null) {
                sp.getAdvancements().award(adv, "snap");
            }
            InfinityStones.LOGGER.info("Snap: {} of {} entities killed", kills, targets.size());
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }
}
