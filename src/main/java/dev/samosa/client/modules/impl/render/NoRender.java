package dev.samosa.client.modules.impl.render;

import dev.samosa.client.event.Subscribe;
import dev.samosa.client.event.render.FireOverlayEvent;
import dev.samosa.client.event.render.FloatingItemOverlayEvent;
import dev.samosa.client.event.render.NauseaOverlayEvent;
import dev.samosa.client.event.render.PortalOverlayEvent;
import dev.samosa.client.event.render.SpyglassOverlayEvent;
import dev.samosa.client.event.render.VignetteOverlayEvent;
import dev.samosa.client.modules.ModuleCategory;
import dev.samosa.client.modules.Module;
import dev.samosa.client.modules.ModuleInfo;
import dev.samosa.client.settings.BooleanSetting;
import static dev.samosa.client.modules.ModuleLiterals.literal;

public class NoRender extends Module {
    public static BooleanSetting noFireOverlay;
    public static BooleanSetting noNausea;
    public static BooleanSetting noVignette;
    public static BooleanSetting noFloatingItem;
    public static BooleanSetting noSpyglassOverlay;
    public static BooleanSetting noPortalOverlay;
    public static BooleanSetting noCrystalBounce;
    private boolean renderSuppressionActive;

    public NoRender() {
        super(new ModuleInfo(dev.samosa.client.init.CatalogText.literal("No  Rndr"), dev.samosa.client.init.CatalogText.literal("Disables certain rendering"), dev.samosa.client.modules.ModuleCategory.RENDER, false));
    }

    @Override
    public void postInitialize() {
        renderSuppressionActive = false;
        super.postInitialize();
    }

    @Override
    public void onEnable() {
        super.onEnable();
        renderSuppressionActive = true;
    }

    @Override
    public void onDisable() {
        super.onDisable();
        renderSuppressionActive = false;
    }

    @Subscribe
    public final void onFireOverlay(FireOverlayEvent event) {
        if (isOutsideWorld() || !renderSuppressionActive) return;
        if (noFireOverlay.getValue()) event.cancel();
    }

    @Subscribe
    public final void onNauseaOverlay(NauseaOverlayEvent event) {
        if (isOutsideWorld() || !renderSuppressionActive) return;
        if (noNausea.getValue()) event.cancel();
    }

    @Subscribe
    public final void onVignetteOverlay(VignetteOverlayEvent event) {
        if (isOutsideWorld() || !renderSuppressionActive) return;
        if (noVignette.getValue()) event.cancel();
    }

    @Subscribe
    public final void onFloatingItemOverlay(FloatingItemOverlayEvent event) {
        if (isOutsideWorld() || !renderSuppressionActive) return;
        if (noFloatingItem.getValue()) event.cancel();
    }

    @Subscribe
    public final void onSpyglassOverlay(SpyglassOverlayEvent event) {
        if (isOutsideWorld() || !renderSuppressionActive) return;
        if (noSpyglassOverlay.getValue()) event.cancel();
    }

    @Subscribe
    public final void onPortalOverlay(PortalOverlayEvent event) {
        if (isOutsideWorld() || !renderSuppressionActive) return;
        if (noPortalOverlay.getValue()) event.cancel();
    }

}
