package com.nightclient.cosmetics;

import com.nightclient.config.CosmeticsConfig;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.util.math.MatrixStack;

public class CosmeticsRenderer {
    private static final Tessellator TESSELLATOR = Tessellator.getInstance();

    public static void renderSpaceship(MatrixStack matrices, float partialTicks) {
        if (!CosmeticsConfig.isSpaceshipEnabled()) return;

        matrices.push();
        CosmeticsConfig.ShipColor color = CosmeticsConfig.getSpaceshipColor();
        int size = CosmeticsConfig.getSpaceshipSize();

        // Spaceship rendering logic using Tessellator
        float[] shipColor = getColorRGB(color);
        renderShip(matrices, shipColor, size);

        matrices.pop();
    }

    public static void renderCape(MatrixStack matrices, float partialTicks) {
        if (!CosmeticsConfig.isCapeEnabled()) return;

        matrices.push();
        CosmeticsConfig.CapeColor color = CosmeticsConfig.getCapeColor();
        int waveIntensity = CosmeticsConfig.getCapeWaveIntensity();

        float[] capeColor = getColorRGB(color);
        renderCape(matrices, capeColor, waveIntensity);

        matrices.pop();
    }

    public static void renderWings(MatrixStack matrices, float partialTicks) {
        if (!CosmeticsConfig.areWingsEnabled()) return;

        matrices.push();
        CosmeticsConfig.WingColor color = CosmeticsConfig.getWingColor();
        int flapSpeed = CosmeticsConfig.getWingFlapSpeed();

        float[] wingColor = getColorRGB(color);
        renderWings(matrices, wingColor, flapSpeed);

        matrices.pop();
    }

    public static void renderHalo(MatrixStack matrices, float partialTicks) {
        if (!CosmeticsConfig.isHaloEnabled()) return;

        matrices.push();
        CosmeticsConfig.HaloColor color = CosmeticsConfig.getHaloColor();

        float[] haloColor = getColorRGB(color);
        renderHalo(matrices, haloColor);

        matrices.pop();
    }

    public static void renderAura(MatrixStack matrices, float partialTicks) {
        if (CosmeticsConfig.getAuraType() == CosmeticsConfig.AuraType.NONE) return;

        matrices.push();
        CosmeticsConfig.AuraType type = CosmeticsConfig.getAuraType();

        renderAura(matrices, type);

        matrices.pop();
    }

    private static float[] getColorRGB(Object colorEnum) {
        // Convert color enums to RGB values
        String colorName = colorEnum.toString();
        switch (colorName) {
            case "CYAN": return new float[]{0f, 1f, 1f};
            case "RED": return new float[]{1f, 0f, 0f};
            case "GREEN": return new float[]{0f, 1f, 0f};
            case "BLUE": return new float[]{0f, 0f, 1f};
            case "PURPLE": return new float[]{1f, 0f, 1f};
            case "GOLD": return new float[]{1f, 1f, 0f};
            case "WHITE": return new float[]{1f, 1f, 1f};
            case "PINK": return new float[]{1f, 0.75f, 0.8f};
            default: return new float[]{1f, 1f, 1f};
        }
    }

    private static void renderShip(MatrixStack matrices, float[] color, int size) {
        // Immediate-mode OpenGL rendering for spaceship
    }

    private static void renderCape(MatrixStack matrices, float[] color, int waveIntensity) {
        // Immediate-mode OpenGL rendering for cape with wave animation
    }

    private static void renderWings(MatrixStack matrices, float[] color, int flapSpeed) {
        // Immediate-mode OpenGL rendering for wings with flap animation
    }

    private static void renderHalo(MatrixStack matrices, float[] color) {
        // Immediate-mode OpenGL rendering for glowing halo ring
    }

    private static void renderAura(MatrixStack matrices, CosmeticsConfig.AuraType type) {
        // Immediate-mode OpenGL rendering for particles aura
    }
}
