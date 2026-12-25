package dev.samosa.client.gui.dashboard;

import dev.samosa.client.settings.Setting;
import java.util.List;

public record SettingSection(CharSequence title, List<Setting> settings) {
}
