package dev.samosa.client.modules.impl.utility;

import dev.samosa.client.init.CatalogText;
import dev.samosa.client.event.Subscribe;
import dev.samosa.client.event.input.UsingItemQueryEvent;
import dev.samosa.client.modules.ModuleCategory;
import dev.samosa.client.modules.Module;
import dev.samosa.client.modules.ModuleInfo;

public class MultiUse extends Module {
    public MultiUse() {
        super(new ModuleInfo(CatalogText.literal("Mlti  Use"), CatalogText.literal("Attack and use items in the same tick"), ModuleCategory.UTILITY, false));
    }

    @Subscribe
    private void onUsingItemQuery(UsingItemQueryEvent event) {
        if (isOutsideWorld()) {
            return;
        }
        event.setUsingItem(false);
    }
}
