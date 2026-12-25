package dev.samosa.client.mixin;
import dev.samosa.client.platform.Platform;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.vertex.VertexFormat;
import dev.samosa.client.SamosaClient;
import dev.samosa.client.event.render.HudRenderEvent;
import dev.samosa.client.handlers.rotation.RotationPriority;
import dev.samosa.client.render.bridge.DrawContextAdapter;
import dev.samosa.client.render.bridge.MinecraftRenderState;
import dev.samosa.client.render.FramebufferBlur;
import dev.samosa.client.render.ui.UiRenderer;
import dev.samosa.client.gui.ClientScreen;
import dev.samosa.client.render.player.PlayerPreviewRenderer;
import dev.samosa.client.gfx.command.CommandEncoder;
import java.util.OptionalInt;
import java.util.function.Supplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiRenderer.class)
public abstract class GuiRendererMixin implements Platform.GuiLoop {
    @Shadow @Final private GuiRenderState state;
    @Unique private boolean samosa$mainGuiPass;
    @Unique private boolean samosa$pendingHud;
    @Unique private boolean samosa$drawHudBeforeBlur;
    @Unique private boolean samosa$mirrorDraws;

    
    @Unique
    private static boolean samosa$shouldDeferHud() {
        try {
            Class.forName(RotationPriority.class.getName(), true, RotationPriority.class.getClassLoader());
            Class.forName(Screen.class.getName(), true, Screen.class.getClassLoader());
        } catch (ClassNotFoundException missingResolvedClass) {
            throw new IllegalStateException("Resolved class initialization failed", missingResolvedClass);
        }
        Screen screen = MinecraftRenderState.getScreen();
        if (screen instanceof ClientScreen) {
            return true;
        }
        return screen == null && !MinecraftRenderState.hasOverlay();
    }

    @Inject(method = "render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/render/GuiRenderer;prepare()V"))
    private void prepareHudPass(CallbackInfo callback) {
        samosa$pendingHud = false;
        samosa$drawHudBeforeBlur = false;
        samosa$mirrorDraws = false;
        if (samosa$mainGuiPass && !SamosaClient.eventsDisabled && SamosaClient.uiRenderer != null && SamosaClient.commandEncoder != null
                && MinecraftClient.getInstance().world != null) {
            if (!SamosaClient.externalRendererActive && MinecraftRenderState.getScreen() instanceof ClientScreen) {
                SamosaClient.uiRenderer.updateBackdrop();
            }
            SamosaClient.uiRenderer.renderPendingItems();
            PlayerPreviewRenderer.beginFrame();
            if (!samosa$shouldDeferHud() && MinecraftRenderState.hasOverlay()) {
                if (!SamosaClient.externalRendererActive) {
                    samosa$renderHud(false);
                }
            } else {
                samosa$pendingHud = true;
                if (!samosa$shouldDeferHud()) {
                    samosa$drawHudBeforeBlur = ((Platform.GuiState) state).prepareScreenBlurLayer();
                }
            }
        }
    }

    @WrapOperation(method = "renderPreparedDraws", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/GameRenderer;renderBlur()V"))
    private void renderHudAtBlur(GameRenderer renderer, Operation<Void> original) {
        if (samosa$drawHudBeforeBlur) {
            samosa$drawHudBeforeBlur = false;
            samosa$pendingHud = false;
            if (SamosaClient.externalRendererActive) {
                samosa$mirrorDraws = true;
                samosa$renderHudToOverlay();
            } else {
                samosa$renderHud(false);
            }
        }
        if (!((Platform.GuiState) state).isScreenBlurLayerInstalled()) {
            original.call(renderer);
            if (samosa$mirrorDraws) {
                SamosaClient.externalRenderer.framebufferBlur().applyBlur();
            }
        }
    }

    @WrapOperation(method = "renderPreparedDraws", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/render/GuiRenderer;render(Ljava/util/function/Supplier;Lnet/minecraft/client/gl/Framebuffer;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/vertex/VertexFormat$IndexType;II)V", ordinal = 1))
    private void mirrorGuiDraw(GuiRenderer renderer, Supplier<String> label, Framebuffer target, GpuBufferSlice dynamicTransforms, GpuBufferSlice fog, GpuBuffer indices, VertexFormat.IndexType indexType, int start, int end, Operation<Void> original) {
        original.call(renderer, label, target, dynamicTransforms, fog, indices, indexType, start, end);
        if (samosa$mirrorDraws) {
            Framebuffer overlay = SamosaClient.externalRenderer.framebufferBlur().framebuffer();
            original.call(renderer, label, overlay, dynamicTransforms, fog, indices, indexType, start, end);
        }
    }

    @Inject(method = "render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/render/GuiRenderer;renderPreparedDraws(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V", shift = At.Shift.AFTER))
    private void finishPendingHud(CallbackInfo callback) {
        if (samosa$pendingHud) {
            samosa$pendingHud = false;
            samosa$drawHudBeforeBlur = false;
            samosa$renderHud(false);
        }
    }

    @Unique
    private void samosa$renderHud(boolean updateBackdrop) {
        UiRenderer renderer = SamosaClient.uiRenderer;
        if (updateBackdrop) {
            renderer.updateBackdrop();
        }
        renderer.beginFrame();
        samosa$postHudEvent();
        renderer.endFrame();
    }

    @Unique
    private void samosa$renderHudToOverlay() {
        FramebufferBlur overlay = SamosaClient.externalRenderer.framebufferBlur();
        overlay.captureMainFramebuffer();
        CommandEncoder encoder = SamosaClient.commandEncoder;
        SamosaClient.worldRenderer.beginTarget(encoder, overlay.colorTexture(), OptionalInt.empty());
        SamosaClient.uiRenderer.beginFrame(encoder, overlay.colorTexture(), overlay.depthTexture(), OptionalInt.empty());
        samosa$postHudEvent();
        SamosaClient.uiRenderer.endFrame();
    }

    @Unique
    private void samosa$postHudEvent() {
        MinecraftClient client = MinecraftClient.getInstance();
        int mouseX = (int) client.mouse.getScaledX(client.getWindow());
        int mouseY = (int) client.mouse.getScaledY(client.getWindow());
        DrawContext drawContext = new DrawContext(client, state, mouseX, mouseY);
        UiRenderer renderer = SamosaClient.uiRenderer;
        new HudRenderEvent(new MatrixStack(), client.getRenderTickCounter().getTickProgress(true), DrawContextAdapter.wrap(drawContext), renderer, renderer.backdropTexture).post();
    }

    @Override
    public void setMainGuiPass(boolean mainGuiPass) {
        samosa$mainGuiPass = mainGuiPass;
    }
}
