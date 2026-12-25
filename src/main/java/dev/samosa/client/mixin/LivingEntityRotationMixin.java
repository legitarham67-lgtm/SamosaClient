package dev.samosa.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import dev.samosa.client.SamosaClient;
import dev.samosa.client.event.movement.RotationContext;
import dev.samosa.client.event.movement.RotationEvent;
import dev.samosa.client.modules.impl.render.SwingSpeed;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityRotationMixin extends Entity {
    @Unique private boolean samosa$rotationOverridden;
    @Unique private float samosa$savedYaw;
    @Unique private float samosa$savedPitch;

    public LivingEntityRotationMixin(EntityType<?> type, World world) {
        super(type, world);
    }

    @Inject(method = "tickMovement", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;tickMovementInput()V", shift = At.Shift.AFTER))
    private void applyMovementRotation(CallbackInfo callback) {
        if (!SamosaClient.eventsDisabled && (Object) this == MinecraftClient.getInstance().player) {
            RotationEvent rotation = RotationEvent.dispatch(RotationContext.MOVEMENT, getYaw(), getPitch());
            samosa$rotationOverridden = rotation.getYaw() != getYaw() || rotation.getPitch() != getPitch();
            if (samosa$rotationOverridden) {
                samosa$savedYaw = getYaw();
                samosa$savedPitch = getPitch();
                setYaw(rotation.getYaw());
                setPitch(rotation.getPitch());
            }
        }
    }

    @Inject(method = "tickMovement", at = @At("RETURN"))
    private void restoreMovementRotation(CallbackInfo callback) {
        if (samosa$rotationOverridden) {
            samosa$rotationOverridden = false;
            setYaw(samosa$savedYaw);
            setPitch(samosa$savedPitch);
        }
    }

    @ModifyExpressionValue(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;getYaw()F", ordinal = 0))
    private float modifyFirstTickYaw(float original) {
        return samosa$resolveBodyYaw(original);
    }

    @ModifyExpressionValue(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;getYaw()F", ordinal = 1))
    private float modifySecondTickYaw(float original) {
        return samosa$resolveBodyYaw(original);
    }

    @ModifyExpressionValue(method = "turnHead", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;getYaw()F"))
    private float modifyHeadTurnYaw(float original) {
        return samosa$resolveBodyYaw(original);
    }

    @Unique
    private float samosa$resolveBodyYaw(float original) {
        return (Object) this != MinecraftClient.getInstance().player ? original
                : RotationEvent.dispatch(RotationContext.BODY, original, MinecraftClient.getInstance().player.getPitch()).getYaw();
    }

    @Inject(method = "getHandSwingDuration", at = @At("HEAD"), cancellable = true)
    private void modifyHandSwingDuration(CallbackInfoReturnable<Integer> callback) {
        if (!SamosaClient.eventsDisabled && SamosaClient.ModuleManager != null && (Object) this == MinecraftClient.getInstance().player) {
            SwingSpeed swing = (SwingSpeed) SamosaClient.ModuleManager.findFeature(SwingSpeed.class);
            if (swing != null && swing.isEnabled()) {
                callback.setReturnValue(SwingSpeed.swingSpeed.getValue());
            }
        }
    }
}
