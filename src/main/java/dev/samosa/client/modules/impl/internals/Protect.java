package dev.samosa.client.modules.impl.internals;

import dev.samosa.client.event.Subscribe;
import dev.samosa.client.event.render.SkinTexturesEvent;
import dev.samosa.client.event.render.TextTransformEvent;
import dev.samosa.client.modules.Module;
import dev.samosa.client.modules.ModuleInfo;
import dev.samosa.client.gui.ScreenManager;
import dev.samosa.client.settings.TextSetting;
import java.util.Optional;
import net.minecraft.component.type.ProfileComponent;

public class Protect extends Module {
    public static TextSetting nickname;
    public static TextSetting skin;

    public Protect() {
        super(new ModuleInfo(dev.samosa.client.init.CatalogText.literal("Prtct"), dev.samosa.client.init.CatalogText.literal("Replaces your name and skin everywhere they are shown"), dev.samosa.client.modules.ModuleCategory.INTERNALS));
    }

    @Subscribe
    private void onTextTransform(TextTransformEvent event) {
        String replacement = nickname.getText();
        if (replacement.isEmpty()) {
            return;
        }
        String username = client.getSession().getUsername();
        if (username.isEmpty() || username.equals(replacement)) {
            return;
        }
        event.text = event.text.replace(username, replacement);
    }

    @Subscribe
    private void onSkinTextures(SkinTexturesEvent event) {
        String profileName = skin.getText();
        if (profileName.isEmpty() || ScreenManager.focusedSetting == skin) {
            return;
        }
        if (!client.uuidEquals(event.playerId)) {
            return;
        }
        client.getPlayerSkinCache().getFuture(ProfileComponent.ofDynamic(profileName))
                .getNow(Optional.empty())
                .ifPresent(entry -> event.textures = entry.getTextures());
    }

}
