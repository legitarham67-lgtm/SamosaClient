package dev.samosa.client.gfx.surface;

import dev.samosa.client.gfx.surface.SurfaceInfo.PresentMode;

import dev.samosa.client.gfx.command.CommandEncoder;
import dev.samosa.client.gfx.queue.CommandQueue;
import dev.samosa.client.gfx.resource.GpuResource;
import dev.samosa.client.gfx.texture.TextureView;

public abstract class Surface extends GpuResource {
    public abstract void resize(int width, int height, PresentMode presentMode);
    public abstract boolean needsResize();
    public abstract TextureView acquireTexture();
    public abstract void present(CommandQueue queue, CommandEncoder commands);
}
