package dev.samosa.client.modules.impl.utility;

import dev.samosa.client.event.Subscribe;
import dev.samosa.client.event.interaction.ItemUseEvent;
import dev.samosa.client.init.CatalogText;
import dev.samosa.client.modules.Module;
import dev.samosa.client.modules.ModuleInfo;
import dev.samosa.client.mixin.accessor.MinecraftClientAccessor;
import dev.samosa.client.settings.FloatRangeSetting;
import dev.samosa.client.settings.ItemListSetting;
import dev.samosa.client.settings.specialized.FastUseItemListSetting;
import net.minecraft.item.Item;

public class FastUse extends Module {
    public static final CharSequence BLOCKS_GROUP = CatalogText.literal("Blocks");
    public static final CharSequence FOOD_GROUP = CatalogText.literal("Food");
    public static final CharSequence POTIONS_GROUP = CatalogText.literal("Potions");
    public static final CharSequence ENDER_PEARLS_GROUP = CatalogText.literal("Ender Pearls");
    public static final CharSequence THROWABLES_GROUP = CatalogText.literal("Throwables");
    public static final CharSequence BUCKETS_GROUP = CatalogText.literal("Buckets");
    public static final CharSequence FIREWORKS_GROUP = CatalogText.literal("Fireworks");
    public static FloatRangeSetting delay;
    public static ItemListSetting items = new FastUseItemListSetting(CatalogText.literal("Items"));

    public FastUse() {
        super(new ModuleInfo(dev.samosa.client.init.CatalogText.literal("Fst  Use"), dev.samosa.client.init.CatalogText.literal("Faster item use"), dev.samosa.client.modules.ModuleCategory.UTILITY));
    }

    @Override
    public void postInitialize() {
        delay.tooltip(CatalogText.literal("Timing"));
    }

    @Subscribe
    private void onItemUsePost(ItemUseEvent.Post event) {
        if (isOutsideWorld()) {
            return;
        }
        if (client.interactionManager == null || client.interactionManager.isBreakingBlock()) {
            return;
        }
        if (items.getSelectedCount() > 0) {
            Item mainHandItem = client.player.getMainHandStack().getItem();
            Item offHandItem = client.player.getOffHandStack().getItem();
            if (!items.isEntrySelected(mainHandItem) && !items.isEntrySelected(offHandItem)) {
                return;
            }
        }
        ((MinecraftClientAccessor) client).setItemUseCooldown((int) delay.sampleUniform());
    }

}
