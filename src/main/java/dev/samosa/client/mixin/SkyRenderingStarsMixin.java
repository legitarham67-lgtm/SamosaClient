package dev.samosa.client.mixin;

import dev.samosa.client.SamosaClient;
import dev.samosa.client.modules.impl.render.SkyShaders;
import dev.samosa.client.gfx.FullscreenEffects;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.SkyRendering;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SkyRendering.class)
public class SkyRenderingStarsMixin {
    @Unique
    private static boolean samosa$hasCustomSky() {
        if (SamosaClient.eventsDisabled) {
            return false;
        }
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || client.world == null || SamosaClient.ModuleManager == null) {
            return false;
        }
        SkyShaders sky = (SkyShaders) SamosaClient.ModuleManager.findFeature(SkyShaders.class);
        return sky != null && sky.isEnabled();
    }

    @Inject(method = "renderTopSky", at = @At("HEAD"), cancellable = true)
    private void replaceTopSky(int color, CallbackInfo callback) {
        if (samosa$hasCustomSky() && FullscreenEffects.renderCustomSky()) {
            callback.cancel();
        }
    }

    @Inject(method = "renderEndSky", at = @At("HEAD"), cancellable = true)
    private void replaceEndSky(CallbackInfo callback) {
        if (samosa$hasCustomSky() && SkyShaders.shouldRenderInEnd() && FullscreenEffects.renderCustomSky()) {
            callback.cancel();
        }
    }

    @Inject(method = "renderGlowingSky", at = @At("HEAD"), cancellable = true)
    private void suppressGlowingSky(CallbackInfo callback) {
        if (samosa$hasCustomSky()) {
            callback.cancel();
        }
    }

    @Inject(method = "renderCelestialBodies", at = @At("HEAD"), cancellable = true)
    private void controlCelestialBodies(CallbackInfo callback) {
        if (samosa$hasCustomSky() && !SkyShaders.shouldRenderSunAndMoon()) {
            callback.cancel();
        }
    }

    @Inject(method = "drawEndLightFlash", at = @At("HEAD"), cancellable = true)
    private void suppressEndLightFlash(CallbackInfo callback) {
        if (samosa$hasCustomSky() && SkyShaders.shouldRenderInEnd()) {
            callback.cancel();
        }
    }
}
