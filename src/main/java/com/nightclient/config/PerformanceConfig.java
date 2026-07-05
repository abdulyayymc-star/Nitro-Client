package com.nightclient.config;

import com.nightclient.util.ConfigManager;
import java.util.HashMap;
import java.util.Map;

public class PerformanceConfig {
    private static final String CONFIG_KEY = "performance";
    private static Map<String, Object> config = new HashMap<>();

    public static void init() {
        config = ConfigManager.loadSection(CONFIG_KEY);
        if (config == null) {
            config = new HashMap<>();
            resetToDefaults();
        }
    }

    public static boolean isSmoothLightingEnabled() {
        return (boolean) config.getOrDefault("smoothLighting", true);
    }

    public static void setSmoothLighting(boolean enabled) {
        config.put("smoothLighting", enabled);
        save();
    }

    public static boolean isParticlesEnabled() {
        return (boolean) config.getOrDefault("particles", true);
    }

    public static void setParticles(boolean enabled) {
        config.put("particles", enabled);
        save();
    }

    public static boolean areCloudsEnabled() {
        return (boolean) config.getOrDefault("clouds", true);
    }

    public static void setClouds(boolean enabled) {
        config.put("clouds", enabled);
        save();
    }

    public static boolean isWeatherEnabled() {
        return (boolean) config.getOrDefault("weather", true);
    }

    public static void setWeather(boolean enabled) {
        config.put("weather", enabled);
        save();
    }

    public static boolean isVignetteEnabled() {
        return (boolean) config.getOrDefault("vignette", true);
    }

    public static void setVignette(boolean enabled) {
        config.put("vignette", enabled);
        save();
    }

    public static boolean isVSyncEnabled() {
        return (boolean) config.getOrDefault("vsync", true);
    }

    public static void setVSync(boolean enabled) {
        config.put("vsync", enabled);
        save();
    }

    public static boolean areAnimatedTexturesEnabled() {
        return (boolean) config.getOrDefault("animatedTextures", true);
    }

    public static void setAnimatedTextures(boolean enabled) {
        config.put("animatedTextures", enabled);
        save();
    }

    public static boolean isFogEnabled() {
        return (boolean) config.getOrDefault("fog", true);
    }

    public static void setFog(boolean enabled) {
        config.put("fog", enabled);
        save();
    }

    public static int getRenderDistance() {
        return (int) config.getOrDefault("renderDistance", 16);
    }

    public static void setRenderDistance(int distance) {
        config.put("renderDistance", Math.max(2, Math.min(32, distance)));
        save();
    }

    public static void applyFastPreset() {
        setSmoothLighting(false);
        setParticles(false);
        setClouds(false);
        setWeather(false);
        setVignette(false);
        setVSync(false);
        setAnimatedTextures(false);
        setFog(false);
        setRenderDistance(4);
    }

    public static void resetToDefaults() {
        config.clear();
        setSmoothLighting(true);
        setParticles(true);
        setClouds(true);
        setWeather(true);
        setVignette(true);
        setVSync(true);
        setAnimatedTextures(true);
        setFog(true);
        setRenderDistance(16);
    }

    private static void save() {
        ConfigManager.saveSection(CONFIG_KEY, config);
    }
}
