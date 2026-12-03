package com.prospira.infinitystones;

public class StoneConfig {
    // Time Stone
    public static final int TIME_SLOW_TICKS = 400;        // 20 seconds
    public static final int TIME_COOLDOWN_TICKS = 1200;   // 60 seconds
    public static final boolean TIME_AFFECTS_USER = false;
    // Soul Stone
    public static final int SOUL_COOLDOWN_TICKS = 6000;   // 5 minutes
    // Reality Stone
    public static final int REALITY_EFFECT_TICKS = 600;   // 30 seconds of Strength V
    public static final int REALITY_COOLDOWN_TICKS = 1200; // 60 seconds
    // Gauntlet
    public static final int SNAP_COOLDOWN_TICKS = 12000;  // 10 minutes
    public static final boolean SNAP_SPARES_OWN_PETS = true;
    // Drops: set DEBUG_ALWAYS_DROP = true ONLY for testing, must be false for delivery
    public static final boolean DEBUG_ALWAYS_DROP = false;

    public static float chance(String key) {
        if (DEBUG_ALWAYS_DROP) return 1.0F;
        return switch (key) {
            case "time_stone" -> 0.10F;
            case "soul_stone" -> 0.05F;
            case "space_stone" -> 0.20F;
            case "mind_stone" -> 0.30F;
            default -> 1.0F;
        };
    }
}