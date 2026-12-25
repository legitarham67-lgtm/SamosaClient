package dev.samosa.client.render.batch;

import dev.samosa.client.gfx.command.CommandEncoder;
import dev.samosa.client.gfx.command.RenderPass;

public interface RenderBatch {
    
    default void prepare(CommandEncoder encoder) {}

    
    default void reset() {}

    void draw(CommandEncoder encoder, RenderPass pass);

    void destroy();
}
