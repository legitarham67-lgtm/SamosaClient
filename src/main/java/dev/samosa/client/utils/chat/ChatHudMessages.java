package dev.samosa.client.utils.chat;

import dev.samosa.client.MinecraftAccess;
import net.minecraft.text.Text;

public final class ChatHudMessages implements MinecraftAccess {
    private ChatHudMessages() {
    }

    public static void addMessage(Text message) {
        if (CLIENT.inGameHud == null) {
            return;
        }
        CLIENT.inGameHud.getChatHud().addMessage(message);
    }
}
