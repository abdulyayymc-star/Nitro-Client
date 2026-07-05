package com.nightclient.config;

import com.nightclient.util.ConfigManager;
import java.util.HashMap;
import java.util.Map;

public class CosmeticsConfig {
    private static final String CONFIG_KEY = "cosmetics";
    private static Map<String, Object> config = new HashMap<>();

    public enum ShipColor { CYAN, RED, GREEN, BLUE, PURPLE, GOLD, WHITE, PINK }
    public enum HaloColor { WHITE, CYAN, GOLD, PURPLE, PINK }
    public enum AuraType { NONE, FLAME, FROST, SHADOW, RAINBOW }
    public enum HatType { NONE, TOP_HAT, CROWN, BEANIE, CAP }
    public enum CapeColor { CYAN, RED, GREEN, BLUE, PURPLE, GOLD, WHITE, PINK, RAINBOW }
    public enum WingColor { CYAN, RED, GREEN, BLUE, PURPLE, GOLD, WHITE, PINK }
    public enum StarColor { CYAN, RED, GREEN, BLUE, GOLD }

    public static void init() {
        config = ConfigManager.loadSection(CONFIG_KEY);
        if (config == null) {
            config = new HashMap<>();
            resetToDefaults();
        }
    }

    // Spaceship
    public static boolean isSpaceshipEnabled() {
        return (boolean) config.getOrDefault("spaceshipEnabled", false);
    }

    public static void setSpaceshipEnabled(boolean enabled) {
        config.put("spaceshipEnabled", enabled);
        save();
    }

    public static ShipColor getSpaceshipColor() {
        return ShipColor.valueOf((String) config.getOrDefault("spaceshipColor", "CYAN"));
    }

    public static void setSpaceshipColor(ShipColor color) {
        config.put("spaceshipColor", color.name());
        save();
    }

    public static int getSpaceshipSize() {
        return (int) config.getOrDefault("spaceshipSize", 1);
    }

    public static void setSpaceshipSize(int size) {
        config.put("spaceshipSize", Math.max(0, Math.min(3, size)));
        save();
    }

    // Orbiting Star
    public static boolean isStarEnabled() {
        return (boolean) config.getOrDefault("starEnabled", false);
    }

    public static void setStarEnabled(boolean enabled) {
        config.put("starEnabled", enabled);
        save();
    }

    public static StarColor getStarColor() {
        return StarColor.valueOf((String) config.getOrDefault("starColor", "CYAN"));
    }

    public static void setStarColor(StarColor color) {
        config.put("starColor", color.name());
        save();
    }

    public static int getStarOrbitSpeed() {
        return (int) config.getOrDefault("starOrbitSpeed", 1);
    }

    public static void setStarOrbitSpeed(int speed) {
        config.put("starOrbitSpeed", Math.max(0, Math.min(3, speed)));
        save();
    }

    public static boolean hasStarTrail() {
        return (boolean) config.getOrDefault("starTrail", false);
    }

    public static void setStarTrail(boolean enabled) {
        config.put("starTrail", enabled);
        save();
    }

    // Cape
    public static boolean isCapeEnabled() {
        return (boolean) config.getOrDefault("capeEnabled", false);
    }

    public static void setCapeEnabled(boolean enabled) {
        config.put("capeEnabled", enabled);
        save();
    }

    public static CapeColor getCapeColor() {
        return CapeColor.valueOf((String) config.getOrDefault("capeColor", "CYAN"));
    }

    public static void setCapeColor(CapeColor color) {
        config.put("capeColor", color.name());
        save();
    }

    public static int getCapeWaveIntensity() {
        return (int) config.getOrDefault("capeWaveIntensity", 1);
    }

    public static void setCapeWaveIntensity(int intensity) {
        config.put("capeWaveIntensity", Math.max(0, Math.min(2, intensity)));
        save();
    }

    // Wings
    public static boolean areWingsEnabled() {
        return (boolean) config.getOrDefault("wingsEnabled", false);
    }

    public static void setWingsEnabled(boolean enabled) {
        config.put("wingsEnabled", enabled);
        save();
    }

    public static WingColor getWingColor() {
        return WingColor.valueOf((String) config.getOrDefault("wingColor", "CYAN"));
    }

    public static void setWingColor(WingColor color) {
        config.put("wingColor", color.name());
        save();
    }

    public static int getWingFlapSpeed() {
        return (int) config.getOrDefault("wingFlapSpeed", 1);
    }

    public static void setWingFlapSpeed(int speed) {
        config.put("wingFlapSpeed", Math.max(0, Math.min(2, speed)));
        save();
    }

    // Hat
    public static HatType getHatType() {
        return HatType.valueOf((String) config.getOrDefault("hatType", "NONE"));
    }

    public static void setHatType(HatType type) {
        config.put("hatType", type.name());
        save();
    }

    public static int getHatColor() {
        return (int) config.getOrDefault("hatColor", 0);
    }

    public static void setHatColor(int colorIndex) {
        config.put("hatColor", Math.max(0, Math.min(7, colorIndex)));
        save();
    }

    // Halo
    public static boolean isHaloEnabled() {
        return (boolean) config.getOrDefault("haloEnabled", false);
    }

    public static void setHaloEnabled(boolean enabled) {
        config.put("haloEnabled", enabled);
        save();
    }

    public static HaloColor getHaloColor() {
        return HaloColor.valueOf((String) config.getOrDefault("haloColor", "CYAN"));
    }

    public static void setHaloColor(HaloColor color) {
        config.put("haloColor", color.name());
        save();
    }

    // Aura
    public static AuraType getAuraType() {
        return AuraType.valueOf((String) config.getOrDefault("auraType", "NONE"));
    }

    public static void setAuraType(AuraType type) {
        config.put("auraType", type.name());
        save();
    }

    public static void resetToDefaults() {
        config.clear();
        setSpaceshipEnabled(false);
        setSpaceshipColor(ShipColor.CYAN);
        setSpaceshipSize(1);
        setStarEnabled(false);
        setStarColor(StarColor.CYAN);
        setStarOrbitSpeed(1);
        setStarTrail(false);
        setCapeEnabled(false);
        setCapeColor(CapeColor.CYAN);
        setCapeWaveIntensity(1);
        setWingsEnabled(false);
        setWingColor(WingColor.CYAN);
        setWingFlapSpeed(1);
        setHatType(HatType.NONE);
        setHatColor(0);
        setHaloEnabled(false);
        setHaloColor(HaloColor.CYAN);
        setAuraType(AuraType.NONE);
    }

    private static void save() {
        ConfigManager.saveSection(CONFIG_KEY, config);
    }
}
