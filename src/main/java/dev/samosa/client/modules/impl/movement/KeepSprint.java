package dev.samosa.client.modules.impl.movement;

import dev.samosa.client.modules.ModuleCategory;
import dev.samosa.client.modules.Module;
import dev.samosa.client.modules.ModuleInfo;
import dev.samosa.client.settings.BooleanSetting;
import dev.samosa.client.settings.FloatSetting;
import dev.samosa.client.settings.MultiChoiceSetting;
import dev.samosa.client.init.CatalogText;

public class KeepSprint extends Module {
    private static final CharSequence GROUND = CatalogText.literal("Ground");
    private static final CharSequence AIR = CatalogText.literal("Air");
    public static FloatSetting speedKeptVelocity;
    private static BooleanSetting shouldSprint;
    private static MultiChoiceSetting sprintCondition;

    public KeepSprint() {
        super(new ModuleInfo(dev.samosa.client.init.CatalogText.literal("Kep  Spnt"), dev.samosa.client.init.CatalogText.literal("Keeps you sprinting"), dev.samosa.client.modules.ModuleCategory.MOVEMENT));
    }

    @Override
    public void postInitialize() {
        speedKeptVelocity.tooltip("Timing");
        sprintCondition.setSelected(CatalogText.literal("Air"), true);
        sprintCondition.setSelected(CatalogText.literal("Ground"), true);
    }

    public boolean shouldKeepSprinting() {
        if (!shouldSprint.getValue()) {
            return false;
        }
        return sprintCondition.isSelected(client.player.isOnGround() ? GROUND : AIR);
    }

    
    public static void appendBootstrapSettings(KeepSprint Module) {
        dev.samosa.client.init.CatalogSettings.append(Module, KeepSprint.speedKeptVelocity);
        dev.samosa.client.init.CatalogSettings.append(Module, KeepSprint.shouldSprint);
        dev.samosa.client.init.CatalogSettings.append(Module, KeepSprint.sprintCondition);
    }

    
    public static void assignBootstrapSettings(KeepSprint Module, dev.samosa.client.settings.MultiChoiceSetting preparedSprintCondition, dev.samosa.client.settings.FloatSetting preparedSpeedKeptVelocity, dev.samosa.client.settings.BooleanSetting preparedShouldSprint) {
        KeepSprint.sprintCondition = preparedSprintCondition;
        KeepSprint.speedKeptVelocity = preparedSpeedKeptVelocity;
        KeepSprint.shouldSprint = preparedShouldSprint;
    }
}
