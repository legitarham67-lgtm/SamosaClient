package dev.samosa.client.init;

import dev.samosa.client.modules.ModuleCategory;
import dev.samosa.client.modules.Module;
import java.util.function.Consumer;
import java.util.function.Supplier;

public record FeatureDefinition(String name, ModuleCategory moduleCategory, Supplier<? extends Module> constructor, Consumer<Module> initializeSettings) {
}
