package dev.samosa.client.render.world;

import dev.samosa.client.gfx.texture.Texture;
import dev.samosa.client.gfx.texture.TextureInfo;
import dev.samosa.client.particle.Particle;
import dev.samosa.client.render.bridge.GlTextureBridge;
import dev.samosa.client.render.bridge.MinecraftRenderState;
import dev.samosa.client.utils.Rotation;

import dev.samosa.client.render.batch.BoxBatch;
import dev.samosa.client.render.batch.LineBatch;
import dev.samosa.client.render.batch.ParticleBatch;
import dev.samosa.client.render.batch.RenderBatch;
import dev.samosa.client.render.batch.TracerBatch;
import com.mojang.blaze3d.textures.GpuTextureView;
import dev.samosa.client.SamosaClient;
import dev.samosa.client.particle.ParticleUv;
import dev.samosa.client.gfx.TriangleBatch;
import dev.samosa.client.gfx.buffer.Buffer;
import dev.samosa.client.gfx.command.CommandEncoder;
import dev.samosa.client.gfx.command.RenderPass;
import dev.samosa.client.gfx.device.RenderDevice;
import dev.samosa.client.gfx.texture.TextureInfo.TextureAccess;
import dev.samosa.client.gfx.texture.TextureInfo.TextureLayout;
import dev.samosa.client.gfx.texture.TextureView;
import java.util.ArrayList;
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;
import net.minecraft.client.MinecraftClient;
import dev.samosa.client.render.world.WorldGeometry;

public final class DepthTestedWorldGeometry extends WorldGeometry {
    private final RenderDevice device;
    private final List<RenderBatch> batches = new ArrayList<>();
    private final BoxBatch boxes;
    private final TracerBatch tracers;
    private final LineBatch lines;
    private final TriangleBatch triangles;
    private final ParticleBatch particles;
    private Object minecraftDepthSource;
    private TextureView minecraftDepthView;

    public DepthTestedWorldGeometry(RenderDevice device, Buffer cameraUniforms) {
        this.device = device;
        boxes = new BoxBatch(device, cameraUniforms);
        tracers = new TracerBatch(device, cameraUniforms);
        lines = new LineBatch(device, cameraUniforms);
        triangles = new TriangleBatch(device, cameraUniforms);
        particles = new ParticleBatch(device, cameraUniforms);
        batches.add(boxes);
        batches.add(tracers);
        batches.add(lines);
        batches.add(triangles);
        batches.add(particles);
    }

    @Override
    public void beginFrame() {
        batches.forEach(RenderBatch::reset);
    }

    public void renderTo(TextureView colorTarget) {
        CommandEncoder commands = SamosaClient.commandEncoder;
        batches.forEach(batch -> batch.prepare(commands));
        TextureView depth = depthTexture();
        commands.transitionTexture(colorTarget, 2, TextureAccess.COLOR_ATTACHMENT, TextureLayout.COLOR_ATTACHMENT);
        commands.transitionTexture(depth, 8, TextureAccess.DEPTH_ATTACHMENT, TextureLayout.DEPTH_ATTACHMENT);
        RenderPass pass = commands.beginRenderPass(colorTarget, OptionalInt.of(0), depth, OptionalDouble.empty());
        device.setViewportToTexture(pass, colorTarget);
        batches.forEach(batch -> batch.draw(commands, pass));
        pass.end();
    }

    private TextureView depthTexture() {
        GpuTextureView source = MinecraftRenderState.getFramebuffer(MinecraftClient.getInstance()).getDepthAttachmentView();
        if (source != minecraftDepthSource) {
            minecraftDepthSource = source;
            minecraftDepthView = GlTextureBridge.importView(device, source, device.depthFormat());
        }
        return minecraftDepthView;
    }

    @Override
    public void destroy() {
        batches.forEach(RenderBatch::destroy);
    }

    @Override
    public void drawBox(double x, double y, double z, double width, double height, double depth, int color) {
        boxes.add(x, y, z, width, height, depth, color);
    }

    @Override
    public void drawTracer(double x, double y, double z, int color) {
        tracers.add(x, y, z, color, SamosaClient.worldRenderer.cameraPosition);
    }

    @Override
    public void drawLine(double x1, double y1, double z1, double x2, double y2, double z2, int color) {
        lines.add(x1, y1, z1, x2, y2, z2, color, SamosaClient.worldRenderer.cameraPosition);
    }

    @Override
    public void drawTriangle(double x1, double y1, double z1, int color1, double x2, double y2, double z2, int color2, double x3, double y3, double z3, int color3) {
        triangles.addTriangle(SamosaClient.worldRenderer.cameraPosition, x1, y1, z1, color1, x2, y2, z2, color2, x3, y3, z3, color3);
    }

    @Override
    public void drawParticle(double x, double y, double z, float size, int color, ParticleUv uv, float rotation) {
        particles.add(x, y, z, size, color, uv, rotation, SamosaClient.worldRenderer.cameraPosition);
    }
}
