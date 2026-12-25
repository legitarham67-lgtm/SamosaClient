package dev.samosa.client.event.interaction;

import dev.samosa.client.event.Event;
import dev.samosa.client.event.EventPhase;

public class BlockBreakingEvent extends Event {
    public BlockBreakingEvent(EventPhase phase) {
        super(phase);
    }

    public static class Pre extends BlockBreakingEvent {
        public Pre() {
            super(EventPhase.PRE);
        }
    }
}
