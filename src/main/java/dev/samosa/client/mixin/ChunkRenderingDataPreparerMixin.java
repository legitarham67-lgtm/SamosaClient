package dev.samosa.client.mixin;

import dev.samosa.client.SamosaClient;
import dev.samosa.client.event.render.OcclusionGraphEvent;
import net.minecraft.client.render.ChunkRenderingDataPreparer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ChunkRenderingDataPreparer.class)
public class ChunkRenderingDataPreparerMixin {
    @ModifyVariable(method = "updateSectionOcclusionGraph", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private boolean modifyUpdateSectionOcclusionGraph(boolean cullChunks) {
        if (SamosaClient.eventsDisabled) {
            return cullChunks;
        }
        if (!cullChunks) {
            return false;
        }
        OcclusionGraphEvent event = new OcclusionGraphEvent();
        event.post();
        return event.cancelled ? false : cullChunks;
    }
}
