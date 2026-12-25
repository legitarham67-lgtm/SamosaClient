package dev.samosa.client.modules.impl.movement;

import dev.samosa.client.event.Subscribe;
import dev.samosa.client.event.input.PlayerInputEvent;
import dev.samosa.client.modules.ModuleCategory;
import dev.samosa.client.modules.Module;
import dev.samosa.client.modules.ModuleInfo;

public class AutoWalk extends Module {
    public AutoWalk() {
        super(new ModuleInfo(dev.samosa.client.init.CatalogText.literal("Ato  Wlk"), dev.samosa.client.init.CatalogText.literal("Automatically walks forward"), dev.samosa.client.modules.ModuleCategory.MOVEMENT, false));
    }

    @Subscribe
    public void onMovementInput(PlayerInputEvent event) {
        if (client.player == null || client.world == null || client.player.isDead()) {
            return;
        }
        event.forward = true;
        event.allowMovementInFreecam = true;
    }

}
