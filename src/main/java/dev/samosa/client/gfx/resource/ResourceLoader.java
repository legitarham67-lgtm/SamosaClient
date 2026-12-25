package dev.samosa.client.gfx.resource;

public interface ResourceLoader {
    String loadText(String path);

    byte[] loadBytes(String path);
}
