package dev.samosa.client.render.texture;

import dev.samosa.client.gfx.device.RenderDevice;
import dev.samosa.client.gfx.texture.Texture;

public record TexturePassResources(Texture outline, Texture horizontalBlur, Texture verticalBlur) {
    public void release(RenderDevice device) {
        device.release(outline);
        device.release(horizontalBlur);
        device.release(verticalBlur);
    }
}
