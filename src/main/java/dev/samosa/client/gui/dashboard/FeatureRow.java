package dev.samosa.client.gui.dashboard;

import dev.samosa.client.modules.ModuleCategory;
import dev.samosa.client.modules.Module;

public record FeatureRow(ModuleCategory moduleCategory, Module Module, float y, float height, float visibility) {
}