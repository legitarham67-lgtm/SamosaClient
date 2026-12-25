package dev.samosa.client.runtime;

import dev.samosa.client.event.Event;
import dev.samosa.client.event.EventBus;
import dev.samosa.client.event.input.KeyboardEvent;
import dev.samosa.client.event.interaction.AttackAttemptEvent;
import dev.samosa.client.event.interaction.HandSwingEvent;
import dev.samosa.client.event.lifecycle.ClientTickEvent;
import dev.samosa.client.event.lifecycle.PlayerTickEvent;
import dev.samosa.client.event.movement.MovementPacketEvent;
import dev.samosa.client.event.network.PacketReceiveEvent;
import dev.samosa.client.event.network.PacketSendEvent;
import dev.samosa.client.event.render.HudRenderEvent;
import dev.samosa.client.event.render.WorldRenderEvent;
import dev.samosa.client.hud.HudSurfacePreview;
import dev.samosa.client.runtime.api.AttackEventView;
import dev.samosa.client.runtime.api.HandSwingEventView;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

public record ScriptCallbacks(ScriptEngine engine, ScriptDefinition definition) {
    private static final Map<String, Class<? extends Event>> EVENT_TYPES = Map.ofEntries(
        Map.entry("tick", ClientTickEvent.class), Map.entry("playerTick", PlayerTickEvent.class), Map.entry("render2d", HudRenderEvent.class), Map.entry("render3d", WorldRenderEvent.class), Map.entry("packetSend", PacketSendEvent.class), Map.entry("packetReceive", PacketReceiveEvent.class), Map.entry("move", MovementPacketEvent.class), Map.entry("key", KeyboardEvent.class), Map.entry("attack", AttackAttemptEvent.class), Map.entry("swingHand", HandSwingEvent.class)
    );
    private static final Map<Class<? extends Event>, Function<Event, Object>> EVENT_ADAPTERS = Map.of(
        AttackAttemptEvent.class, event -> new AttackEventView((AttackAttemptEvent) event), HandSwingEvent.class, event -> new HandSwingEventView((HandSwingEvent) event), HudRenderEvent.class, event -> new HudSurfacePreview((HudRenderEvent) event)
    );

    
    public static Set<String> eventNames() { return EVENT_TYPES.keySet(); }

    
    public void register() {
        definition.events().forEach((name, callback) -> {
            Class<? extends Event> type = EVENT_TYPES.get(name);
            Function<Event, Object> adapter = EVENT_ADAPTERS.get(type);
            EventBus.registerCallback(type, this, event -> invoke(callback, adapter, event));
        });
    }

    
    public void unregister() { EventBus.unregisterCallbacks(this); }

    private void invoke(org.mozilla.javascript.Function callback, Function<Event, Object> adapter, Event event) {
        try {
            Object argument = adapter == null ? event : adapter.apply(event);
            engine.call(callback, definition.scope(), definition.scriptObject(), new Object[]{argument});
        } catch (Exception exception) {
            ScriptErrorReporter.report(ScriptEngine.LOGGER, definition.id(), "event handler", exception);
        }
    }
}
