package dev.samosa.client.modules.impl.render;

import dev.samosa.client.modules.Module;
import dev.samosa.client.render.player.EntityMaterialSettings;
import dev.samosa.client.settings.ColorSetting;
import dev.samosa.client.settings.FloatSetting;
import dev.samosa.client.gfx.HandChamsRenderer;

public class HandChams extends Module implements EntityMaterialSettings {
    private static ColorSetting color1;
    private static ColorSetting color2;
    private static FloatSetting lineWidth;
    private static FloatSetting outlineOpacity;
    private static FloatSetting fillOpacity;
    private static FloatSetting glowRadius;
    private static FloatSetting glowIntensity;
    private static FloatSetting speed;
    private static FloatSetting gradientScale;
    private float animationPhase;
    private long previousAnimationNanos;

    public HandChams() {
        super(new dev.samosa.client.modules.ModuleInfo(dev.samosa.client.init.CatalogText.literal("Hnd  Chms"), dev.samosa.client.init.CatalogText.literal("Gradient outline shader on your hand"), dev.samosa.client.modules.ModuleCategory.RENDER));
    }

    @Override
    public void postInitialize() {
        color1.tooltip("Appearance");
        color2.tooltip("Appearance");
        lineWidth.tooltip("Appearance");
        outlineOpacity.tooltip("Appearance");
        fillOpacity.tooltip("Appearance");
        glowRadius.tooltip("Appearance");
        glowIntensity.tooltip("Appearance");
        speed.tooltip("Timing");
        gradientScale.tooltip("Appearance");
    }

    @Override
    public ColorSetting getColor1Setting() {
        return color1;
    }

    @Override
    public ColorSetting getColor2Setting() {
        return color2;
    }

    @Override
    public FloatSetting getLineWidthSetting() {
        return lineWidth;
    }

    @Override
    public FloatSetting getOutlineOpacitySetting() {
        return outlineOpacity;
    }

    @Override
    public FloatSetting getFillOpacitySetting() {
        return fillOpacity;
    }

    @Override
    public FloatSetting getGlowRadiusSetting() {
        return glowRadius;
    }

    @Override
    public FloatSetting getGlowIntensitySetting() {
        return glowIntensity;
    }

    @Override
    public FloatSetting getGradientScaleSetting() {
        return gradientScale;
    }

    @Override
    public float getAnimationPhase() {
        boolean paused = Freecam.isPerspectiveRefreshBypassed();
        long now = System.nanoTime();
        if (paused) {
            return animationPhase;
        }
        if (previousAnimationNanos != 0L) {
            float elapsedSeconds = (float) (now - previousAnimationNanos) / 1.0E9f;
            animationPhase = (animationPhase + elapsedSeconds * speed.getValue()) % 1.0f;
        }
        previousAnimationNanos = now;
        return animationPhase;
    }

    @Override
    public void onDisable() {
        super.onDisable();
        previousAnimationNanos = 0L;
        HandChamsRenderer.reset();
    }

    
    public static void appendBootstrapSettings(HandChams Module) {
        dev.samosa.client.init.CatalogSettings.append(Module, HandChams.color1);
        dev.samosa.client.init.CatalogSettings.append(Module, HandChams.color2);
        dev.samosa.client.init.CatalogSettings.append(Module, HandChams.lineWidth);
        dev.samosa.client.init.CatalogSettings.append(Module, HandChams.outlineOpacity);
        dev.samosa.client.init.CatalogSettings.append(Module, HandChams.fillOpacity);
        dev.samosa.client.init.CatalogSettings.append(Module, HandChams.glowRadius);
        dev.samosa.client.init.CatalogSettings.append(Module, HandChams.glowIntensity);
        dev.samosa.client.init.CatalogSettings.append(Module, HandChams.speed);
        dev.samosa.client.init.CatalogSettings.append(Module, HandChams.gradientScale);
    }

    
    public static void assignBootstrapSettings(HandChams Module, dev.samosa.client.settings.FloatSetting preparedLineWidth, dev.samosa.client.settings.FloatSetting preparedGlowRadius, dev.samosa.client.settings.FloatSetting preparedOutlineOpacity, dev.samosa.client.settings.FloatSetting preparedFillOpacity, dev.samosa.client.settings.ColorSetting preparedColor2, dev.samosa.client.settings.ColorSetting preparedColor1, dev.samosa.client.settings.FloatSetting preparedGradientScale, dev.samosa.client.settings.FloatSetting preparedGlowIntensity, dev.samosa.client.settings.FloatSetting preparedSpeed) {
        HandChams.lineWidth = preparedLineWidth;
        HandChams.glowRadius = preparedGlowRadius;
        HandChams.outlineOpacity = preparedOutlineOpacity;
        HandChams.fillOpacity = preparedFillOpacity;
        HandChams.color2 = preparedColor2;
        HandChams.color1 = preparedColor1;
        HandChams.gradientScale = preparedGradientScale;
        HandChams.glowIntensity = preparedGlowIntensity;
        HandChams.speed = preparedSpeed;
    }
}
