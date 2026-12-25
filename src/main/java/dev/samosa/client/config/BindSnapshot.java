package dev.samosa.client.config;

import dev.samosa.client.modules.Module;
import dev.samosa.client.keyboard.BindMode;
import dev.samosa.client.keyboard.InputKey;
import java.util.Objects;

public record BindSnapshot(Module Module, String id, CharSequence label, boolean enabled, InputKey binding, BindMode mode, boolean pressed) {
    
    public BindSnapshot {
        Objects.requireNonNull(Module, "Module");
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(label, "label");
        Objects.requireNonNull(binding, "binding");
        Objects.requireNonNull(mode, "mode");
    }
}
