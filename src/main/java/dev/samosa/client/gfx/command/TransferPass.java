package dev.samosa.client.gfx.command;

import dev.samosa.client.gfx.buffer.BufferSlice;
import dev.samosa.client.gfx.texture.TextureView;

public abstract class TransferPass {
    public abstract void uploadTexture(TextureView destination, BufferSlice source);
    public abstract void end();
}
