package dev.samosa.client;

import dev.samosa.client.chunk.ChunkScanManager;
import dev.samosa.client.chunk.ChunkController;
import dev.samosa.client.config.ModuleConfig;
import dev.samosa.client.event.EventBus;
import dev.samosa.client.event.Subscribe;
import dev.samosa.client.event.lifecycle.FrameStartEvent;
import dev.samosa.client.modules.ModuleManager;
import dev.samosa.client.friends.FriendManager;
import dev.samosa.client.handlers.HandlerManager;
import dev.samosa.client.hud.HudRenderer;
import dev.samosa.client.particle.ParticleManager;
import dev.samosa.client.render.bridge.GlFramebufferBridge;
import dev.samosa.client.render.RenderBackendManager;
import dev.samosa.client.render.bridge.RendererPlatformBridge;
import dev.samosa.client.render.ui.UiRenderer;
import dev.samosa.client.render.world.WorldRenderContext;
import dev.samosa.client.gui.ScreenManager;
import dev.samosa.client.gui.dashboard.DashboardController;
import dev.samosa.client.runtime.ScriptEngine;
import dev.samosa.client.runtime.ScriptManager;
import dev.samosa.client.gfx.command.CommandEncoder;
import dev.samosa.client.gfx.device.RenderDevice;
import dev.samosa.client.gfx.opengl.OpenGlDevice;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourceType;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SamosaClient implements ModInitializer, SimpleSynchronousResourceReloadListener {
    public static final String ID;
    public static SamosaClient instance;
    public static ModuleManager ModuleManager;
    public static FriendManager friendManager;
    public static ScreenManager screenManager;
    public static ModuleConfig ModuleConfig;
    public static HandlerManager handlerManager;
    public static ChunkScanManager ChunkScanManager;

    
    public static volatile boolean eventsDisabled;

    public static long frameNumber;
    public static WorldRenderContext worldRenderer;
    public static ChunkController ChunkController;
    public static ParticleManager particleManager;
    public static RenderDevice renderDevice;
    public static CommandEncoder commandEncoder;
    public static UiRenderer uiRenderer;
    public static RenderBackendManager externalRenderer;
    public static boolean externalRendererActive;
    public static ScriptEngine scriptEngine;
    public static ScriptManager scriptManager;
    public static final Logger LOGGER;

    static {
        ID = "samosa";
        LOGGER = LoggerFactory.getLogger("samosa");
    }

    
    @Override
    public void onInitialize() {
        instance = this;
        ResourceManagerHelper.get(ResourceType.CLIENT_RESOURCES).registerReloadListener(this);
        EventBus.register(this);
        EventBus.register(DashboardController.INSTANCE);
    }

    
    @Subscribe
    public void onFrameStart(FrameStartEvent event) {
        initializeReferencedClass(RenderDevice.class);
        if (renderDevice != null) {
            frameNumber++;
            renderDevice.beginFrame();
            commandEncoder = renderDevice.commandEncoder();
        }
    }

    
    public static boolean ensureRenderResources() {
        initializeReferencedClass(UiRenderer.class);
        initializeReferencedClass(RenderDevice.class);
        if (renderDevice == null) {
            renderDevice = createDefaultRenderDevice();
        }
        if (renderDevice == null) {
            return false;
        }
        if (uiRenderer == null) {
            uiRenderer = new UiRenderer(renderDevice);
            worldRenderer = new WorldRenderContext(renderDevice);
            DashboardController.INSTANCE.initialize(renderDevice);
            HudRenderer.INSTANCE.initialize(renderDevice);
            EventBus.register(HudRenderer.INSTANCE);
        }
        return uiRenderer != null;
    }

    
    private static RenderDevice createDefaultRenderDevice() {
        RendererPlatformBridge platform = new RendererPlatformBridge();
        return new OpenGlDevice(new GlFramebufferBridge(), platform, OpenGlDevice.queryCapabilities(false));
    }

    
    @Override
    public void reload(ResourceManager resources) {
        boolean firstInitialization = uiRenderer == null;
        ensureRenderResources();
        if (!firstInitialization) {
            return;
        }
        initializeReferencedClass(ParticleManager.class);
        if (particleManager == null) {
            return;
        }
        initializeReferencedClass(ModuleManager.class);
        if (ModuleManager == null) {
            return;
        }
        initializeReferencedClass(ModuleConfig.class);
        if (ModuleConfig == null || !ModuleConfig.loading) {
            return;
        }
        particleManager.initialize();
        ModuleConfig.load("_autosave");
        ModuleConfig.loading = false;
    }

    
    @Override
    public Identifier getFabricId() {
        return Identifier.of("samosa", "samosa");
    }

    
    public static void setExternalRendererEnabled(boolean enabled) {
        initializeReferencedClass(RenderBackendManager.class);
        if (enabled) {
            if (externalRenderer == null) {
                try {
                    externalRenderer = new RenderBackendManager();
                } catch (Throwable failure) {
                    LOGGER.error("Stream proof overlay unavailable; stream proof disabled", failure);
                }
            }
        } else if (externalRenderer != null) {
            externalRenderer.close();
            externalRenderer = null;
            initializeReferencedClass(UiRenderer.class);
            uiRenderer.clearFrameQueues();
        }
        externalRendererActive = enabled && externalRenderer != null;
    }

    
    private static void initializeReferencedClass(Class<?> type) {
        try {
            Class.forName(type.getName(), true, type.getClassLoader());
        } catch (ClassNotFoundException failure) {
            throw new IllegalStateException("Resolved class initialization failed", failure);
        }
    }
}
