package dev.samosa.client.gfx.opengl;

import dev.samosa.client.gfx.shader.PrimitiveKind;
import dev.samosa.client.gfx.shader.ScalarKind;

public record PushConstantUniform(int location, PrimitiveKind kind, ScalarKind scalarKind, int components, int columns, int offset) {}
