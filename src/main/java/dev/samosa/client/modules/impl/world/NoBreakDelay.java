package dev.samosa.client.modules.impl.world;

import dev.samosa.client.modules.ModuleCategory;
import dev.samosa.client.modules.Module;
import dev.samosa.client.modules.ModuleInfo;
import dev.samosa.client.utils.strings.SegmentedText;

public class NoBreakDelay extends Module {
    public NoBreakDelay() {
        super(new ModuleInfo(dev.samosa.client.init.CatalogText.literal("No  Brak  Dlay"), dev.samosa.client.init.CatalogText.literal("Removes block break delay"), dev.samosa.client.modules.ModuleCategory.WORLD));
    }

}
