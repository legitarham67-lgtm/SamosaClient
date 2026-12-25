package dev.samosa.client.settings.ui;

import dev.samosa.client.hud.ItemHudLayout;

@FunctionalInterface
public interface SettingWidgetRenderer {
    void render(ItemHudLayout context);
}
