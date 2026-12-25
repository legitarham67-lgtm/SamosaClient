package dev.samosa.client.render.texture;

import dev.samosa.client.SamosaClient;
import dev.samosa.client.gfx.texture.Texture;

import dev.samosa.client.render.bridge.GlTextureBridge;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.samosa.client.gfx.device.RenderDevice;
import dev.samosa.client.gfx.texture.TextureView;

final class BorrowedTextureViewCache {
    private GpuTextureView source;
    private TextureView view;

    TextureView get(RenderDevice device, GpuTextureView nextSource) {
        if (source != nextSource) {
            source = nextSource;
            view = GlTextureBridge.importColor(device, nextSource);
        }
        return view;
    }
}
