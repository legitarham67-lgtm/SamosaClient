package dev.samosa.client.handlers.rotation;

import dev.samosa.client.modules.Module;
import dev.samosa.client.utils.Rotation;
import net.minecraft.entity.LivingEntity;

public record RotationState(Rotation playerRotation, Rotation currentRotation, Rotation previousRotation, boolean active, Module owner, LivingEntity target, AimState state) {
}
