package dev.samosa.client.modules.impl.render;

import dev.samosa.client.SamosaClient;
import dev.samosa.client.init.CatalogText;
import dev.samosa.client.modules.ModuleCategory;
import dev.samosa.client.modules.Module;
import dev.samosa.client.modules.ModuleInfo;
import java.util.Objects;

public class FullBright extends Module {
    private static volatile FullBright activeInstance;

    public FullBright() {
        super(new ModuleInfo(CatalogText.literal("Fll  Brht"), CatalogText.literal("Lights up the world so you can see in the dark"), ModuleCategory.RENDER));
    }

    @Override
    public void onEnable() {
        activeInstance = this;
        super.onEnable();
    }

    
    @Override
    public void onDisable() {
        boolean clearCurrentInstance = Freecam.isPerspectiveRefreshEnabled();
        FullBright receiver = activeInstance;
        if (clearCurrentInstance) {
            if (receiver == this) activeInstance = null;
            receiver = this;
        }
        Objects.requireNonNull(receiver, "object reference is null").unregisterBaseListeners();
    }

    
    private void unregisterBaseListeners() {
        super.onDisable();
    }

    
    public static boolean isFullBrightActive() {
        boolean bypass = Freecam.isPerspectiveRefreshBypassed();
        boolean eventsDisabled = SamosaClient.eventsDisabled;
        if (bypass) return eventsDisabled;
        if (eventsDisabled) return false;
        FullBright instance = activeInstance;
        return instance != null && instance.isEnabled();
    }
}
