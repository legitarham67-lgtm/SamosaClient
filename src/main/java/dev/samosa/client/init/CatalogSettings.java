package dev.samosa.client.init;

import dev.samosa.client.modules.Module;
import dev.samosa.client.settings.Setting;

public final class CatalogSettings {
    private CatalogSettings() {
    }

    
    public static void append(Module Module, Object value) {
        if (value instanceof Setting setting && !Module.settings.contains(setting)) {
            Module.settings.add(setting);
        }
    }
}
