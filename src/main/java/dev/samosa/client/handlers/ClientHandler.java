package dev.samosa.client.handlers;

import dev.samosa.client.MinecraftAccess;
import net.minecraft.client.MinecraftClient;

public class ClientHandler implements MinecraftAccess {
    protected static final MinecraftClient CLIENT = MinecraftClient.getInstance();
}
