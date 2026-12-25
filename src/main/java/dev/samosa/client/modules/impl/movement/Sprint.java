package dev.samosa.client.modules.impl.movement;

import dev.samosa.client.event.Subscribe;
import dev.samosa.client.event.input.KeyPressedQueryEvent;
import dev.samosa.client.modules.Module;
import dev.samosa.client.modules.ModuleInfo;
import dev.samosa.client.handlers.SprintOverrideHandler;
import dev.samosa.client.settings.BooleanSetting;
import dev.samosa.client.utils.interaction.EntityInteractions;
import dev.samosa.client.utils.strings.Concat;
import net.minecraft.client.MinecraftClient;

public class Sprint extends Module {
    private static final CharSequence EMPTY_SUFFIX = Concat.strings();
    private static final CharSequence OMNI_SUFFIX = Concat.strings("Omni");
    private static BooleanSetting omni;

    public Sprint() {
        super(new ModuleInfo(dev.samosa.client.init.CatalogText.literal("Spnt"), dev.samosa.client.init.CatalogText.literal("Auto sprint"), dev.samosa.client.modules.ModuleCategory.MOVEMENT));
    }

    public boolean isOmniEnabled() {
        return isEnabled() && omni.getValue();
    }

    @Override
    public CharSequence getSuffix() {
        return isOmniEnabled() ? OMNI_SUFFIX : EMPTY_SUFFIX;
    }

    @Override
    public void onDisable() {
        int controlState = DiveBomb.readSharedControlState();
        try {
            Class.forName(MinecraftClient.class.getName(), true, MinecraftClient.class.getClassLoader());
        } catch (ClassNotFoundException failure) {
            throw new IllegalStateException("Resolved class initialization failed", failure);
        }
        MinecraftClient observedClient = client;
        if (controlState == 0 && observedClient.player != null) {
            SprintOverrideHandler.resetOverrides();
            observedClient.player.setSprinting(false);
        } else if (controlState != 0) {
            observedClient.player.setSprinting(false);
        }
        super.onDisable();
    }

    @Subscribe
    public void onSprintKeyQuery(KeyPressedQueryEvent event) {
        if (!isEnabled()) {
            return;
        }
        if (SprintOverrideHandler.isSuppressSprint()) {
            event.setPressed(false);
            return;
        }
        if (EntityInteractions.hasMovementInput()) {
            event.setPressed(true);
        }
    }

    
    public static void appendBootstrapSettings(Sprint Module) {
        dev.samosa.client.init.CatalogSettings.append(Module, Sprint.omni);
    }

    
    public static void assignBootstrapSettings(Sprint Module, dev.samosa.client.settings.BooleanSetting preparedOmni) {
        Sprint.omni = preparedOmni;
    }
}
