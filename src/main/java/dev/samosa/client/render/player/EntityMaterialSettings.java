package dev.samosa.client.render.player;

import dev.samosa.client.settings.ColorSetting;
import dev.samosa.client.settings.FloatSetting;

public interface EntityMaterialSettings {
    ColorSetting getColor1Setting();

    ColorSetting getColor2Setting();

    FloatSetting getLineWidthSetting();

    FloatSetting getOutlineOpacitySetting();

    FloatSetting getFillOpacitySetting();

    FloatSetting getGlowRadiusSetting();

    FloatSetting getGlowIntensitySetting();

    FloatSetting getGradientScaleSetting();

    
    float getAnimationPhase();

    
    default boolean usesTeamColors() {
        return false;
    }
}
