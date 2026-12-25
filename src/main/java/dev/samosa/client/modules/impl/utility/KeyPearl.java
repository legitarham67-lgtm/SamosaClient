package dev.samosa.client.modules.impl.utility;

import dev.samosa.client.event.Subscribe;
import dev.samosa.client.event.input.HandleInputEvent;
import dev.samosa.client.event.input.SelectedSlotEvent;
import dev.samosa.client.modules.Module;
import dev.samosa.client.handlers.DeferredActionQueue;
import dev.samosa.client.handlers.rotation.RotationPriority;
import dev.samosa.client.keyboard.InputKey;
import dev.samosa.client.mixin.accessor.KeyBindingAccessor;
import dev.samosa.client.mixin.accessor.MinecraftClientAccessor;
import dev.samosa.client.settings.BooleanSetting;
import dev.samosa.client.settings.FloatRangeSetting;
import dev.samosa.client.settings.KeybindSetting;
import dev.samosa.client.utils.CooldownTimer;
import dev.samosa.client.utils.Rotation;
import dev.samosa.client.utils.items.InventoryItems;
import dev.samosa.client.utils.targeting.CrosshairHits;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.util.InputUtil;
import net.minecraft.item.EnderPearlItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public class KeyPearl extends Module {
    private static BooleanSetting swapBack;
    private static FloatRangeSetting swapDelay;
    private static FloatRangeSetting throwDelay;
    private static KeybindSetting activateKey;
    private static BooleanSetting syncToClient;
    int pearlSlot;
    int slotBeforeThrow;
    int lastPreviousSlot;
    private CooldownTimer phaseTimer;
    private boolean throwInProgress;
    private boolean pearlThrown;
    private boolean activateWasPressed;
    private int sampledThrowDelay;
    private int sampledSwapDelay;

    public KeyPearl() {
        super(new dev.samosa.client.modules.ModuleInfo(dev.samosa.client.init.CatalogText.literal("Key  Parl"), dev.samosa.client.init.CatalogText.literal("Quick pearl throw"), dev.samosa.client.modules.ModuleCategory.UTILITY));
    }

    @Override
    public void postInitialize() {
        pearlSlot = -1;
        slotBeforeThrow = -1;
        lastPreviousSlot = -1;
        phaseTimer = new CooldownTimer();
        throwInProgress = false;
        pearlThrown = false;
        activateWasPressed = false;
        sampledThrowDelay = 0;
        sampledSwapDelay = 0;
        swapDelay.setVisibilityPredicate(ignored -> swapBack.getValue());
        swapDelay.tooltip("Timing");
        throwDelay.tooltip("Timing");
    }

    @Subscribe
    public void onSelectedSlot(SelectedSlotEvent event) {
        if (isOutsideWorld()) {
            return;
        }
        if (!throwInProgress) {
            lastPreviousSlot = event.getPreviousSlot();
        }
    }

    @Subscribe
    public void beforeInput(HandleInputEvent.Pre event) {
        if (isOutsideWorld()) {
            return;
        }
        try {
            Class.forName(Screen.class.getName(), true, Screen.class.getClassLoader());
        } catch (ClassNotFoundException failure) {
            throw new IllegalStateException("Resolved class initialization failed", failure);
        }
        if (MinecraftClient.getInstance().currentScreen != null) {
            return;
        }
        boolean pressed = activateKey.getKey().isPressed();
        if (pressed && !activateWasPressed) {
            slotBeforeThrow = client.player.getInventory().getSelectedSlot();
            pearlSlot = InventoryItems.findStackInHotbar(stack -> stack.getItem() instanceof EnderPearlItem);
            throwInProgress = false;
            pearlThrown = false;
            sampledThrowDelay = sampleDelay(throwDelay);
            phaseTimer.reset();
            if (pearlSlot != -1) {
                InputKey key = activateKey.getKey();
                if (!key.isMouse() && client.options != null) {
                    for (int slot = 0; slot < 9; slot++) {
                        KeyBindingAccessor binding = (KeyBindingAccessor) client.options.hotbarKeys[slot];
                        InputUtil.Key boundKey = binding.getBoundKey();
                        if (boundKey != null && key.matches(boundKey.getCode())) {
                            binding.setTimesPressed(0);
                            break;
                        }
                    }
                }
                if (!client.player.getItemCooldownManager().isCoolingDown(createPearlIcon())) {
                    throwInProgress = true;
                    if (swapBack.getValue()) {
                        if (!DeferredActionQueue.ensureSelected(this, pearlSlot, -1, true, null)) {
                            throwInProgress = false;
                            return;
                        }
                    } else {
                        InventoryItems.selectHotbarSlot(pearlSlot);
                    }
                }
            }
        }
        if (throwInProgress && !pearlThrown && phaseTimer.hasElapsedTicks(sampledThrowDelay)) {
            Runnable throwAction = KeyPearl::throwSelectedPearl;
            if (syncToClient.getValue()) {
                Rotation rotation = rotations().snapshot().playerRotation();
                rotations().override(this, RotationPriority.CRITICAL, rotation).ifPresentOrElse(scope -> {
                    try (scope) {
                        throwAction.run();
                    }
                }, throwAction::run);
            } else {
                throwAction.run();
            }
            pearlThrown = true;
            sampledSwapDelay = sampleDelay(swapDelay);
            phaseTimer.reset();
        }
        if (pearlThrown && swapBack.getValue() && phaseTimer.hasElapsedTicks(sampledSwapDelay)) {
            DeferredActionQueue.finish(this);
            throwInProgress = false;
            pearlThrown = false;
        }
        activateWasPressed = pressed;
    }

    private static int sampleDelay(FloatRangeSetting setting) {
        return Math.max(0, Math.round(setting.sampleGaussian()));
    }

    private ItemStack createPearlIcon() {
        return new ItemStack(Items.ENDER_PEARL);
    }

    private static void throwSelectedPearl() {
        CrosshairHits.withItemUseHit(KeyPearl::useSelectedItem);
    }

    private static void useSelectedItem() {
        try {
            Class.forName(MinecraftClient.class.getName(), true, MinecraftClient.class.getClassLoader());
        } catch (ClassNotFoundException failure) {
            throw new IllegalStateException("Resolved class initialization failed", failure);
        }
        ((MinecraftClientAccessor) (Object) client).invokeDoItemUse();
    }

    @Override
    public void onDisable() {
        DeferredActionQueue.finish(this);
        super.onDisable();
    }

    
    public static void appendBootstrapSettings(KeyPearl Module) {
        dev.samosa.client.init.CatalogSettings.append(Module, KeyPearl.swapBack);
        dev.samosa.client.init.CatalogSettings.append(Module, KeyPearl.swapDelay);
        dev.samosa.client.init.CatalogSettings.append(Module, KeyPearl.throwDelay);
        dev.samosa.client.init.CatalogSettings.append(Module, KeyPearl.activateKey);
        dev.samosa.client.init.CatalogSettings.append(Module, KeyPearl.syncToClient);
    }

    
    public static void assignBootstrapSettings(KeyPearl Module, dev.samosa.client.settings.BooleanSetting preparedSyncToClient, dev.samosa.client.settings.FloatRangeSetting preparedThrowDelay, dev.samosa.client.settings.KeybindSetting preparedActivateKey, dev.samosa.client.settings.BooleanSetting preparedSwapBack, dev.samosa.client.settings.FloatRangeSetting preparedSwapDelay) {
        KeyPearl.syncToClient = preparedSyncToClient;
        KeyPearl.throwDelay = preparedThrowDelay;
        KeyPearl.activateKey = preparedActivateKey;
        KeyPearl.swapBack = preparedSwapBack;
        KeyPearl.swapDelay = preparedSwapDelay;
    }
}
