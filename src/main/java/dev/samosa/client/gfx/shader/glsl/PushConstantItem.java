package dev.samosa.client.gfx.shader.glsl;

import dev.samosa.client.gfx.shader.PrimitiveKind;
import dev.samosa.client.gfx.shader.ScalarKind;

public final class PushConstantItem {
    public String accessPath;
    public int offset;
    public PrimitiveKind kind;
    public ScalarKind scalarKind;
    public int components;
    public int columns;
}
