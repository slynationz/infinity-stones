package com.prospira.infinitystones;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.EntityLeaveLevelEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = InfinityStones.MODID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class StoneDrops {

    private static void tryDrop(ServerLevel level, Vec3 pos, String key, Item stone) {
        StoneWorldData data = StoneWorldData.get(level.getServer());
        if (data.isClaimed(key)) return;
        if (level.random.nextFloat() >= StoneConfig.chance(key)) return;
        if (!data.tryClaim(key)) return;
        ItemEntity drop = new ItemEntity(level, pos.x, pos.y, pos.z, new ItemStack(stone));
        drop.setDeltaMovement(0, 0.2, 0);
        drop.setUnlimitedLifetime();
        drop.setInvulnerable(true);
        level.addFreshEntity(drop);
        InfinityStones.LOGGER.info("Stone '{}' dropped at {}", key, BlockPos.containing(pos));
    }

    @SubscribeEvent
    public static void onDeath(LivingDeathEvent event) {
        LivingEntity entity = event.getEntity();
        if (!(entity.level() instanceof ServerLevel level)) return;
        EntityType<?> type = entity.getType();
        Vec3 pos = entity.position().add(0, 0.5, 0);
        if (type == EntityType.WITHER) {
            tryDrop(level, pos, "reality_stone", ModItems.REALITY_STONE.get());
        } else if (type == EntityType.EVOKER) {
            tryDrop(level, pos, "time_stone", ModItems.TIME_STONE.get());
        }
    }

    // Warden: hook the drop event, because its death path differs from other mobs.
    @SubscribeEvent
    public static void onWardenDrops(LivingDropsEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity.getType() != EntityType.WARDEN) return;
        if (!(entity.level() instanceof ServerLevel level)) return;
        String key = "soul_stone";
        StoneWorldData data = StoneWorldData.get(level.getServer());
        if (data.isClaimed(key)) return;
        if (level.random.nextFloat() >= StoneConfig.chance(key)) return;
        if (!data.tryClaim(key)) return;
        ItemEntity drop = new ItemEntity(level, entity.getX(), entity.getY() + 0.5, entity.getZ(),
                new ItemStack(ModItems.SOUL_STONE.get()));
        drop.setUnlimitedLifetime();
        drop.setInvulnerable(true);
        event.getDrops().add(drop);
        InfinityStones.LOGGER.info("Stone '{}' dropped at {}", key, entity.blockPosition());
    }

    // The Ender Dragon dies over several seconds, so we hook its final removal instead.
    // The stone drops on the exit portal so it can never fall into the void.
    @SubscribeEvent
    public static void onLeave(EntityLeaveLevelEvent event) {
        Entity entity = event.getEntity();
        if (entity.getType() != EntityType.ENDER_DRAGON) return;
        if (entity.getRemovalReason() != Entity.RemovalReason.KILLED) return;
        if (!(event.getLevel() instanceof ServerLevel level)) return;
        BlockPos portal = level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING, new BlockPos(0, 0, 0));
        tryDrop(level, Vec3.atCenterOf(portal.above(2)), "power_stone", ModItems.POWER_STONE.get());
    }
}