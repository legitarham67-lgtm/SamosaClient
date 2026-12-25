package dev.samosa.client.runtime;

import dev.samosa.client.settings.BooleanSetting;
import dev.samosa.client.settings.ChoiceSetting;
import dev.samosa.client.settings.ColorSetting;
import dev.samosa.client.settings.FloatRangeSetting;
import dev.samosa.client.settings.FloatSetting;
import dev.samosa.client.settings.HotbarSlotsSetting;
import dev.samosa.client.settings.IntSetting;
import dev.samosa.client.settings.KeybindSetting;
import dev.samosa.client.settings.MultiChoiceSetting;
import dev.samosa.client.settings.Setting;
import dev.samosa.client.settings.TextSetting;
import java.util.Objects;
import org.mozilla.javascript.NativeArray;
import org.mozilla.javascript.NativeObject;
import org.mozilla.javascript.Undefined;

public final class SettingValueReader {
    private SettingValueReader() {
    }

    public static Object toJs(Setting setting) {
        Objects.requireNonNull(setting);
        return switch (setting) {
            case BooleanSetting value -> value.getValue();
            case IntSetting value -> value.getValue();
            case FloatSetting value -> value.getValue();
            case ChoiceSetting value -> value.getValue().toString();
            case TextSetting value -> value.getText();
            case ColorSetting value -> value.getArgb();
            case KeybindSetting value -> value.getKey();
            case FloatRangeSetting value -> {
                NativeObject range = new NativeObject();
                range.defineProperty("min", value.getLower(), 0);
                range.defineProperty("max", value.getUpper(), 0);
                yield range;
            }
            case MultiChoiceSetting value -> {
                NativeObject group = new NativeObject();
                value.toStringMap().forEach((name, enabled) -> group.defineProperty(name, enabled, 0));
                yield group;
            }
            case HotbarSlotsSetting value -> {
                NativeArray slots = new NativeArray(9L);
                for (int index = 0; index < 9; index++) {
                    slots.put(index, slots, value.isSelected(index));
                }
                yield slots;
            }
            default -> Undefined.instance;
        };
    }
}
