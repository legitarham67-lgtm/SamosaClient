package dev.samosa.client.gfx.opengl;

import dev.samosa.client.gfx.buffer.Buffer;
import dev.samosa.client.gfx.buffer.BufferAccess;
import dev.samosa.client.gfx.buffer.BufferRangeState;
import dev.samosa.client.gfx.buffer.BufferSlice;
import dev.samosa.client.gfx.command.CommandEncoder;
import dev.samosa.client.gfx.command.ComputePass;
import dev.samosa.client.gfx.command.RenderPass;
import dev.samosa.client.gfx.command.TransferPass;
import dev.samosa.client.gfx.surface.RenderTargetLease;
import dev.samosa.client.gfx.texture.TextureInfo.TextureAccess;
import dev.samosa.client.gfx.texture.TextureInfo.TextureLayout;
import dev.samosa.client.gfx.texture.TextureView;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import java.util.function.Supplier;
import static org.lwjgl.opengl.GL42C.glMemoryBarrier;

public class OpenGlCommandEncoder extends CommandEncoder {
    private final OpenGlDevice device;

    OpenGlCommandEncoder(OpenGlDevice device) { this.device = device; }
    @Override public TransferPass beginTransfer() { return new OpenGlTransferPass(); }
    @Override public ComputePass beginComputePass() { return new OpenGlComputePass(); }

    @Override
    public RenderPass beginExternalRenderPass(Supplier<RenderTargetLease> target) {
        return new OpenGlRenderPass(device, target.get());
    }

    @Override
    public RenderPass beginRenderPass(TextureView color, OptionalInt clearColor, TextureView depth, OptionalDouble clearDepth) {
        OpenGlRenderPass pass = new OpenGlRenderPass(device, null);
        pass.setAttachments(color, depth);
        pass.clearAttachments(clearColor, depth == null ? OptionalDouble.empty() : clearDepth);
        return pass;
    }

    @Override
    public void transitionBuffer(BufferSlice slice, int stages, BufferAccess access) {
        Buffer buffer = slice.buffer();
        for (BufferRangeState previous : buffer.overlappingRanges(slice.offset(), slice.length())) {
            if (previous.access == BufferAccess.STORAGE_WRITE) {
                glMemoryBarrier(OpenGlMemoryBarriers.bufferConsumerBits(access));
                break;
            }
        }
        buffer.setRangeState(slice.offset(), slice.length(), access, stages);
    }

    @Override
    public void transitionTexture(TextureView view, int stages, TextureAccess access, TextureLayout layout) {
        if (view.access == TextureAccess.STORAGE_WRITE) {
            glMemoryBarrier(OpenGlMemoryBarriers.textureConsumerBits(access));
        }
        view.access = access;
        if (layout != null) view.layout = layout;
    }
}
