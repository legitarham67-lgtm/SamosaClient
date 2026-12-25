package dev.samosa.client.gui.notification;

import dev.samosa.client.hud.HudIcon;

public record NotificationMessage(long id, CharSequence text, HudIcon icon) {
}
