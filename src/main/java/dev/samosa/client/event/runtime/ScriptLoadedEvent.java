package dev.samosa.client.event.runtime;

import dev.samosa.client.event.Event;
import dev.samosa.client.runtime.ScriptFeature;

public class ScriptLoadedEvent extends Event {
    private final ScriptFeature Module;
    private final String scriptName;

    public ScriptLoadedEvent(ScriptFeature Module, String scriptName) {
        this.Module = Module;
        this.scriptName = scriptName;
    }

    public ScriptFeature getFeature() { return Module; }

    
    public String getScriptName() { return scriptName; }
}
