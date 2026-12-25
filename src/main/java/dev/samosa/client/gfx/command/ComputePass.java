package dev.samosa.client.gfx.command;

import dev.samosa.client.gfx.buffer.BufferSlice;
import dev.samosa.client.gfx.pipeline.ComputePipeline;
import dev.samosa.client.gfx.sampler.Sampler;
import dev.samosa.client.gfx.texture.TextureInfo.TextureAccess;
import dev.samosa.client.gfx.texture.TextureView;
import dev.samosa.client.gfx.util.RenderChecks;

public abstract class ComputePass {
    public abstract void setPipeline(ComputePipeline pipeline);

    public void setBuffer(int binding, BufferSlice slice) {
        RenderChecks.require((slice.buffer().usage & 4) == 0, "buffer must not be a staging buffer");
    }

    public void setTexture(int binding, TextureView view) {
        RenderChecks.require(view.access == TextureAccess.SAMPLED
                        || view.access == TextureAccess.STORAGE_READ
                        || view.access == TextureAccess.STORAGE_WRITE, "texture bound at {} must be in a SAMPLED or STORAGE state", binding);
    }

    public abstract void setSampler(int binding, Sampler sampler);
    public abstract void setPushConstants(long address, int bytes);
    public abstract void dispatch(int x, int y, int z);
    public abstract void end();
}
