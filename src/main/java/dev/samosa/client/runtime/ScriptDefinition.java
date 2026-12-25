package dev.samosa.client.runtime;

import dev.samosa.client.modules.ModuleCategory;
import dev.samosa.client.keyboard.InputKey;
import dev.samosa.client.settings.Setting;
import java.util.List;
import java.util.Map;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;

public record ScriptDefinition(
    String id, String name, String description, ModuleCategory moduleCategory, InputKey key, List<Setting> settings, Map<String, Function> events, Function onEnable, Function onDisable, Scriptable scope,
    Scriptable scriptObject
) {
}
