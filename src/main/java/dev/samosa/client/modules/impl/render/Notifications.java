package dev.samosa.client.modules.impl.render;

import dev.samosa.client.modules.ModuleCategory;
import dev.samosa.client.modules.ModuleInfo;
import dev.samosa.client.modules.hud.HudElement;
import dev.samosa.client.init.CatalogText;
import dev.samosa.client.hud.HudElementLayout;
import dev.samosa.client.hud.HudElementType;
import dev.samosa.client.hud.HudRenderer;
import dev.samosa.client.settings.FloatSetting;
import dev.samosa.client.ui.UiSize;

public class Notifications extends HudElement {
    private FloatSetting duration;

    public Notifications() {
        super(new ModuleInfo(CatalogText.literal("Ntfcations"), CatalogText.literal("Timed client event messages"), ModuleCategory.RENDER), HudElementType.NOTIFICATIONS);
    }

    @Override
    public UiSize measure(HudElementLayout layout) {
        return HudRenderer.INSTANCE.measureElement(layout, HudElementType.NOTIFICATIONS);
    }

    @Override
    protected void renderContents(HudElementLayout layout) {
        HudRenderer.INSTANCE.drawNotifications(layout);
    }

    @Override
    public void postInitialize() {
        super.postInitialize();
        duration.onChange(this::onDurationChanged);
        HudRenderer.INSTANCE.setNotificationDuration(duration.getValue());
        duration.tooltip("Timing");
    }

    private void onDurationChanged() {
        HudRenderer.INSTANCE.setNotificationDuration(duration.getValue());
    }

    
    public static void appendBootstrapSettings(Notifications Module) {
        dev.samosa.client.init.CatalogSettings.append(Module, Module.duration);
    }

    
    public static void assignBootstrapSettings(Notifications Module, dev.samosa.client.settings.FloatSetting preparedDuration) {
        Module.duration = preparedDuration;
    }
}
