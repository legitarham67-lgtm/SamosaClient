package dev.samosa.client.modules.impl.movement;

import dev.samosa.client.MinecraftAccess;
import dev.samosa.client.init.CatalogSettings;
import dev.samosa.client.init.CatalogText;
import dev.samosa.client.event.Subscribe;
import dev.samosa.client.event.input.HandleInputEvent;
import dev.samosa.client.modules.ModuleCategory;
import dev.samosa.client.modules.Module;
import dev.samosa.client.modules.ModuleInfo;
import dev.samosa.client.settings.FloatSetting;
import dev.samosa.client.utils.strings.Concat;

public class Timer extends Module {
    public static FloatSetting timer;

    public Timer() {
        super(new ModuleInfo(CatalogText.literal("Tmer"), CatalogText.literal("Modifies game tick speed"), ModuleCategory.MOVEMENT, false));
    }

    @Override
    public void postInitialize() {
        timer.setAllowOutOfRange(true);
    }

    @Override
    public CharSequence getSuffix() {
        return Concat.formattedFloat(timer.getValue(), 2);
    }

    @Subscribe
    public void onHandleInput(HandleInputEvent.Pre event) {
        if (isOutsideWorld() || !isEnabled()) {
            return;
        }
        MinecraftAccess.setTickSpeed(timer.getValue());
    }

    
    @Override
    public void onDisable() {
        MinecraftAccess.setTickSpeed(1.0f);
    }

    public static void appendBootstrapSettings(Timer Module) {
        CatalogSettings.append(Module, timer);
    }

    public static void assignBootstrapSettings(Timer Module, FloatSetting preparedTimer) {
        timer = preparedTimer;
    }
}
