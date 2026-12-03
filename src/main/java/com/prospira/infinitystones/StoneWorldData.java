package com.prospira.infinitystones;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.HashSet;
import java.util.Set;

public class StoneWorldData extends SavedData {
    private static final String NAME = "infinitystones_drops";
    private final Set<String> claimed = new HashSet<>();

    public static StoneWorldData get(MinecraftServer server) {
        return server.overworld().getDataStorage().computeIfAbsent(StoneWorldData::load, StoneWorldData::new, NAME);
    }

    public boolean isClaimed(String key) {
        return claimed.contains(key);
    }

    public boolean tryClaim(String key) {
        if (claimed.add(key)) {
            setDirty();
            return true;
        }
        return false;
    }

    public void clear() {
        claimed.clear();
        setDirty();
    }

    public Set<String> getClaimed() {
        return new HashSet<>(claimed);
    }

    public static StoneWorldData load(CompoundTag tag) {
        StoneWorldData data = new StoneWorldData();
        ListTag list = tag.getList("claimed", Tag.TAG_STRING);
        for (int i = 0; i < list.size(); i++) {
            data.claimed.add(list.getString(i));
        }
        return data;
    }

    @Override
    public CompoundTag save(CompoundTag tag) {
        ListTag list = new ListTag();
        for (String s : claimed) {
            list.add(StringTag.valueOf(s));
        }
        tag.put("claimed", list);
        return tag;
    }
}