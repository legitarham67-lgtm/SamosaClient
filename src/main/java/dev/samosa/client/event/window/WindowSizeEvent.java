package dev.samosa.client.event.window;

import dev.samosa.client.event.Event;

public class WindowSizeEvent extends Event {
    
    public final int width;
    
    public final int height;

    
    public WindowSizeEvent(int width, int height) {
        this.width = width;
        this.height = height;
    }
}
