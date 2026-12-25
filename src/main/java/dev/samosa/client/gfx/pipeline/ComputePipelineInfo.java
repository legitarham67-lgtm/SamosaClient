package dev.samosa.client.gfx.pipeline;

import dev.samosa.client.gfx.device.RenderDevice;
import dev.jadyen.hack.samosa.natives.NativeModule;
import dev.samosa.client.gfx.shader.wgsl.WgslParser;

public final class ComputePipelineInfo {
    public final NativeModule Module;
    public int pushConstantBytes;

    public ComputePipelineInfo(RenderDevice device, String path) {
        pushConstantBytes = 0;
        Module = WgslParser.parseSource(device.resourceLoader.loadText(path));
    }
}
