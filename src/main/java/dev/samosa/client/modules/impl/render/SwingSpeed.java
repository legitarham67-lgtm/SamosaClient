package dev.samosa.client.modules.impl.render;

import dev.samosa.client.modules.ModuleCategory;
import dev.samosa.client.modules.Module;
import dev.samosa.client.modules.ModuleInfo;
import dev.samosa.client.settings.IntSetting;

public class SwingSpeed extends Module {
    public static IntSetting swingSpeed;

    public SwingSpeed() {
        super(new ModuleInfo(dev.samosa.client.init.CatalogText.literal("Swng  Sped"), dev.samosa.client.init.CatalogText.literal("Increases the speed of your swing animation"), dev.samosa.client.modules.ModuleCategory.RENDER, false));
    }

    @Override
    public void postInitialize() {
        swingSpeed.tooltip("Timing");
    }

}
