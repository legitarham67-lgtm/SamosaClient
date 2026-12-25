package dev.samosa.client.event.window;

import dev.samosa.client.event.Event;

public class WindowFocusEvent extends Event {
    
    public final boolean focused;

    
    public WindowFocusEvent(boolean focused) {
        this.focused = focused;
    }
}
