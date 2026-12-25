package dev.samosa.client.render.world;

import dev.jadyen.hack.samosa.natives.NativeCapabilities;
import dev.samosa.client.render.ui.UiRenderer;

import dev.samosa.client.render.batch.BoxBatch;
import dev.samosa.client.render.batch.LineBatch;
import dev.samosa.client.render.batch.TracerBatch;
import dev.samosa.client.render.batch.ParticleBatch;
import dev.samosa.client.render.batch.VoxelBatch;
import dev.samosa.client.render.batch.RenderBatch;
import dev.samosa.client.render.batch.MultiTextureEffectBatch;
import dev.samosa.client.render.batch.MinecraftTextBatch;
import dev.samosa.client.render.world.DepthTestedWorldGeometry;
import dev.samosa.client.render.world.OverlayWorldGeometry;
import dev.samosa.client.render.texture.TexturePasses;
import dev.samosa.client.render.texture.ItemTextureCache;
import dev.samosa.client.render.bridge.GlTextureBridge;
import dev.samosa.client.render.bridge.MinecraftRenderPass;
import dev.samosa.client.render.bridge.MinecraftRenderState;
import dev.samosa.client.render.ui.GuiDimensions;
import dev.samosa.client.render.ui.GuiProjection;
import dev.samosa.client.render.NativeMemoryWrites;
import dev.samosa.client.render.FramebufferBlur;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.samosa.client.SamosaClient;
import dev.samosa.client.gfx.EffectBatch;
import dev.samosa.client.gfx.IndexedTextureEffectBatch;
import dev.samosa.client.gui.ClientScreen;
import dev.samosa.client.gfx.buffer.Buffer;
import dev.samosa.client.gfx.buffer.BufferInfo;
import dev.samosa.client.gfx.command.CommandEncoder;
import dev.samosa.client.gfx.command.RenderPass;
import dev.samosa.client.gfx.device.RenderDevice;
import dev.samosa.client.gfx.texture.Texture;
import dev.samosa.client.gfx.texture.TextureInfo.TextureAccess;
import dev.samosa.client.gfx.texture.TextureInfo.TextureFormat;
import dev.samosa.client.gfx.texture.TextureInfo;
import dev.samosa.client.gfx.texture.TextureInfo.TextureLayout;
import dev.samosa.client.gfx.texture.TextureView;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.Camera;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public final class WorldRenderContext {
    private static final int UNIFORM_USAGE = 2;
    private static final long CAMERA_UNIFORM_BYTES = 160;
    private static final long COMPOSITION_UNIFORM_BYTES = 64;
    private static final int COLOR_TEXTURE_USAGE = 9;

    
    public Vec3d cameraPosition = Vec3d.ZERO;
    
    public Matrix4f viewProjectionMatrix;

    private final DepthTestedWorldGeometry depthTestedGeometry;
    private final OverlayWorldGeometry overlayGeometry;
    private final RenderDevice device;
    private final Buffer cameraUniforms;
    private final Buffer compositionUniforms;
    private final EffectBatch worldComposite;
    private final EffectBatch backgroundComposite;
    private Texture worldColorTexture;
    private GpuTextureView minecraftColorSource;
    private TextureView minecraftColorView;

    public WorldRenderContext(RenderDevice device) {
        this.device = device;
        cameraUniforms = device.createBuffer(BufferInfo.builder().usage(UNIFORM_USAGE)
                .size(CAMERA_UNIFORM_BYTES).mapped(true).dynamic(true).build());
        depthTestedGeometry = new DepthTestedWorldGeometry(device, cameraUniforms);
        overlayGeometry = new OverlayWorldGeometry(device, cameraUniforms);
        compositionUniforms = device.createBuffer(BufferInfo.builder().usage(UNIFORM_USAGE)
                .size(COMPOSITION_UNIFORM_BYTES).dynamic(true).mapped(true).build());
        worldComposite = device.NativeCapabilities().sampledImageArrays()
                ? new MultiTextureEffectBatch(device, compositionUniforms, false, false, true)
                : new IndexedTextureEffectBatch(device, compositionUniforms, false, false, true);
        backgroundComposite = device.NativeCapabilities().sampledImageArrays()
                ? new MultiTextureEffectBatch(device, compositionUniforms, true, false, false)
                : new IndexedTextureEffectBatch(device, compositionUniforms, true, false, false);
        allocateWorldColor();
    }

    private void allocateWorldColor() {
        Framebuffer framebuffer = MinecraftRenderState.getFramebuffer(MinecraftClient.getInstance());
        worldColorTexture = device.createTexture(TextureInfo.builder()
                .width(framebuffer.textureWidth).height(framebuffer.textureHeight)
                .format(TextureFormat.BGRA8Unorm).usage(COLOR_TEXTURE_USAGE).build());
        worldColorTexture.views[0].yFlipped = GlTextureBridge.isYFlipped();
    }

    
    public void setMatrices(Matrix4f view, Matrix4f projection) {
        Camera camera = MinecraftRenderState.getCamera(MinecraftClient.getInstance());
        cameraPosition = camera.getCameraPos();
        viewProjectionMatrix = new Matrix4f(projection).mul(view);
        long address = cameraUniforms.mappedAddress();
        NativeMemoryWrites.putMatrix4f(address, view);
        NativeMemoryWrites.putMatrix4f(address + 64L, projection);
        NativeMemoryWrites.putFloat3(address + 128L, (float) cameraPosition.x, (float) cameraPosition.y, (float) cameraPosition.z);
        Framebuffer framebuffer = MinecraftRenderState.getFramebuffer(MinecraftClient.getInstance());
        NativeMemoryWrites.putFloat2(address + 144L, framebuffer.textureWidth, framebuffer.textureHeight);
    }

    
    public void beginFrame() {
        Framebuffer framebuffer = MinecraftRenderState.getFramebuffer(MinecraftClient.getInstance());
        if (worldColorTexture.width != framebuffer.textureWidth
                || worldColorTexture.height != framebuffer.textureHeight) {
            device.release(worldColorTexture);
            allocateWorldColor();
        }
        long address = compositionUniforms.mappedAddress();
        Matrix4f projection = GlTextureBridge.isYFlipped()
                ? new Matrix4f().ortho(0.0F, GuiDimensions.width(), 0.0F, GuiDimensions.height(), -1000.0F, 1000.0F, device.isVulkan())
                : GuiProjection.create(device);
        NativeMemoryWrites.putMatrix4f(address, projection);
        depthTestedGeometry.beginFrame();
        overlayGeometry.beginFrame();
        worldComposite.reset();
        backgroundComposite.reset();
    }

    
    public void flush() {
        depthTestedGeometry.renderTo(worldColorTexture.views[0]);
        overlayGeometry.renderTo(worldColorTexture.views[0]);
        CommandEncoder commands = SamosaClient.commandEncoder;
        if (!(MinecraftRenderState.getScreen() instanceof ClientScreen)) {
            SamosaClient.uiRenderer.updateBackdrop(commands);
        }
        commands.transitionTexture(worldColorTexture.views[0], 2, TextureAccess.SAMPLED, TextureLayout.SHADER_READ_ONLY);
        worldComposite.draw(worldColorTexture.views[0], 0.0F, 0.0F, GuiDimensions.width(), GuiDimensions.height(), 0.0F, 1.0F, 0.0F);
        if (SamosaClient.externalRendererActive) {
            return;
        }
        beginTarget(commands, mainColorTexture(), OptionalInt.empty());
    }

    
    public void beginTarget(CommandEncoder commands, TextureView target, OptionalInt clearColor) {
        worldComposite.prepare(commands);
        commands.transitionTexture(target, 2, TextureAccess.COLOR_ATTACHMENT, TextureLayout.COLOR_ATTACHMENT);
        RenderPass pass = commands.beginRenderPass(target, clearColor, null, OptionalDouble.empty());
        device.setViewportToTexture(pass, target);
        worldComposite.draw(commands, pass);
        pass.end();
    }

    
    public void compositeToTarget(CommandEncoder commands, TextureView target, TextureView source) {
        commands.transitionTexture(source, 2, TextureAccess.SAMPLED, TextureLayout.SHADER_READ_ONLY);
        backgroundComposite.draw(source, 0.0F, 0.0F, GuiDimensions.width(), GuiDimensions.height(), 0.0F, 1.0F, 0, GlTextureBridge.isYFlipped(), 0.0F);
        backgroundComposite.prepare(commands);
        worldComposite.prepare(commands);
        commands.transitionTexture(target, 2, TextureAccess.COLOR_ATTACHMENT, TextureLayout.COLOR_ATTACHMENT);
        RenderPass pass = commands.beginRenderPass(target, OptionalInt.of(0xFF000000), null, OptionalDouble.empty());
        device.setViewportToTexture(pass, target);
        backgroundComposite.draw(commands, pass);
        worldComposite.draw(commands, pass);
        pass.end();
    }

    
    public TextureView mainColorTexture() {
        GpuTextureView source = MinecraftRenderState.getFramebuffer(MinecraftClient.getInstance()).getColorAttachmentView();
        if (source != minecraftColorSource) {
            minecraftColorSource = source;
            minecraftColorView = GlTextureBridge.importColor(device, source);
        }
        return minecraftColorView;
    }

    
    public void destroy() {
        worldComposite.destroy();
        backgroundComposite.destroy();
        depthTestedGeometry.destroy();
        overlayGeometry.destroy();
    }

    public DepthTestedWorldGeometry getDepthTestedGeometry() {
        return depthTestedGeometry;
    }

    public OverlayWorldGeometry getOverlayGeometry() {
        return overlayGeometry;
    }
}
