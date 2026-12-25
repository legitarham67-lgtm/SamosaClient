package dev.samosa.client.modules.impl.internals;

import dev.samosa.client.SamosaClient;
import dev.samosa.client.init.CatalogSettings;
import dev.samosa.client.init.CatalogText;
import dev.samosa.client.config.ModuleConfig;
import dev.samosa.client.config.NameRegistry;
import dev.samosa.client.event.EventBus;
import dev.samosa.client.modules.impl.internals.ClientCleanupAction;
import dev.samosa.client.modules.ModuleCategory;
import dev.samosa.client.modules.Module;
import dev.samosa.client.modules.ModuleInfo;
import dev.samosa.client.hud.HudRenderer;
import dev.samosa.client.gfx.FullscreenEffects;
import dev.samosa.client.gui.ScreenManager;
import dev.samosa.client.gui.dashboard.DashboardController;
import dev.samosa.client.settings.BooleanSetting;
import dev.samosa.client.settings.TextSetting;
import dev.samosa.client.utils.audio.AudioUtils;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.CodeSource;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;

public class SelfDestruct extends Module {
    private boolean destructionStarted;
    private static BooleanSetting replaceMods;
    private static TextSetting url;

    public SelfDestruct() {
        super(new ModuleInfo(CatalogText.literal("Slf  Dstrct"), CatalogText.literal("Self destructs the client to hide any traces of itself"), ModuleCategory.INTERNALS));
    }

    @Override
    public void postInitialize() {
        url.setVisibilityPredicate(ignored -> replaceMods.getValue());
    }

    @Override
    public boolean isPersistent() { return false; }

    @Override
    public void onEnable() {
        if (destructionStarted || SamosaClient.eventsDisabled) return;
        initializeClass(ModuleConfig.class);
        if (SamosaClient.ModuleConfig != null) {
            try {
                initializeClass(ModuleConfig.class);
                SamosaClient.ModuleConfig.save("_autosave");
            } catch (RuntimeException saveFailure) {
            }
        }
        destructionStarted = true;
        SamosaClient.eventsDisabled = true;
        initializeClass(ScreenManager.class);
        if (SamosaClient.screenManager != null) {
            initializeClass(ScreenManager.class);
            SamosaClient.screenManager.close();
        }
        initializeClass(MinecraftClient.class);
        client.send(this::finishSelfDestruct);
    }

    private void finishSelfDestruct() {
        List<ClientCleanupAction> actions = new ClientStringCleanup(SamosaClient.class).collectActions(
                NameRegistry.class, () -> DashboardController.INSTANCE, () -> HudRenderer.INSTANCE);
        if (replaceMods.getValue()) replaceModFiles();
        if (SamosaClient.screenManager != null) {
            SamosaClient.screenManager.close();
            SamosaClient.screenManager.destroy();
        }
        if (SamosaClient.handlerManager != null) SamosaClient.handlerManager.shutdown();
        if (SamosaClient.ModuleManager != null) SamosaClient.ModuleManager.shutdownExcept(this);
        AudioUtils.shutdown();
        FullscreenEffects.releaseResources();
        EventBus.clear();
        SamosaClient.externalRendererActive = false;
        if (SamosaClient.externalRenderer != null) {
            try {
                SamosaClient.externalRenderer.close();
            } catch (RuntimeException rendererFailure) {
            }
            SamosaClient.externalRenderer = null;
        }
        SamosaClient.screenManager = null;
        SamosaClient.handlerManager = null;
        SamosaClient.ModuleManager = null;
        setEnabled(false);
        if (SamosaClient.ModuleConfig != null) SamosaClient.ModuleConfig.close();
        SamosaClient.ModuleConfig = null;
        Set<String> strings = Collections.newSetFromMap(new IdentityHashMap<>());
        NameRegistry.collectAssignedNames(strings);
        HudRenderer.INSTANCE.collectKeybindIds(strings);
        HudRenderer.INSTANCE.resetTransientState();
        NameRegistry.clearAssignments();
        actions.forEach(ClientCleanupAction::clear);
        actions.clear();
        ClientStringCleanup.clearStrings(strings);
        strings.clear();
        System.gc();
    }

    
    private void replaceModFiles() {
        return;
    }

    
    private Path resolveModPath(String expectedProtocol, String modId) {
        try {
            CodeSource source = SamosaClient.class.getProtectionDomain().getCodeSource();
            if (source != null && source.getLocation() != null
                    && expectedProtocol.equalsIgnoreCase(source.getLocation().getProtocol())) {
                Path path = Path.of(source.getLocation().toURI());
                if (Files.isRegularFile(path)) return path;
            }
        } catch (Exception unavailableCodeSource) {
        }
        return FabricLoader.getInstance().getModContainer(modId)
                .map(container -> container.getOrigin().getPaths())
                .filter(paths -> !paths.isEmpty())
                .map(paths -> paths.get(0))
                .filter(Files::isRegularFile)
                .orElse(null);
    }

    private static void initializeClass(Class<?> type) {
        try {
            Class.forName(type.getName(), true, type.getClassLoader());
        } catch (ClassNotFoundException failure) {
            throw new IllegalStateException("Resolved class initialization failed", failure);
        }
    }

    
    public static void appendBootstrapSettings(SelfDestruct Module) {
        CatalogSettings.append(Module, replaceMods);
        CatalogSettings.append(Module, url);
    }

    
    public static void assignBootstrapSettings(SelfDestruct Module, BooleanSetting preparedReplaceMods, TextSetting preparedUrl) {
        replaceMods = preparedReplaceMods;
        url = preparedUrl;
    }
}
