package dev.samosa.client.mixin;

import dev.samosa.client.SamosaClient;
import dev.samosa.client.event.input.KeyboardEvent;
import dev.samosa.client.keyboard.InputKey;
import net.minecraft.client.Keyboard;
import net.minecraft.client.input.KeyInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Keyboard.class)
public class KeyboardMixin {
    @Inject(method = "onKey", at = @At("HEAD"))
    public void postKeyEvent(long window, int action, KeyInput input, CallbackInfo callback) {
        if (SamosaClient.eventsDisabled) {
            return;
        }
        if (!InputKey.ESCAPE.matches(input.key())) {
            new KeyboardEvent(input.key(), action).post();
        }
    }
}
