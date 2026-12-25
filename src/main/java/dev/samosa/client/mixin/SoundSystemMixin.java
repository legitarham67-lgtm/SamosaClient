package dev.samosa.client.mixin;

import dev.samosa.client.SamosaClient;
import dev.samosa.client.utils.audio.AudioUtils;
import net.minecraft.client.sound.SoundSystem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SoundSystem.class)
public abstract class SoundSystemMixin {
    @Inject(method = "reloadSounds()V", at = @At("TAIL"))
    private void onReloadSoundsTail(CallbackInfo callback) {
        if (!SamosaClient.eventsDisabled) {
            AudioUtils.rebuildBuffers();
        }
    }

    @Inject(method = "tick(Z)V", at = @At("HEAD"))
    private void onTickHead(boolean paused, CallbackInfo callback) {
        if (!SamosaClient.eventsDisabled) {
            AudioUtils.tick();
        }
    }
}
