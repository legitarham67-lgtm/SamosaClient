package dev.samosa.client.gfx.shader;

import dev.jadyen.hack.samosa.natives.NativeModule;
import dev.samosa.client.gfx.shader.wgsl.WgslToGlsl;

public record ShaderResourceLayout(ResourceBindingKind[] bindingKinds, int[] bindingCounts) {
    public static ShaderResourceLayout reflect(NativeModule NativeModule) {
        return WgslToGlsl.reflectLayout(NativeModule.wgslSource());
    }
}
