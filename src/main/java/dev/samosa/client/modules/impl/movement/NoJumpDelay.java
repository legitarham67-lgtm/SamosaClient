package dev.samosa.client.modules.impl.movement;

import dev.samosa.client.event.Subscribe;
import dev.samosa.client.event.input.HandleInputEvent;
import dev.samosa.client.modules.ModuleCategory;
import dev.samosa.client.modules.Module;
import dev.samosa.client.modules.ModuleInfo;
import dev.samosa.client.mixin.accessor.LivingEntityAccessor;
import static dev.samosa.client.modules.ModuleLiterals.literal;

public class NoJumpDelay extends Module {
    public NoJumpDelay() {
        super(new ModuleInfo(dev.samosa.client.init.CatalogText.literal("No  Jmp  Dlay"), dev.samosa.client.init.CatalogText.literal("Removes jump cooldown"), dev.samosa.client.modules.ModuleCategory.MOVEMENT));
    }

    @Subscribe
    public void onHandleInput(HandleInputEvent.Pre event) {
        if (client.player == null || client.world == null) return;
        ((LivingEntityAccessor) client.player).setJumpingCooldown(0);
    }

}
