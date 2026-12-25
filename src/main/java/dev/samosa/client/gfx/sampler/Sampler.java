package dev.samosa.client.gfx.sampler;

import dev.samosa.client.gfx.sampler.SamplerInfo.Filter;
import dev.samosa.client.gfx.sampler.SamplerInfo.MipmapMode;
import dev.samosa.client.gfx.sampler.SamplerInfo.WrapMode;

import dev.samosa.client.gfx.resource.GpuResource;

public abstract class Sampler extends GpuResource {
    public final Filter filter;
    public final MipmapMode mipMode;
    public final WrapMode wrap;

    public Sampler(Filter filter, MipmapMode mipMode, WrapMode wrap) {
        this.filter = filter;
        this.mipMode = mipMode;
        this.wrap = wrap;
    }
}
