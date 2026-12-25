package dev.samosa.client.init;

import dev.samosa.client.init.CatalogText;
import dev.samosa.client.settings.*;

public final class FeatureDefaults {
    private FeatureDefaults() {}

    public static void initialize(dev.samosa.client.modules.impl.combat.AimAssist Module) {

        dev.samosa.client.settings.ChoiceSetting preparedFovMode = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("FOV Mode"), CatalogText.literal("Single"), new java.lang.CharSequence[] {CatalogText.literal("Single"), CatalogText.literal("Split")});
        dev.samosa.client.settings.FloatSetting preparedRange = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Range"), 6.0f, 1.0f, 50.0f, 0.1f, CatalogText.literal(" blocks"));
        dev.samosa.client.settings.FloatSetting preparedPitchFOV = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Pitch FOV"), 90.0f, 0.0f, 180.0f, 1.0f, CatalogText.literal(" deg"));
        dev.samosa.client.settings.ItemListSetting preparedItemWhitelist = new dev.samosa.client.settings.ItemListSetting(CatalogText.literal("Item Whitelist"));
        dev.samosa.client.settings.BooleanSetting preparedRandom = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Random"), false);
        dev.samosa.client.settings.BooleanSetting preparedSilentRotations = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Silent Rotations"), false);
        dev.samosa.client.settings.FloatSetting preparedMultipoint = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Multipoint"), 50.0f, 0.0f, 100.0f, 1.0f, CatalogText.literal("%"));
        dev.samosa.client.settings.BooleanSetting preparedOnClick = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("On Click"), false);
        dev.samosa.client.settings.ChoiceSetting preparedTargetPriority = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Target Priority"), CatalogText.literal("Nearest"), new java.lang.CharSequence[] {CatalogText.literal("Nearest"), CatalogText.literal("FOV"), CatalogText.literal("HurtTick")});
        dev.samosa.client.settings.BooleanSetting preparedThroughWalls = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Through Walls"), false);
        dev.samosa.client.settings.FloatSetting preparedVerticalSpeed = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Vertical Speed"), 2.0f, 0.0f, 10.0f, 0.1f);
        dev.samosa.client.settings.HotbarSlotsSetting preparedHotbarWhitelist = new dev.samosa.client.settings.HotbarSlotsSetting(CatalogText.literal("Hotbar Whitelist"));
        dev.samosa.client.settings.FloatSetting preparedHorizontalSpeed = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Horizontal Speed"), 5.0f, 0.0f, 10.0f, 0.1f);
        dev.samosa.client.settings.ChoiceSetting preparedAimMath = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Aim Math"), CatalogText.literal("Smooth"), new java.lang.CharSequence[] {CatalogText.literal("Smooth"), CatalogText.literal("Natural"), CatalogText.literal("Blatant")});
        dev.samosa.client.settings.ChoiceSetting preparedAimVector = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Aim Vector"), CatalogText.literal("Straight"), new java.lang.CharSequence[] {CatalogText.literal("Straight"), CatalogText.literal("Closest")});
        dev.samosa.client.settings.FloatSetting preparedFov = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("FOV"), 90.0f, 0.0f, 360.0f, 1.0f, CatalogText.literal(" deg"));
        dev.samosa.client.settings.FloatSetting preparedYawFOV = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Yaw FOV"), 90.0f, 0.0f, 360.0f, 1.0f, CatalogText.literal(" deg"));

        dev.samosa.client.modules.impl.combat.AimAssist.assignBootstrapSettings(Module, preparedFovMode, preparedRange, preparedPitchFOV, preparedItemWhitelist, preparedRandom, preparedSilentRotations, preparedMultipoint, preparedOnClick, preparedTargetPriority, preparedThroughWalls, preparedVerticalSpeed, preparedHotbarWhitelist, preparedHorizontalSpeed, preparedAimMath, preparedAimVector, preparedFov, preparedYawFOV);

        Module.settings.clear();
        dev.samosa.client.modules.impl.combat.AimAssist.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.AimVisualizer Module) {

        dev.samosa.client.settings.FloatSetting preparedSize = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Size"), 0.15f, 0.05f, 0.5f, 0.01f, CatalogText.literal(" blocks"));
        dev.samosa.client.settings.ColorSetting preparedServerColor = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Server Color"), 255, 0, 0, 200);
        dev.samosa.client.settings.ColorSetting preparedClientColor = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Client Color"), 0, 0, 255, 200);

        dev.samosa.client.modules.impl.render.AimVisualizer.assignBootstrapSettings(Module, preparedSize, preparedServerColor, preparedClientColor);

        Module.settings.clear();
        dev.samosa.client.modules.impl.render.AimVisualizer.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.Ambience Module) {

        dev.samosa.client.settings.ColorSetting preparedGradientColor = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Gradient color"), dev.samosa.client.ui.ColorTheme.bootstrapSecondaryColor(), false);
        dev.samosa.client.settings.ColorSetting preparedFogColorColor = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Fog color"), dev.samosa.client.ui.ColorTheme.bootstrapPrimaryColor(), false);
        dev.samosa.client.settings.IntSetting preparedTime = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Time"), 18000, 0, 24000, CatalogText.literal(" ticks"));
        dev.samosa.client.settings.BooleanSetting preparedFogColorBoolean = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Fog color"), false);
        dev.samosa.client.settings.BooleanSetting preparedGradient = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Gradient"), true);
        dev.samosa.client.settings.ChoiceSetting preparedWeather = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Weather"), CatalogText.literal("Clear"), new java.lang.CharSequence[] {CatalogText.literal("Clear"), CatalogText.literal("Rain"), CatalogText.literal("Thunder")});
        dev.samosa.client.settings.IntSetting preparedFogDistance = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Fog distance"), 16, 0, 48, CatalogText.literal(" chunks"));
        dev.samosa.client.settings.BooleanSetting preparedCustomTime = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Custom time"), false);
        dev.samosa.client.settings.BooleanSetting preparedModifyWeather = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Modify weather"), false);

        dev.samosa.client.modules.impl.render.Ambience.assignBootstrapSettings(Module, preparedGradientColor, preparedFogColorColor, preparedTime, preparedFogColorBoolean, preparedGradient, preparedWeather, preparedFogDistance, preparedCustomTime, preparedModifyWeather);

        Module.settings.clear();
        dev.samosa.client.modules.impl.render.Ambience.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.utility.AntiTrap Module) {

        dev.samosa.client.settings.BooleanSetting preparedSigns = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Signs"), true);
        dev.samosa.client.settings.BooleanSetting preparedHangingSigns = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Hanging Signs"), true);
        dev.samosa.client.settings.BooleanSetting preparedGlowFrames = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Glow Frames"), true);
        dev.samosa.client.settings.BooleanSetting preparedPaintings = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Paintings"), true);
        dev.samosa.client.settings.BooleanSetting preparedChestMinecarts = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Chest Minecarts"), true);
        dev.samosa.client.settings.BooleanSetting preparedArmorStands = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Armor Stands"), true);
        dev.samosa.client.settings.BooleanSetting preparedNoInteract = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("No Interact"), true);
        dev.samosa.client.settings.BooleanSetting preparedItemFrames = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Item Frames"), true);

        dev.samosa.client.modules.impl.utility.AntiTrap.assignBootstrapSettings(Module, preparedSigns, preparedHangingSigns, preparedGlowFrames, preparedPaintings, preparedChestMinecarts, preparedArmorStands, preparedNoInteract, preparedItemFrames);

        Module.settings.clear();
        dev.samosa.client.modules.impl.utility.AntiTrap.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.ArmorStatus Module) {

        Module.settings.clear();
        dev.samosa.client.modules.hud.HudElement.appendBootstrapSettings(Module);
        dev.samosa.client.modules.HudModule.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.ArrayList Module) {

        dev.samosa.client.settings.ChoiceSetting preparedVisibilityFilter = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Visibility filter"), CatalogText.literal("Blacklist"), new java.lang.CharSequence[] {CatalogText.literal("Blacklist"), CatalogText.literal("Whitelist")});
        dev.samosa.client.settings.BooleanSetting preparedLowercase = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Lowercase"), false);
        dev.samosa.client.settings.BooleanSetting preparedSuffixEnabled = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Suffix Enabled"), true);

        dev.samosa.client.modules.impl.render.ArrayList.assignBootstrapSettings(Module, preparedVisibilityFilter, preparedLowercase, preparedSuffixEnabled);

        Module.settings.clear();
        dev.samosa.client.modules.impl.render.ArrayList.appendBootstrapSettings(Module);
        dev.samosa.client.modules.hud.HudElement.appendBootstrapSettings(Module);
        dev.samosa.client.modules.HudModule.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.world.AttributeMine Module) {

        Module.settings.clear();
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.combat.AutoAnchor Module) {

        dev.samosa.client.settings.FloatSetting preparedMinDamage = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Min Damage"), 6.0f, 0.0f, 20.0f, 0.5f, CatalogText.literal(" dmg"));
        dev.samosa.client.settings.BooleanSetting preparedCanPlaceLegit = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Can Place Legit"), true);
        dev.samosa.client.settings.FloatRangeSetting preparedSafeBlockDelay = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Safe block delay"), 0.0f, 1.0f, 0.0f, 10.0f, 1.0f, CatalogText.literal(" ticks"));
        dev.samosa.client.settings.ColorSetting preparedOutlineColor = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Outline Color"), java.awt.Color.WHITE.getRGB(), true);
        dev.samosa.client.settings.IntSetting preparedSafetyTimeout = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Safety Timeout"), 200, 0, 1000, CatalogText.literal(" ms"));
        dev.samosa.client.settings.ChoiceSetting preparedMode = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Mode"), dev.samosa.client.modules.impl.combat.AutoAnchor.bootstrapModeOption(), new java.lang.CharSequence[] {dev.samosa.client.modules.impl.combat.AutoAnchor.bootstrapModeOption2(), dev.samosa.client.modules.impl.combat.AutoAnchor.bootstrapModeOption()});
        dev.samosa.client.settings.BooleanSetting preparedGlowstoneStart = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Glowstone Start"), false);
        dev.samosa.client.settings.FloatRangeSetting preparedChargeDelay = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Charge Delay"), 1.0f, 1.0f, 0.0f, 20.0f, 1.0f, CatalogText.literal(" ticks"));
        dev.samosa.client.settings.BooleanSetting preparedRenderPosition = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Render Position"), true);
        dev.samosa.client.settings.BooleanSetting preparedSafeAnchor = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Safe Anchor"), false);
        dev.samosa.client.settings.IntSetting preparedExplodeSlot = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Explode Slot"), 1, 1, 9);
        dev.samosa.client.settings.BooleanSetting preparedRepeat = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Repeat"), true);
        dev.samosa.client.settings.ChoiceSetting preparedStyle = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Style"), dev.samosa.client.modules.impl.combat.AutoAnchor.bootstrapStyleOption(), new java.lang.CharSequence[] {dev.samosa.client.modules.impl.combat.AutoAnchor.bootstrapStyleOption(), dev.samosa.client.modules.impl.combat.AutoAnchor.bootstrapStyleOption2()});
        dev.samosa.client.settings.FloatRangeSetting preparedCharges = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Charges"), 1.0f, 1.0f, 1.0f, 4.0f, 1.0f, CatalogText.literal(" charges"));
        dev.samosa.client.settings.FloatRangeSetting preparedExplodeDelay = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Explode Delay"), 1.0f, 1.0f, 0.0f, 20.0f, 1.0f, CatalogText.literal(" ticks"));
        dev.samosa.client.settings.BooleanSetting preparedAutoAim = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Auto Aim"), true);
        dev.samosa.client.settings.FloatSetting preparedRotationSpeed = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Rotation Speed"), 6.0f, 1.0f, 10.0f, 0.1f);
        dev.samosa.client.settings.ColorSetting preparedFillColor = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Fill Color"), dev.samosa.client.ui.ColorTheme.bootstrapForegroundColor().getRGB(), true);
        dev.samosa.client.settings.KeybindSetting preparedActivateKey = new dev.samosa.client.settings.KeybindSetting(CatalogText.literal("Activate Key"), dev.samosa.client.keyboard.InputKey.NONE);
        dev.samosa.client.settings.BooleanSetting preparedSilentAim = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Silent Aim"), false);

        dev.samosa.client.modules.impl.combat.AutoAnchor.assignBootstrapSettings(Module, preparedMinDamage, preparedCanPlaceLegit, preparedSafeBlockDelay, preparedOutlineColor, preparedSafetyTimeout, preparedMode, preparedGlowstoneStart, preparedChargeDelay, preparedRenderPosition, preparedSafeAnchor, preparedExplodeSlot, preparedRepeat, preparedStyle, preparedCharges, preparedExplodeDelay, preparedAutoAim, preparedRotationSpeed, preparedFillColor, preparedActivateKey, preparedSilentAim);

        Module.settings.clear();
        dev.samosa.client.modules.impl.combat.AutoAnchor.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.combat.AutoCart Module) {

        dev.samosa.client.settings.ItemListSetting preparedReturnItems = new dev.samosa.client.settings.ItemListSetting(CatalogText.literal("Return Items"));
        dev.samosa.client.settings.ChoiceSetting preparedReturnTo = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Return To"), dev.samosa.client.modules.impl.combat.AutoCart.bootstrapReturnToOption3(), new java.lang.CharSequence[] {dev.samosa.client.modules.impl.combat.AutoCart.bootstrapReturnToOption3(), dev.samosa.client.modules.impl.combat.AutoCart.bootstrapReturnToOption2(), dev.samosa.client.modules.impl.combat.AutoCart.bootstrapReturnToOption()});
        dev.samosa.client.settings.BooleanSetting preparedSilentRotations = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Silent Rotations"), true);
        dev.samosa.client.settings.BooleanSetting preparedFreshArrowsOnly = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Fresh Arrows Only"), true);
        dev.samosa.client.settings.HotbarSlotsSetting preparedReturnSlots = new dev.samosa.client.settings.HotbarSlotsSetting(CatalogText.literal("Return Slots"));
        dev.samosa.client.settings.MultiChoiceSetting preparedPlace = new dev.samosa.client.settings.MultiChoiceSetting(CatalogText.literal("Place"), new java.lang.CharSequence[] {dev.samosa.client.modules.impl.combat.AutoCart.bootstrapPlaceOption(), dev.samosa.client.modules.impl.combat.AutoCart.bootstrapPlaceOption2(), dev.samosa.client.modules.impl.combat.AutoCart.bootstrapPlaceOption3()});

        dev.samosa.client.modules.impl.combat.AutoCart.assignBootstrapSettings(Module, preparedReturnItems, preparedReturnTo, preparedSilentRotations, preparedFreshArrowsOnly, preparedReturnSlots, preparedPlace);

        Module.settings.clear();
        dev.samosa.client.modules.impl.combat.AutoCart.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.combat.AutoClicker Module) {

        dev.samosa.client.settings.HotbarSlotsSetting preparedHotbarWhitelist = new dev.samosa.client.settings.HotbarSlotsSetting(CatalogText.literal("Hotbar Whitelist"));
        dev.samosa.client.settings.BooleanSetting preparedBreakBlocks = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Break Blocks"), false);
        dev.samosa.client.settings.ItemListSetting preparedItemWhitelist = new dev.samosa.client.settings.ItemListSetting(CatalogText.literal("Item Whitelist"));
        dev.samosa.client.settings.BooleanSetting preparedRequireClick = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Require Click"), true);
        dev.samosa.client.settings.FloatRangeSetting preparedCps = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("CPS"), 9.0f, 13.0f, 1.0f, 20.0f, 0.5f);
        dev.samosa.client.settings.ChoiceSetting preparedRandomization = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Randomization"), dev.samosa.client.modules.impl.combat.AutoClicker.bootstrapRandomizationOption(), new java.lang.CharSequence[] {dev.samosa.client.modules.impl.combat.AutoClicker.bootstrapRandomizationOption2(), dev.samosa.client.modules.impl.combat.AutoClicker.bootstrapRandomizationOption()});

        dev.samosa.client.modules.impl.combat.AutoClicker.assignBootstrapSettings(Module, preparedHotbarWhitelist, preparedBreakBlocks, preparedItemWhitelist, preparedRequireClick, preparedCps, preparedRandomization);

        Module.settings.clear();
        dev.samosa.client.modules.impl.combat.AutoClicker.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.combat.AutoCrystal Module) {

        dev.samosa.client.settings.FloatRangeSetting preparedPlaceDelay = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Place Delay"), 1.0f, 1.0f, 0.0f, 20.0f, 1.0f, CatalogText.literal(" ticks"));
        dev.samosa.client.settings.FloatRangeSetting preparedPlaceObsidianDelay = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Place Obsidian Delay"), 1.0f, 1.0f, 0.0f, 10.0f, 1.0f, CatalogText.literal(" ticks"));
        dev.samosa.client.settings.BooleanSetting preparedSwitchBack = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Switch Back"), true);
        dev.samosa.client.settings.BooleanSetting preparedFakePunch = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Fake Punch"), false);
        dev.samosa.client.settings.FloatRangeSetting preparedBreakDelay = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Break Delay"), 1.0f, 1.0f, 0.0f, 20.0f, 1.0f, CatalogText.literal(" ticks"));
        dev.samosa.client.settings.FloatRangeSetting preparedSwitchDelay = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Switch Delay"), 1.0f, 1.0f, 0.0f, 10.0f, 1.0f, CatalogText.literal(" ticks"));
        dev.samosa.client.settings.BooleanSetting preparedPlaceObsidian = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Place Obsidian"), false);
        dev.samosa.client.settings.HotbarSlotsSetting preparedHotbarWhitelist = new dev.samosa.client.settings.HotbarSlotsSetting(CatalogText.literal("Hotbar Whitelist"));
        dev.samosa.client.settings.ItemListSetting preparedItemWhitelist = new dev.samosa.client.settings.ItemListSetting(CatalogText.literal("Item Whitelist"));
        dev.samosa.client.settings.HotbarSlotsSetting preparedReturnSlots = new dev.samosa.client.settings.HotbarSlotsSetting(CatalogText.literal("Return Slots"));
        dev.samosa.client.settings.IntSetting preparedFailChance = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Fail Chance"), 0, 0, 100, CatalogText.literal("%"));
        dev.samosa.client.settings.ChoiceSetting preparedReturnTo = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Return To"), dev.samosa.client.modules.impl.combat.AutoCrystal.bootstrapReturnToOption3(), new java.lang.CharSequence[] {dev.samosa.client.modules.impl.combat.AutoCrystal.bootstrapReturnToOption3(), dev.samosa.client.modules.impl.combat.AutoCrystal.bootstrapReturnToOption(), dev.samosa.client.modules.impl.combat.AutoCrystal.bootstrapReturnToOption2()});
        dev.samosa.client.settings.KeybindSetting preparedActivateKey = new dev.samosa.client.settings.KeybindSetting(CatalogText.literal("Activate Key"), dev.samosa.client.keyboard.InputKey.MOUSE_RIGHT);
        dev.samosa.client.settings.ItemListSetting preparedReturnItems = new dev.samosa.client.settings.ItemListSetting(CatalogText.literal("Return Items"));
        dev.samosa.client.settings.BooleanSetting preparedStopOnKill = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Stop on kill"), false);

        dev.samosa.client.modules.impl.combat.AutoCrystal.assignBootstrapSettings(Module, preparedPlaceDelay, preparedPlaceObsidianDelay, preparedSwitchBack, preparedFakePunch, preparedBreakDelay, preparedSwitchDelay, preparedPlaceObsidian, preparedHotbarWhitelist, preparedItemWhitelist, preparedReturnSlots, preparedFailChance, preparedReturnTo, preparedActivateKey, preparedReturnItems, preparedStopOnKill);

        Module.settings.clear();
        dev.samosa.client.modules.impl.combat.AutoCrystal.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.combat.AutoMace Module) {

        dev.samosa.client.settings.FloatRangeSetting preparedCps = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("CPS"), 6.0f, 12.0f, 1.0f, 20.0f, 0.5f);
        dev.samosa.client.settings.BooleanSetting preparedWorkWithMaceSwap = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Work With Mace Swap"), false);
        dev.samosa.client.settings.FloatSetting preparedMultipoint = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Multipoint"), 50.0f, 0.0f, 100.0f, 1.0f, CatalogText.literal("%"));
        dev.samosa.client.settings.FloatSetting preparedPitchFOV = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Pitch FOV"), 90.0f, 0.0f, 180.0f, 1.0f, CatalogText.literal(" deg"));
        dev.samosa.client.settings.ChoiceSetting preparedTargetPriority = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Target Priority"), CatalogText.literal("Nearest"), new java.lang.CharSequence[] {CatalogText.literal("Nearest"), CatalogText.literal("FOV"), CatalogText.literal("HurtTick")});
        dev.samosa.client.settings.FloatSetting preparedRange = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Range"), 6.0f, 1.0f, 50.0f, 0.1f, CatalogText.literal(" blocks"));
        dev.samosa.client.settings.BooleanSetting preparedReEquipElytra = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Re-Equip Elytra"), false);
        dev.samosa.client.settings.BooleanSetting preparedSilentRotations = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Silent Rotations"), false);
        dev.samosa.client.settings.FloatSetting preparedFallDistance = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Fall Distance"), 1.5f, 0.5f, 9.0f, 0.1f, CatalogText.literal(" blocks"));
        dev.samosa.client.settings.BooleanSetting preparedAutomaticallyUnequipElytra = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Automatically Unequip Elytra"), false);
        dev.samosa.client.settings.BooleanSetting preparedAutoAim = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Auto Aim"), false);
        dev.samosa.client.settings.BooleanSetting preparedRandom = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Random"), false);
        dev.samosa.client.settings.FloatSetting preparedVerticalSpeed = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Vertical Speed"), 2.0f, 0.0f, 10.0f, 0.1f);
        dev.samosa.client.settings.BooleanSetting preparedThroughWalls = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Through Walls"), false);
        dev.samosa.client.settings.FloatSetting preparedYawFOV = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Yaw FOV"), 90.0f, 0.0f, 360.0f, 1.0f, CatalogText.literal(" deg"));
        dev.samosa.client.settings.ChoiceSetting preparedUnequipTiming = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Unequip Timing"), CatalogText.literal("Late"), new java.lang.CharSequence[] {CatalogText.literal("Normal"), CatalogText.literal("Late")});
        dev.samosa.client.settings.FloatSetting preparedHorizontalSpeed = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Horizontal Speed"), 2.0f, 0.0f, 10.0f, 0.1f);
        dev.samosa.client.settings.FloatSetting preparedLateWindow = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Late Window"), 6.0f, 5.0f, 12.0f, 1.0f, CatalogText.literal(" ticks"));
        dev.samosa.client.settings.ChoiceSetting preparedAimMath = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Aim Math"), CatalogText.literal("Smooth"), new java.lang.CharSequence[] {CatalogText.literal("Smooth"), CatalogText.literal("Natural"), CatalogText.literal("Blatant")});
        dev.samosa.client.settings.ChoiceSetting preparedAimVector = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Aim Vector"), CatalogText.literal("Straight"), new java.lang.CharSequence[] {CatalogText.literal("Straight"), CatalogText.literal("Closest")});

        dev.samosa.client.modules.impl.combat.AutoMace.assignBootstrapSettings(Module, preparedCps, preparedWorkWithMaceSwap, preparedMultipoint, preparedPitchFOV, preparedTargetPriority, preparedRange, preparedReEquipElytra, preparedSilentRotations, preparedFallDistance, preparedAutomaticallyUnequipElytra, preparedAutoAim, preparedRandom, preparedVerticalSpeed, preparedThroughWalls, preparedYawFOV, preparedUnequipTiming, preparedHorizontalSpeed, preparedLateWindow, preparedAimMath, preparedAimVector);

        Module.settings.clear();
        dev.samosa.client.modules.impl.combat.AutoMace.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.world.AutoTool Module) {

        dev.samosa.client.settings.BooleanSetting preparedRequireClick = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Require click"), true);
        dev.samosa.client.settings.BooleanSetting preparedSwitchBack = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Switch back"), true);
        dev.samosa.client.settings.BooleanSetting preparedRequireShift = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Require shift"), true);

        dev.samosa.client.modules.impl.world.AutoTool.assignBootstrapSettings(Module, preparedRequireClick, preparedSwitchBack, preparedRequireShift);

        Module.settings.clear();
        dev.samosa.client.modules.impl.world.AutoTool.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.utility.AutoTotem Module) {

        dev.samosa.client.settings.BooleanSetting preparedHealthSwap = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Health Swap"), false);
        dev.samosa.client.settings.ChoiceSetting preparedRestoreItem = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Restore Item"), dev.samosa.client.modules.impl.utility.AutoTotem.bootstrapRestoreItemOption(), new java.lang.CharSequence[] {dev.samosa.client.modules.impl.utility.AutoTotem.bootstrapRestoreItemOption(), dev.samosa.client.modules.impl.utility.AutoTotem.bootstrapRestoreItemOption2()});
        dev.samosa.client.settings.IntSetting preparedSlotToRefillTotem = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Slot to Refill Totem"), 9, 1, 9);
        dev.samosa.client.settings.IntSetting preparedRestoreAbove = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Restore Above"), 12, 1, 20, CatalogText.literal(" hp"));
        dev.samosa.client.settings.IntSetting preparedEquipBelow = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Equip Below"), 8, 1, 19, CatalogText.literal(" hp"));
        dev.samosa.client.settings.BooleanSetting preparedRefillHotbar = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Refill Hotbar"), false);

        dev.samosa.client.modules.impl.utility.AutoTotem.assignBootstrapSettings(Module, preparedHealthSwap, preparedRestoreItem, preparedSlotToRefillTotem, preparedRestoreAbove, preparedEquipBelow, preparedRefillHotbar);

        Module.settings.clear();
        dev.samosa.client.modules.impl.utility.AutoTotem.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.utility.AutoTrap Module) {

        dev.samosa.client.settings.BooleanSetting preparedSilentRotations = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Silent Rotations"), true);
        dev.samosa.client.settings.IntSetting preparedPlaceDelay = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Place Delay"), 1, 0, 4, CatalogText.literal(" ticks"));
        dev.samosa.client.settings.BooleanSetting preparedOnlyStationary = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Only Stationary"), true);
        dev.samosa.client.settings.ChoiceSetting preparedMode = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Mode"), dev.samosa.client.modules.impl.utility.AutoTrap.bootstrapModeOption2(), new java.lang.CharSequence[] {dev.samosa.client.modules.impl.utility.AutoTrap.bootstrapModeOption2(), dev.samosa.client.modules.impl.utility.AutoTrap.bootstrapModeOption()});

        dev.samosa.client.modules.impl.utility.AutoTrap.assignBootstrapSettings(Module, preparedSilentRotations, preparedPlaceDelay, preparedOnlyStationary, preparedMode);

        Module.settings.clear();
        dev.samosa.client.modules.impl.utility.AutoTrap.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.movement.AutoWalk Module) {

        Module.settings.clear();
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.combat.Backtrack Module) {

        dev.samosa.client.settings.HotbarSlotsSetting preparedHotbarWhitelist = new dev.samosa.client.settings.HotbarSlotsSetting(CatalogText.literal("Hotbar Whitelist"));
        dev.samosa.client.settings.ColorSetting preparedOutlineColor = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Outline Color"), java.awt.Color.WHITE.getRGB(), true);
        dev.samosa.client.settings.IntSetting preparedMaximumHurtTime = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Maximum Hurt Time"), 10, 0, 10, CatalogText.literal(" ticks"));
        dev.samosa.client.settings.FloatRangeSetting preparedHoldTime = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Hold Time"), 100.0f, 100.0f, 0.0f, 500.0f, 5.0f, CatalogText.literal(" ms"));
        dev.samosa.client.settings.ItemListSetting preparedItemWhitelist = new dev.samosa.client.settings.ItemListSetting(CatalogText.literal("Item Whitelist"));
        dev.samosa.client.settings.ColorSetting preparedFillColor = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Fill Color"), dev.samosa.client.ui.ColorTheme.bootstrapForegroundColor().getRGB(), true);

        dev.samosa.client.modules.impl.combat.Backtrack.assignBootstrapSettings(Module, preparedHotbarWhitelist, preparedOutlineColor, preparedMaximumHurtTime, preparedHoldTime, preparedItemWhitelist, preparedFillColor);

        Module.settings.clear();
        dev.samosa.client.modules.impl.combat.Backtrack.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.world.BlockBruteforcer Module) {

        dev.samosa.client.settings.IntSetting preparedRadius = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Radius"), 5, 1, 8, CatalogText.literal(" blocks"));
        dev.samosa.client.settings.IntSetting preparedUp = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Up"), 3, 0, 64, CatalogText.literal(" blocks"));
        dev.samosa.client.settings.IntSetting preparedDelay = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Delay"), 0, 0, 10, CatalogText.literal(" ticks"));
        dev.samosa.client.settings.IntSetting preparedDown = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Down"), 3, 0, 64, CatalogText.literal(" blocks"));
        dev.samosa.client.settings.IntSetting preparedBlocksPerTick = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Blocks Per Tick"), 4, 1, 5, CatalogText.literal(" blocks"));
        dev.samosa.client.settings.ChoiceSetting preparedMode = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Mode"), CatalogText.literal("Abort"), new java.lang.CharSequence[] {CatalogText.literal("Abort"), CatalogText.literal("Start")});
        dev.samosa.client.settings.BooleanSetting preparedFreezeMovement = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Freeze Movement"), true);

        dev.samosa.client.modules.impl.world.BlockBruteforcer.assignBootstrapSettings(Module, preparedRadius, preparedUp, preparedDelay, preparedDown, preparedBlocksPerTick, preparedMode, preparedFreezeMovement);

        Module.settings.clear();
        dev.samosa.client.modules.impl.world.BlockBruteforcer.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.Chams Module) {

        dev.samosa.client.settings.FloatSetting preparedSpeed = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Speed"), 0.5f, 0.0f, 3.0f, 0.1f, CatalogText.literal("x"));
        dev.samosa.client.settings.ColorSetting preparedColor1 = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Color 1"), dev.samosa.client.ui.ColorTheme.bootstrapPrimaryColor());
        dev.samosa.client.settings.BooleanSetting preparedRenderSelf = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Render Self"), false);
        dev.samosa.client.settings.FloatSetting preparedGradientScale = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Gradient Scale"), 1.0f, 0.25f, 4.0f, 0.25f, CatalogText.literal("x"));
        dev.samosa.client.settings.FloatSetting preparedGlowRadius = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Glow Radius"), 12.0f, 0.0f, 32.0f, 1.0f);
        dev.samosa.client.settings.FloatSetting preparedLineWidth = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Line Width"), 2.0f, 1.0f, 8.0f, 0.5f);
        dev.samosa.client.settings.ColorSetting preparedColor2 = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Color 2"), dev.samosa.client.ui.ColorTheme.bootstrapSecondaryColor());
        dev.samosa.client.settings.FloatSetting preparedOutlineOpacity = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Outline Opacity"), 1.0f, 0.0f, 1.0f, 0.05f);
        dev.samosa.client.settings.BooleanSetting preparedTeamColors = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Team Colors"), false);
        dev.samosa.client.settings.FloatSetting preparedFillOpacity = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Fill Opacity"), 0.25f, 0.0f, 1.0f, 0.05f);
        dev.samosa.client.settings.FloatSetting preparedGlowIntensity = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Glow Intensity"), 0.75f, 0.0f, 1.0f, 0.05f);

        dev.samosa.client.modules.impl.render.Chams.assignBootstrapSettings(Module, preparedSpeed, preparedColor1, preparedRenderSelf, preparedGradientScale, preparedGlowRadius, preparedLineWidth, preparedColor2, preparedOutlineOpacity, preparedTeamColors, preparedFillOpacity, preparedGlowIntensity);

        Module.settings.clear();
        dev.samosa.client.modules.impl.render.Chams.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.world.ChestStealer Module) {

        dev.samosa.client.settings.IntSetting preparedInitialDelay = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Initial Delay"), 150, 1, 1000, CatalogText.literal(" ms"));
        dev.samosa.client.settings.IntSetting preparedTakeDelay = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Take Delay"), 70, 1, 1000, CatalogText.literal(" ms"));
        dev.samosa.client.settings.IntSetting preparedCloseDelay = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Close Delay"), 50, 1, 1000, CatalogText.literal(" ms"));
        dev.samosa.client.settings.BooleanSetting preparedOnlyImportant = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Only Important"), false);

        dev.samosa.client.modules.impl.world.ChestStealer.initialDelay = preparedInitialDelay;
        dev.samosa.client.modules.impl.world.ChestStealer.takeDelay = preparedTakeDelay;
        dev.samosa.client.modules.impl.world.ChestStealer.closeDelay = preparedCloseDelay;
        dev.samosa.client.modules.impl.world.ChestStealer.onlyImportant = preparedOnlyImportant;

        Module.settings.clear();
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.world.ChestStealer.initialDelay);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.world.ChestStealer.takeDelay);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.world.ChestStealer.closeDelay);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.world.ChestStealer.onlyImportant);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.ChinaHat Module) {

        dev.samosa.client.settings.FloatSetting preparedHeight = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Height"), 0.31f, 0.1f, 0.8f, 0.01f, CatalogText.literal(" blocks"));
        dev.samosa.client.settings.ChoiceSetting preparedMode = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Mode"), CatalogText.literal("Rainbow"), new java.lang.CharSequence[] {CatalogText.literal("Static"), CatalogText.literal("Rainbow")});
        dev.samosa.client.settings.FloatSetting preparedSpinSpeed = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Spin Speed"), 0.25f, 0.0f, 2.0f, 0.05f);
        dev.samosa.client.settings.ColorSetting preparedColor = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Color"), 235, 160, 220, 185);
        dev.samosa.client.settings.BooleanSetting preparedOutline = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Outline"), false);
        dev.samosa.client.settings.FloatSetting preparedRadius = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Radius"), 0.55f, 0.3f, 1.2f, 0.05f, CatalogText.literal(" blocks"));
        dev.samosa.client.settings.FloatSetting preparedOpacity = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Opacity"), 0.9f, 0.0f, 1.0f, 0.05f);

        dev.samosa.client.modules.impl.render.ChinaHat.assignBootstrapSettings(Module, preparedHeight, preparedMode, preparedSpinSpeed, preparedColor, preparedOutline, preparedRadius, preparedOpacity);

        Module.settings.clear();
        dev.samosa.client.modules.impl.render.ChinaHat.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.internals.ClickGui Module) {

        dev.samosa.client.settings.FloatSetting preparedScrollSpeed = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Scroll Speed"), 50.0f, 1.0f, 50.0f, 1.0f);
        dev.samosa.client.settings.BooleanSetting preparedStreamProof = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Stream proof"), false);

        dev.samosa.client.modules.internals.ClickGui.scrollSpeed = preparedScrollSpeed;
        dev.samosa.client.modules.internals.ClickGui.streamProof = preparedStreamProof;

        Module.settings.clear();
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.internals.ClickGui.scrollSpeed);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.internals.ClickGui.streamProof);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.Coordinates Module) {

        Module.settings.clear();
        dev.samosa.client.modules.hud.HudElement.appendBootstrapSettings(Module);
        dev.samosa.client.modules.HudModule.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.combat.Criticals Module) {

        dev.samosa.client.settings.ChoiceSetting preparedMode = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Mode"), CatalogText.literal("Unsprint"), new java.lang.CharSequence[] {CatalogText.literal("Vanilla"), CatalogText.literal("Unsprint"), CatalogText.literal("Release")});
        dev.samosa.client.settings.ChoiceSetting preparedResume = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Resume"), CatalogText.literal("Instant"), new java.lang.CharSequence[] {CatalogText.literal("Instant"), CatalogText.literal("Delay"), CatalogText.literal("Ground")});
        dev.samosa.client.settings.FloatRangeSetting preparedResumeDelay = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Resume Delay"), 1.0f, 3.0f, 1.0f, 10.0f, 1.0f, CatalogText.literal("t"));

        dev.samosa.client.modules.impl.combat.Criticals.assignBootstrapSettings(Module, preparedMode, preparedResume, preparedResumeDelay);

        Module.settings.clear();
        dev.samosa.client.modules.impl.combat.Criticals.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.combat.CrystalOptimizer Module) {

        Module.settings.clear();
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.combat.Displace Module) {

        dev.samosa.client.settings.FloatSetting preparedYawOffset = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Yaw Offset"), 90.0f, 0.0f, 180.0f, 5.0f, CatalogText.literal(" deg"));
        dev.samosa.client.settings.ChoiceSetting preparedDirection = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Direction"), dev.samosa.client.modules.impl.combat.Displace.bootstrapDirectionOption(), new java.lang.CharSequence[] {dev.samosa.client.modules.impl.combat.Displace.bootstrapDirectionOption3(), dev.samosa.client.modules.impl.combat.Displace.bootstrapDirectionOption2(), dev.samosa.client.modules.impl.combat.Displace.bootstrapDirectionOption()});
        dev.samosa.client.settings.BooleanSetting preparedDynamic = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Dynamic"), false);
        dev.samosa.client.settings.BooleanSetting preparedKnockbackEnchant = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Knockback Enchant"), true);

        dev.samosa.client.modules.impl.combat.Displace.assignBootstrapSettings(Module, preparedYawOffset, preparedDirection, preparedDynamic, preparedKnockbackEnchant);

        Module.settings.clear();
        dev.samosa.client.modules.impl.combat.Displace.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.movement.DiveBomb Module) {

        dev.samosa.client.settings.IntSetting preparedTickDelay = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Tick Delay"), 2, 0, 6, CatalogText.literal(" ticks"));
        dev.samosa.client.settings.BooleanSetting preparedAutoJump = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Auto Jump"), true);
        dev.samosa.client.settings.KeybindSetting preparedInstantDiveBomb = new dev.samosa.client.settings.KeybindSetting(CatalogText.literal("Instant Dive Bomb"), dev.samosa.client.keyboard.InputKey.NONE);
        dev.samosa.client.settings.BooleanSetting preparedSilentAim = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Silent Aim"), true);
        dev.samosa.client.settings.KeybindSetting preparedDiveBomb = new dev.samosa.client.settings.KeybindSetting(CatalogText.literal("Dive Bomb"), dev.samosa.client.keyboard.InputKey.NONE);
        dev.samosa.client.settings.BooleanSetting preparedSwitchback = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Switchback"), true);

        dev.samosa.client.modules.impl.movement.DiveBomb.assignBootstrapSettings(Module, preparedTickDelay, preparedAutoJump, preparedInstantDiveBomb, preparedSilentAim, preparedDiveBomb, preparedSwitchback);

        Module.settings.clear();
        dev.samosa.client.modules.impl.movement.DiveBomb.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.utility.ElytraSwap Module) {

        dev.samosa.client.settings.BooleanSetting preparedSwitchBack = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Switch Back"), true);
        dev.samosa.client.settings.KeybindSetting preparedActivateKey = new dev.samosa.client.settings.KeybindSetting(CatalogText.literal("Activate Key"), dev.samosa.client.keyboard.InputKey.NONE);

        dev.samosa.client.modules.impl.utility.ElytraSwap.assignBootstrapSettings(Module, preparedSwitchBack, preparedActivateKey);

        Module.settings.clear();
        dev.samosa.client.modules.impl.utility.ElytraSwap.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.movement.FastStairs Module) {

        Module.settings.clear();
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.utility.FastUse Module) {

        dev.samosa.client.settings.FloatRangeSetting preparedDelay = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Delay"), 0.0f, 0.0f, 0.0f, 4.0f, 1.0f, CatalogText.literal(" ticks"));

        dev.samosa.client.modules.impl.utility.FastUse.delay = preparedDelay;

        Module.settings.clear();
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.utility.FastUse.delay);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.utility.FastUse.items);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.Freecam Module) {

        dev.samosa.client.settings.FloatSetting preparedSpeed = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Speed"), 1.0f, 1.0f, 5.0f, 0.1f);

        dev.samosa.client.modules.impl.render.Freecam.assignBootstrapSettings(Module, preparedSpeed);

        Module.settings.clear();
        dev.samosa.client.modules.impl.render.Freecam.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.FullBright Module) {

        Module.settings.clear();
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.movement.GUIWalk Module) {

        dev.samosa.client.settings.ChoiceSetting preparedMode = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Mode"), CatalogText.literal("Vanilla"), new java.lang.CharSequence[] {CatalogText.literal("Vanilla"), CatalogText.literal("Grim")});

        dev.samosa.client.modules.impl.movement.GUIWalk.assignBootstrapSettings(Module, preparedMode);

        Module.settings.clear();
        dev.samosa.client.modules.impl.movement.GUIWalk.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.HandChams Module) {

        dev.samosa.client.settings.FloatSetting preparedLineWidth = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Line Width"), 2.0f, 1.0f, 8.0f, 0.5f);
        dev.samosa.client.settings.FloatSetting preparedGlowRadius = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Glow Radius"), 12.0f, 0.0f, 32.0f, 1.0f);
        dev.samosa.client.settings.FloatSetting preparedOutlineOpacity = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Outline Opacity"), 1.0f, 0.0f, 1.0f, 0.05f);
        dev.samosa.client.settings.FloatSetting preparedFillOpacity = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Fill Opacity"), 0.25f, 0.0f, 1.0f, 0.05f);
        dev.samosa.client.settings.ColorSetting preparedColor2 = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Color 2"), dev.samosa.client.ui.ColorTheme.bootstrapSecondaryColor());
        dev.samosa.client.settings.ColorSetting preparedColor1 = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Color 1"), dev.samosa.client.ui.ColorTheme.bootstrapPrimaryColor());
        dev.samosa.client.settings.FloatSetting preparedGradientScale = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Gradient Scale"), 1.0f, 0.25f, 4.0f, 0.25f, CatalogText.literal("x"));
        dev.samosa.client.settings.FloatSetting preparedGlowIntensity = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Glow Intensity"), 0.75f, 0.0f, 1.0f, 0.05f);
        dev.samosa.client.settings.FloatSetting preparedSpeed = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Speed"), 0.5f, 0.0f, 3.0f, 0.1f, CatalogText.literal("x"));

        dev.samosa.client.modules.impl.render.HandChams.assignBootstrapSettings(Module, preparedLineWidth, preparedGlowRadius, preparedOutlineOpacity, preparedFillOpacity, preparedColor2, preparedColor1, preparedGradientScale, preparedGlowIntensity, preparedSpeed);

        Module.settings.clear();
        dev.samosa.client.modules.impl.render.HandChams.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.movement.HighJump Module) {

        dev.samosa.client.settings.ChoiceSetting preparedMode = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Mode"), CatalogText.literal("Normal"), new java.lang.CharSequence[] {CatalogText.literal("Normal"), CatalogText.literal("Shulker")});
        dev.samosa.client.settings.IntSetting preparedTicks = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Ticks"), 6, 1, 20, CatalogText.literal(" ticks"));
        dev.samosa.client.settings.FloatSetting preparedLift = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Lift"), 0.51f, 0.1f, 1.85f, 0.01f);

        dev.samosa.client.modules.impl.movement.HighJump.assignBootstrapSettings(Module, preparedMode, preparedTicks, preparedLift);

        Module.settings.clear();
        dev.samosa.client.modules.impl.movement.HighJump.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.combat.Hitboxes Module) {

        dev.samosa.client.settings.BooleanSetting preparedStaticHitbox = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Static Hitbox"), false);
        dev.samosa.client.settings.FloatSetting preparedExpandX = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Expand X"), 0.0f, 0.0f, 2.0f, 0.1f, CatalogText.literal(" blocks"));
        dev.samosa.client.settings.BooleanSetting preparedUniform = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Uniform"), true);
        dev.samosa.client.settings.FloatSetting preparedExpandYUp = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Expand Y Up"), 0.0f, 0.0f, 2.0f, 0.1f, CatalogText.literal(" blocks"));
        dev.samosa.client.settings.FloatSetting preparedExpandZ = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Expand Z"), 0.0f, 0.0f, 2.0f, 0.1f, CatalogText.literal(" blocks"));
        dev.samosa.client.settings.FloatSetting preparedExpandSize = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Expand Size"), 0.0f, 0.0f, 2.0f, 0.1f, CatalogText.literal(" blocks"));
        dev.samosa.client.settings.FloatSetting preparedExpandYDown = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Expand Y Down"), 0.0f, 0.0f, 2.0f, 0.1f, CatalogText.literal(" blocks"));

        dev.samosa.client.modules.impl.combat.Hitboxes.assignBootstrapSettings(Module, preparedStaticHitbox, preparedExpandX, preparedUniform, preparedExpandYUp, preparedExpandZ, preparedExpandSize, preparedExpandYDown);

        Module.settings.clear();
        dev.samosa.client.modules.impl.combat.Hitboxes.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.Hotbar Module) {

        Module.settings.clear();
        dev.samosa.client.modules.hud.HudElement.appendBootstrapSettings(Module);
        dev.samosa.client.modules.HudModule.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.InfoBar Module) {

        dev.samosa.client.settings.BooleanSetting preparedShowFrameTime = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Show Frame Time"), false);
        dev.samosa.client.settings.BooleanSetting preparedShowFPS = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Show FPS"), true);
        dev.samosa.client.settings.BooleanSetting preparedShowPing = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Show Ping"), false);
        dev.samosa.client.settings.BooleanSetting preparedShowUsername = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Show Username"), true);

        dev.samosa.client.modules.impl.render.InfoBar.assignBootstrapSettings(Module, preparedShowFrameTime, preparedShowFPS, preparedShowPing, preparedShowUsername);

        Module.settings.clear();
        dev.samosa.client.modules.impl.render.InfoBar.appendBootstrapSettings(Module);
        dev.samosa.client.modules.hud.HudElement.appendBootstrapSettings(Module);
        dev.samosa.client.modules.HudModule.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.ItemESP Module) {

        ItemListSetting preparedWhitelist = new ItemListSetting(CatalogText.literal("Whitelist"));
        BooleanSetting preparedFill = new BooleanSetting(CatalogText.literal("Fill"), false);
        MultiChoiceSetting preparedModes = new MultiChoiceSetting(CatalogText.literal("Modes"), new CharSequence[]{CatalogText.literal("Box"), CatalogText.literal("2D")});
        BooleanSetting preparedShowName = new BooleanSetting(CatalogText.literal("Show Name"), true);
        BooleanSetting preparedTracers = new BooleanSetting(CatalogText.literal("Tracers"), false);
        ColorSetting preparedColor = new ColorSetting(CatalogText.literal("Color"), 2145955883);
        dev.samosa.client.modules.impl.render.ItemESP.assignBootstrapSettings(Module, preparedWhitelist, preparedFill, preparedModes, preparedShowName, preparedTracers, preparedColor);
        Module.settings.clear();
        dev.samosa.client.modules.impl.render.ItemESP.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.movement.JumpReset Module) {

        dev.samosa.client.settings.MultiChoiceSetting preparedDamageSources = new dev.samosa.client.settings.MultiChoiceSetting(CatalogText.literal("Damage Sources"), new java.lang.CharSequence[] {CatalogText.literal("Player"), CatalogText.literal("Mob"), CatalogText.literal("Projectile"), CatalogText.literal("Explosion"), CatalogText.literal("Fall"), CatalogText.literal("Fire"), CatalogText.literal("Magic"), CatalogText.literal("Other")});
        dev.samosa.client.settings.FloatSetting preparedChance = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Chance"), 100.0f, 0.0f, 100.0f, 1.0f, CatalogText.literal("%"));
        dev.samosa.client.settings.BooleanSetting preparedWebCheck = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Web Check"), true);
        dev.samosa.client.settings.BooleanSetting preparedLiquidCheck = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Liquid Check"), true);

        dev.samosa.client.modules.impl.movement.JumpReset.assignBootstrapSettings(Module, preparedDamageSources, preparedChance, preparedWebCheck, preparedLiquidCheck);

        Module.settings.clear();
        dev.samosa.client.modules.impl.movement.JumpReset.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.movement.KeepSprint Module) {

        dev.samosa.client.settings.MultiChoiceSetting preparedSprintCondition = new dev.samosa.client.settings.MultiChoiceSetting(CatalogText.literal("Sprint Condition"), new java.lang.CharSequence[] {CatalogText.literal("Air"), CatalogText.literal("Ground")});
        dev.samosa.client.settings.FloatSetting preparedSpeedKeptVelocity = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Speed Kept Velocity"), 0.6f, 0.6f, 1.0f, 0.1f);
        dev.samosa.client.settings.BooleanSetting preparedShouldSprint = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Should Sprint"), true);

        dev.samosa.client.modules.impl.movement.KeepSprint.assignBootstrapSettings(Module, preparedSprintCondition, preparedSpeedKeptVelocity, preparedShouldSprint);

        Module.settings.clear();
        dev.samosa.client.modules.impl.movement.KeepSprint.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.Keybinds Module) {

        Module.settings.clear();
        dev.samosa.client.modules.hud.HudElement.appendBootstrapSettings(Module);
        dev.samosa.client.modules.HudModule.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.movement.KeyCharge Module) {

        dev.samosa.client.settings.BooleanSetting preparedSwitchback = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Switchback"), true);
        dev.samosa.client.settings.KeybindSetting preparedActivateKey = new dev.samosa.client.settings.KeybindSetting(CatalogText.literal("Activate Key"), dev.samosa.client.keyboard.InputKey.NONE);
        dev.samosa.client.settings.BooleanSetting preparedSilentSwap = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Silent Swap"), true);
        dev.samosa.client.settings.BooleanSetting preparedAutoJump = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Auto Jump"), true);
        dev.samosa.client.settings.BooleanSetting preparedSilentAim = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Silent Aim"), true);
        dev.samosa.client.settings.BooleanSetting preparedAutoAim = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Auto Aim"), true);

        dev.samosa.client.modules.impl.movement.KeyCharge.assignBootstrapSettings(Module, preparedSwitchback, preparedActivateKey, preparedSilentSwap, preparedAutoJump, preparedSilentAim, preparedAutoAim);

        Module.settings.clear();
        dev.samosa.client.modules.impl.movement.KeyCharge.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.utility.KeyPearl Module) {

        dev.samosa.client.settings.BooleanSetting preparedSyncToClient = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Sync to Client"), true);
        dev.samosa.client.settings.FloatRangeSetting preparedThrowDelay = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Throw Delay"), 0.0f, 0.0f, 0.0f, 10.0f, 1.0f, CatalogText.literal(" ticks"));
        dev.samosa.client.settings.KeybindSetting preparedActivateKey = new dev.samosa.client.settings.KeybindSetting(CatalogText.literal("Activate Key"), dev.samosa.client.keyboard.InputKey.NONE);
        dev.samosa.client.settings.BooleanSetting preparedSwapBack = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Swap Back"), true);
        dev.samosa.client.settings.FloatRangeSetting preparedSwapDelay = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Swap Delay"), 1.0f, 1.0f, 0.0f, 10.0f, 1.0f, CatalogText.literal(" ticks"));

        dev.samosa.client.modules.impl.utility.KeyPearl.assignBootstrapSettings(Module, preparedSyncToClient, preparedThrowDelay, preparedActivateKey, preparedSwapBack, preparedSwapDelay);

        Module.settings.clear();
        dev.samosa.client.modules.impl.utility.KeyPearl.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.combat.KnockbackDelay Module) {

        dev.samosa.client.settings.FloatRangeSetting preparedGroundDelay = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Ground Delay"), 50.0f, 150.0f, 0.0f, 5000.0f, 1.0f, dev.samosa.client.modules.impl.combat.KnockbackDelay.bootstrapGroundDelayOption());
        dev.samosa.client.settings.FloatRangeSetting preparedAirDelay = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Air Delay"), 100.0f, 250.0f, 0.0f, 5000.0f, 1.0f, dev.samosa.client.modules.impl.combat.KnockbackDelay.bootstrapGroundDelayOption());
        dev.samosa.client.settings.IntSetting preparedChance = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Chance"), 100, 0, 100, dev.samosa.client.modules.impl.combat.KnockbackDelay.bootstrapChanceOption());

        dev.samosa.client.modules.impl.combat.KnockbackDelay.assignBootstrapSettings(Module, preparedGroundDelay, preparedAirDelay, preparedChance);

        Module.settings.clear();
        dev.samosa.client.modules.impl.combat.KnockbackDelay.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.LightESP Module) {

        IntSetting preparedMaxY = new IntSetting(CatalogText.literal("Max Y"), 0, -64, 319, CatalogText.literal(""));
        IntSetting preparedMinLight = new IntSetting(CatalogText.literal("Min Light"), 5, 0, 15, CatalogText.literal(""));
        BooleanSetting preparedTracers = new BooleanSetting(CatalogText.literal("Tracers"), false);
        BooleanSetting preparedOutline = new BooleanSetting(CatalogText.literal("Outline"), true);
        ColorSetting preparedColor = new ColorSetting(CatalogText.literal("Color"), 255, 128, 0, 200, false);
        dev.samosa.client.modules.impl.render.LightESP.assignBootstrapSettings(Module, preparedMaxY, preparedMinLight, preparedTracers, preparedOutline, preparedColor);
        Module.settings.clear();
        dev.samosa.client.modules.impl.render.LightESP.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.combat.MaceSwap Module) {

        dev.samosa.client.settings.BooleanSetting preparedSpearDTap = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Spear D-tap"), true);
        dev.samosa.client.settings.HotbarSlotsSetting preparedHotbarWhitelist = new dev.samosa.client.settings.HotbarSlotsSetting(CatalogText.literal("Hotbar Whitelist"));
        dev.samosa.client.settings.FloatRangeSetting preparedStunSwitchDelay = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Stun Switch Delay"), 1.0f, 1.0f, 1.0f, 20.0f, 1.0f, CatalogText.literal(" Ticks"));
        dev.samosa.client.settings.ItemListSetting preparedReturnItems = new dev.samosa.client.settings.ItemListSetting(CatalogText.literal("Return Items"));
        dev.samosa.client.settings.FloatSetting preparedMinimumDamage = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Minimum Damage"), 10.0f, 0.0f, 35.0f, 1.0f, CatalogText.literal(" Dmg"));
        dev.samosa.client.settings.ChoiceSetting preparedReturnTo = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Return To"), CatalogText.literal("Original"), new java.lang.CharSequence[] {CatalogText.literal("Original"), CatalogText.literal("Slot"), CatalogText.literal("Item")});
        dev.samosa.client.settings.HotbarSlotsSetting preparedReturnSlots = new dev.samosa.client.settings.HotbarSlotsSetting(CatalogText.literal("Return Slots"));
        dev.samosa.client.settings.ItemListSetting preparedItemWhitelist = new dev.samosa.client.settings.ItemListSetting(CatalogText.literal("Item Whitelist"));
        dev.samosa.client.settings.BooleanSetting preparedStunSlam = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Stun Slam"), true);
        dev.samosa.client.settings.FloatRangeSetting preparedDelay = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Delay"), 1.0f, 1.0f, 0.0f, 20.0f, 1.0f, CatalogText.literal(" Ticks"));

        dev.samosa.client.modules.impl.combat.MaceSwap.assignBootstrapSettings(Module, preparedSpearDTap, preparedHotbarWhitelist, preparedStunSwitchDelay, preparedReturnItems, preparedMinimumDamage, preparedReturnTo, preparedReturnSlots, preparedItemWhitelist, preparedStunSlam, preparedDelay);

        Module.settings.clear();
        dev.samosa.client.modules.impl.combat.MaceSwap.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.utility.MLG Module) {

        dev.samosa.client.settings.IntSetting preparedDistanceToGround = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Distance To Ground"), 24, 1, 24, CatalogText.literal(" blocks"));
        dev.samosa.client.settings.MultiChoiceSetting preparedItems = new dev.samosa.client.settings.MultiChoiceSetting(CatalogText.literal("Items"), dev.samosa.client.modules.impl.utility.MLG.bootstrapItemsOptionSet());
        dev.samosa.client.settings.IntSetting preparedFallDistanceThreshold = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Fall Distance Threshold"), 5, 0, 20, CatalogText.literal(" blocks"));
        dev.samosa.client.settings.BooleanSetting preparedAutoAim = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Auto Aim"), true);
        dev.samosa.client.settings.BooleanSetting preparedSilent = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Silent"), true);

        dev.samosa.client.modules.impl.utility.MLG.assignBootstrapSettings(Module, preparedDistanceToGround, preparedItems, preparedFallDistanceThreshold, preparedAutoAim, preparedSilent);

        Module.settings.clear();
        dev.samosa.client.modules.impl.utility.MLG.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.utility.MultiUse Module) {

        Module.settings.clear();
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.world.NoBreakDelay Module) {

        Module.settings.clear();
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.movement.NoJumpDelay Module) {

        Module.settings.clear();
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.NoRender Module) {

        dev.samosa.client.settings.BooleanSetting preparedNoSpyglassOverlay = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("No Spyglass Overlay"), false);
        dev.samosa.client.settings.BooleanSetting preparedNoNausea = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("No Nausea"), false);
        dev.samosa.client.settings.BooleanSetting preparedNoPortalOverlay = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("No Portal Overlay"), false);
        dev.samosa.client.settings.BooleanSetting preparedNoFireOverlay = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("No Fire Overlay"), false);
        dev.samosa.client.settings.BooleanSetting preparedNoFloatingItem = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("No Floating Item"), false);
        dev.samosa.client.settings.BooleanSetting preparedNoVignette = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("No Vignette"), false);
        dev.samosa.client.settings.BooleanSetting preparedNoCrystalBounce = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("No Crystal Bounce"), false);

        dev.samosa.client.modules.impl.render.NoRender.noSpyglassOverlay = preparedNoSpyglassOverlay;
        dev.samosa.client.modules.impl.render.NoRender.noNausea = preparedNoNausea;
        dev.samosa.client.modules.impl.render.NoRender.noPortalOverlay = preparedNoPortalOverlay;
        dev.samosa.client.modules.impl.render.NoRender.noFireOverlay = preparedNoFireOverlay;
        dev.samosa.client.modules.impl.render.NoRender.noFloatingItem = preparedNoFloatingItem;
        dev.samosa.client.modules.impl.render.NoRender.noVignette = preparedNoVignette;
        dev.samosa.client.modules.impl.render.NoRender.noCrystalBounce = preparedNoCrystalBounce;

        Module.settings.clear();
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.NoRender.noFireOverlay);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.NoRender.noNausea);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.NoRender.noVignette);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.NoRender.noFloatingItem);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.NoRender.noSpyglassOverlay);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.NoRender.noPortalOverlay);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.NoRender.noCrystalBounce);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.movement.NoSlow Module) {

        dev.samosa.client.settings.IntSetting preparedDelayTicks = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Delay Ticks"), 2, 0, 10);
        dev.samosa.client.settings.ChoiceSetting preparedMode = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Mode"), CatalogText.literal("vanilla"), new java.lang.CharSequence[] {CatalogText.literal("vanilla"), CatalogText.literal("Grim")});
        dev.samosa.client.settings.BooleanSetting preparedEnableSneak = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Enable Sneak"), false);

        dev.samosa.client.modules.impl.movement.NoSlow.assignBootstrapSettings(Module, preparedDelayTicks, preparedMode, preparedEnableSneak);

        Module.settings.clear();
        dev.samosa.client.modules.impl.movement.NoSlow.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.Notifications Module) {

        dev.samosa.client.settings.FloatSetting preparedDuration = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Duration"), 1.5f, 0.5f, 8.0f, 0.1f, "s");

        dev.samosa.client.modules.impl.render.Notifications.assignBootstrapSettings(Module, preparedDuration);

        Module.settings.clear();
        dev.samosa.client.modules.impl.render.Notifications.appendBootstrapSettings(Module);
        dev.samosa.client.modules.hud.HudElement.appendBootstrapSettings(Module);
        dev.samosa.client.modules.HudModule.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.movement.NullMove Module) {

        Module.settings.clear();
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.Offhand Module) {

        Module.settings.clear();
        dev.samosa.client.modules.hud.HudElement.appendBootstrapSettings(Module);
        dev.samosa.client.modules.HudModule.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.Particles Module) {

        dev.samosa.client.settings.ColorSetting preparedColor = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Color"), 255, 92, 20, 220);
        dev.samosa.client.settings.IntSetting preparedRadius = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Radius"), 24, 8, 64, CatalogText.literal(" blocks"));
        dev.samosa.client.settings.FloatSetting preparedSpeed = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Speed"), 1.0f, 0.1f, 3.0f, 0.1f, CatalogText.literal("x"));
        dev.samosa.client.settings.IntSetting preparedDensity = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Density"), 120, 10, 400, CatalogText.literal(" particles"));
        dev.samosa.client.settings.BooleanSetting preparedTwinkle = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Twinkle"), true);
        dev.samosa.client.settings.FloatSetting preparedSize = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Size"), 1.0f, 0.2f, 3.0f, 0.1f, CatalogText.literal("x"));

        dev.samosa.client.modules.impl.render.Particles.assignBootstrapSettings(Module, preparedColor, preparedRadius, preparedSpeed, preparedDensity, preparedTwinkle, preparedSize);

        Module.settings.clear();
        dev.samosa.client.modules.impl.render.Particles.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.utility.PearlCatch Module) {

        dev.samosa.client.settings.KeybindSetting preparedLowPearlCatch = new dev.samosa.client.settings.KeybindSetting(CatalogText.literal("Low Pearl Catch"), dev.samosa.client.keyboard.InputKey.NONE);
        dev.samosa.client.settings.BooleanSetting preparedAutoAim = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Auto Aim"), true);
        dev.samosa.client.settings.KeybindSetting preparedInstantPearlCatch = new dev.samosa.client.settings.KeybindSetting(CatalogText.literal("Instant Pearl Catch"), dev.samosa.client.keyboard.InputKey.NONE);
        dev.samosa.client.settings.FloatRangeSetting preparedHighDelay = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("High Delay"), 2.0f, 2.0f, 0.0f, 10.0f, 1.0f, CatalogText.literal(" ticks"));
        dev.samosa.client.settings.BooleanSetting preparedSwitchBack = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Switch Back"), true);
        dev.samosa.client.settings.BooleanSetting preparedRetry = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Retry"), true);
        dev.samosa.client.settings.KeybindSetting preparedHighPearlCatch = new dev.samosa.client.settings.KeybindSetting(CatalogText.literal("High Pearl Catch"), dev.samosa.client.keyboard.InputKey.NONE);
        dev.samosa.client.settings.BooleanSetting preparedSilentAim = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Silent Aim"), true);

        dev.samosa.client.modules.impl.utility.PearlCatch.assignBootstrapSettings(Module, preparedLowPearlCatch, preparedAutoAim, preparedInstantPearlCatch, preparedHighDelay, preparedSwitchBack, preparedRetry, preparedHighPearlCatch, preparedSilentAim);

        Module.settings.clear();
        dev.samosa.client.modules.impl.utility.PearlCatch.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.utility.PearlGrapple Module) {

        dev.samosa.client.settings.IntSetting preparedMaxPredictTicks = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Max Predict Ticks"), 60, 5, 80, CatalogText.literal(" ticks"));
        dev.samosa.client.settings.FloatSetting preparedDistance = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Distance"), 48.0f, 3.0f, 48.0f, 1.0f, CatalogText.literal(" blocks"));
        dev.samosa.client.settings.BooleanSetting preparedSilentRotations = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Silent Rotations"), true);

        dev.samosa.client.modules.impl.utility.PearlGrapple.assignBootstrapSettings(Module, preparedMaxPredictTicks, preparedDistance, preparedSilentRotations);

        Module.settings.clear();
        dev.samosa.client.modules.impl.utility.PearlGrapple.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.combat.Piercing Module) {

        dev.samosa.client.settings.ChoiceSetting preparedSortTargetsBy = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Sort Targets By"), CatalogText.literal("Hurt Time"), new java.lang.CharSequence[] {CatalogText.literal("Hurt Time"), CatalogText.literal("Health")});
        dev.samosa.client.settings.BooleanSetting preparedBlocks = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Blocks"), true);
        dev.samosa.client.settings.BooleanSetting preparedInteract = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Interact"), false);

        dev.samosa.client.modules.impl.combat.Piercing.sortTargetsBy = preparedSortTargetsBy;
        dev.samosa.client.modules.impl.combat.Piercing.blocks = preparedBlocks;
        dev.samosa.client.modules.impl.combat.Piercing.interact = preparedInteract;

        Module.settings.clear();
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.combat.Piercing.blocks);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.combat.Piercing.interact);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.combat.Piercing.sortTargetsBy);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.combat.Piercing.holdingBlock);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.PlayerESP Module) {

        dev.samosa.client.settings.ChoiceSetting preparedHealthColor = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Health Color"), CatalogText.literal("Dynamic"), new java.lang.CharSequence[] {CatalogText.literal("Dynamic"), CatalogText.literal("Static")});
        dev.samosa.client.settings.ColorSetting preparedColor = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Color"), 2139881472);
        dev.samosa.client.settings.BooleanSetting preparedTeamColor = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Team Color"), false);
        dev.samosa.client.settings.ColorSetting preparedFullHealthColor = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Full Health Color"), -13899678);
        dev.samosa.client.settings.BooleanSetting preparedRenderSelf = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Render Self"), true);
        dev.samosa.client.settings.BooleanSetting preparedShowName = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Show Name"), false);
        dev.samosa.client.settings.ColorSetting preparedHealthBarColor = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Health Bar Color"), -13899678);
        dev.samosa.client.settings.BooleanSetting preparedShowHeldItem = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Show Held Item"), false);
        dev.samosa.client.settings.BooleanSetting preparedFill = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Fill"), false);
        dev.samosa.client.settings.BooleanSetting preparedTracers = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Tracers"), true);
        dev.samosa.client.settings.ColorSetting preparedLowHealthColor = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Low Health Color"), -1692114);
        dev.samosa.client.settings.MultiChoiceSetting preparedModes = new dev.samosa.client.settings.MultiChoiceSetting(CatalogText.literal("Modes"), new java.lang.CharSequence[] {CatalogText.literal("Box"), CatalogText.literal("2D")});
        dev.samosa.client.settings.ChoiceSetting preparedHealthBar = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Health Bar"), CatalogText.literal("Left"), new java.lang.CharSequence[] {CatalogText.literal("None"), CatalogText.literal("Left"), CatalogText.literal("Right"), CatalogText.literal("Bottom")});

        dev.samosa.client.modules.impl.render.PlayerESP.assignBootstrapSettings(Module, preparedHealthColor, preparedColor, preparedTeamColor, preparedFullHealthColor, preparedRenderSelf, preparedShowName, preparedHealthBarColor, preparedShowHeldItem, preparedFill, preparedTracers, preparedLowHealthColor, preparedModes, preparedHealthBar);

        Module.settings.clear();
        dev.samosa.client.modules.impl.render.PlayerESP.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.PotionEffects Module) {

        Module.settings.clear();
        dev.samosa.client.modules.hud.HudElement.appendBootstrapSettings(Module);
        dev.samosa.client.modules.HudModule.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.utility.PotRefill Module) {

        dev.samosa.client.settings.ChoiceSetting preparedMode = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Mode"), dev.samosa.client.modules.impl.utility.PotRefill.bootstrapModeOption3(), new java.lang.CharSequence[] {dev.samosa.client.modules.impl.utility.PotRefill.bootstrapModeOption3(), dev.samosa.client.modules.impl.utility.PotRefill.bootstrapModeOption(), dev.samosa.client.modules.impl.utility.PotRefill.bootstrapModeOption2()});
        dev.samosa.client.settings.BooleanSetting preparedRefillBuffPotions = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Refill Buff Potions"), true);
        dev.samosa.client.settings.FloatRangeSetting preparedDelay = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Delay"), 10.0f, 50.0f, 0.0f, 400.0f, 5.0f, CatalogText.literal("ms"));

        dev.samosa.client.modules.impl.utility.PotRefill.assignBootstrapSettings(Module, preparedMode, preparedRefillBuffPotions, preparedDelay);

        Module.settings.clear();
        dev.samosa.client.modules.impl.utility.PotRefill.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.internals.Prevent Module) {

        dev.samosa.client.settings.ItemListSetting preparedPreventWithItemList = new dev.samosa.client.settings.ItemListSetting(CatalogText.literal("Prevent With"));
        dev.samosa.client.settings.BooleanSetting preparedNoAirHits = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("No Air Hits"), false);
        dev.samosa.client.settings.BooleanSetting preparedNoShieldWithBlocks = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("No Shield With Blocks"), false);
        dev.samosa.client.settings.BooleanSetting preparedInHotbar = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("In Hotbar"), false);
        dev.samosa.client.settings.BooleanSetting preparedUntotem = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Untotem"), false);
        dev.samosa.client.settings.BooleanSetting preparedOnObsidian = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("On Obsidian"), true);
        dev.samosa.client.settings.ItemListSetting preparedPreventWithItemList2 = new dev.samosa.client.settings.ItemListSetting(CatalogText.literal("Prevent With"));
        dev.samosa.client.settings.BooleanSetting preparedNoMining = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("No Mining"), false);
        dev.samosa.client.settings.BooleanSetting preparedEChestOpen = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("EChest Open"), false);
        dev.samosa.client.settings.BooleanSetting preparedInInventory = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("In Inventory"), true);
        dev.samosa.client.settings.BooleanSetting preparedAnchorCharge = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Anchor Charge"), true);

        dev.samosa.client.modules.impl.internals.Prevent.assignBootstrapSettings(Module, preparedPreventWithItemList, preparedNoAirHits, preparedNoShieldWithBlocks, preparedInHotbar, preparedUntotem, preparedOnObsidian, preparedPreventWithItemList2, preparedNoMining, preparedEChestOpen, preparedInInventory, preparedAnchorCharge);

        Module.settings.clear();
        dev.samosa.client.modules.impl.internals.Prevent.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.internals.Protect Module) {

        dev.samosa.client.settings.TextSetting preparedSkin = new dev.samosa.client.settings.TextSetting(CatalogText.literal("Skin"), "Notch");
        dev.samosa.client.settings.TextSetting preparedNickname = new dev.samosa.client.settings.TextSetting(CatalogText.literal("Nickname"), "Player");

        dev.samosa.client.modules.impl.internals.Protect.skin = preparedSkin;
        dev.samosa.client.modules.impl.internals.Protect.nickname = preparedNickname;

        Module.settings.clear();
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.internals.Protect.nickname);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.internals.Protect.skin);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.utility.Replenish Module) {

        dev.samosa.client.settings.FloatSetting preparedMinPercent = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Min %"), 25.0f, 0.0f, 100.0f, 1.0f);
        dev.samosa.client.settings.IntSetting preparedCursorSpeed = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Cursor Speed"), 20, 1, 100);

        dev.samosa.client.modules.impl.utility.Replenish.assignBootstrapSettings(Module, preparedMinPercent, preparedCursorSpeed);

        Module.settings.clear();
        dev.samosa.client.modules.impl.utility.Replenish.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.world.Scaffold Module) {

        dev.samosa.client.settings.BooleanSetting preparedPitchCheck = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Pitch Check"), true);
        dev.samosa.client.settings.ChoiceSetting preparedMode = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Mode"), dev.samosa.client.modules.impl.world.Scaffold.bootstrapModeOption(), new java.lang.CharSequence[] {dev.samosa.client.modules.impl.world.Scaffold.bootstrapModeOption()});
        dev.samosa.client.settings.ChoiceSetting preparedListType = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("List Type"), dev.samosa.client.modules.impl.world.Scaffold.bootstrapListTypeOption(), new java.lang.CharSequence[] {dev.samosa.client.modules.impl.world.Scaffold.bootstrapListTypeOption(), dev.samosa.client.modules.impl.world.Scaffold.bootstrapListTypeOption2()});

        dev.samosa.client.modules.impl.world.Scaffold.assignBootstrapSettings(Module, preparedPitchCheck, preparedMode, preparedListType);

        Module.settings.clear();
        dev.samosa.client.modules.impl.world.Scaffold.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.internals.SelfDestruct Module) {

        dev.samosa.client.settings.BooleanSetting preparedReplaceMods = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Replace Mods"), false);
        dev.samosa.client.settings.TextSetting preparedUrl = new dev.samosa.client.settings.TextSetting(CatalogText.literal("URL"), "");

        dev.samosa.client.modules.impl.internals.SelfDestruct.assignBootstrapSettings(Module, preparedReplaceMods, preparedUrl);

        Module.settings.clear();
        dev.samosa.client.modules.impl.internals.SelfDestruct.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.combat.ShieldBreaker Module) {

        dev.samosa.client.settings.BooleanSetting preparedUnblockOwnShield = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Unblock Own Shield"), true);
        dev.samosa.client.settings.HotbarSlotsSetting preparedHotbarWhitelist = new dev.samosa.client.settings.HotbarSlotsSetting(CatalogText.literal("Hotbar Whitelist"));
        dev.samosa.client.settings.HotbarSlotsSetting preparedReturnSlots = new dev.samosa.client.settings.HotbarSlotsSetting(CatalogText.literal("Return Slots"));
        dev.samosa.client.settings.BooleanSetting preparedSwapBack = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Swap Back"), false);
        dev.samosa.client.settings.ChoiceSetting preparedReturnTo = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Return To"), dev.samosa.client.modules.impl.combat.ShieldBreaker.bootstrapReturnToOption3(), new java.lang.CharSequence[] {dev.samosa.client.modules.impl.combat.ShieldBreaker.bootstrapReturnToOption3(), dev.samosa.client.modules.impl.combat.ShieldBreaker.bootstrapReturnToOption2(), dev.samosa.client.modules.impl.combat.ShieldBreaker.bootstrapReturnToOption()});
        dev.samosa.client.settings.ChoiceSetting preparedMode = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Mode"), dev.samosa.client.modules.impl.combat.ShieldBreaker.bootstrapModeOption2(), new java.lang.CharSequence[] {dev.samosa.client.modules.impl.combat.ShieldBreaker.bootstrapModeOption2(), dev.samosa.client.modules.impl.combat.ShieldBreaker.bootstrapModeOption()});
        dev.samosa.client.settings.FloatRangeSetting preparedAttackDelay = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Attack Delay"), 0.0f, 0.0f, 0.0f, 500.0f, 1.0f, CatalogText.literal("ms"));
        dev.samosa.client.settings.BooleanSetting preparedAutoSwap = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Auto Swap"), true);
        dev.samosa.client.settings.FloatRangeSetting preparedReactionDelay = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Reaction Delay"), 0.0f, 0.0f, 0.0f, 500.0f, 1.0f, CatalogText.literal("ms"));
        dev.samosa.client.settings.ItemListSetting preparedReturnItems = new dev.samosa.client.settings.ItemListSetting(CatalogText.literal("Return Items"));
        dev.samosa.client.settings.BooleanSetting preparedStun = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Stun"), false);
        dev.samosa.client.settings.FloatRangeSetting preparedSwapBackDelay = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Swap Back Delay"), 1.0f, 1.0f, 0.0f, 20.0f, 1.0f, CatalogText.literal(" ticks"));
        dev.samosa.client.settings.ItemListSetting preparedItemWhitelist = new dev.samosa.client.settings.ItemListSetting(CatalogText.literal("Item Whitelist"));

        dev.samosa.client.modules.impl.combat.ShieldBreaker.assignBootstrapSettings(Module, preparedUnblockOwnShield, preparedHotbarWhitelist, preparedReturnSlots, preparedSwapBack, preparedReturnTo, preparedMode, preparedAttackDelay, preparedAutoSwap, preparedReactionDelay, preparedReturnItems, preparedStun, preparedSwapBackDelay, preparedItemWhitelist);

        Module.settings.clear();
        dev.samosa.client.modules.impl.combat.ShieldBreaker.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.internals.SilentAim Module) {

        dev.samosa.client.settings.BooleanSetting preparedRenderRotations = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Render Rotations"), true);
        dev.samosa.client.settings.ChoiceSetting preparedMode = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Mode"), dev.samosa.client.modules.internals.SilentAim.bootstrapSilentMode(), new java.lang.CharSequence[] {dev.samosa.client.modules.internals.SilentAim.bootstrapNoneMode(), dev.samosa.client.modules.internals.SilentAim.bootstrapSilentMode(), dev.samosa.client.modules.internals.SilentAim.bootstrapStrictMode()});

        dev.samosa.client.modules.internals.SilentAim.assignBootstrapSettings(Module, preparedRenderRotations, preparedMode);

        Module.settings.clear();
        dev.samosa.client.modules.internals.SilentAim.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.SkyShaders Module) {

        dev.samosa.client.settings.FloatSetting preparedStars = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Stars"), 1.0f, 0.0f, 2.0f, 0.05f, CatalogText.literal("x"));
        dev.samosa.client.settings.ChoiceSetting preparedMode = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Mode"), CatalogText.literal("Nebula"), new java.lang.CharSequence[] {CatalogText.literal("Nebula"), CatalogText.literal("Aurora"), CatalogText.literal("Twilight")});
        dev.samosa.client.settings.ColorSetting preparedSecondaryColor = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Secondary color"), dev.samosa.client.ui.ColorTheme.bootstrapSecondaryColor(), false);
        dev.samosa.client.settings.BooleanSetting preparedEndDimension = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("End dimension"), false);
        dev.samosa.client.settings.FloatSetting preparedBrightness = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Brightness"), 1.0f, 0.1f, 2.0f, 0.05f, CatalogText.literal("x"));
        dev.samosa.client.settings.BooleanSetting preparedCustomColors = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Custom colors"), false);
        dev.samosa.client.settings.BooleanSetting preparedSunAndMoon = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Sun & moon"), true);
        dev.samosa.client.settings.FloatSetting preparedSpeed = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Speed"), 1.0f, 0.0f, 3.0f, 0.05f, CatalogText.literal("x"));
        dev.samosa.client.settings.ColorSetting preparedPrimaryColor = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Primary color"), dev.samosa.client.ui.ColorTheme.bootstrapPrimaryColor(), false);

        dev.samosa.client.modules.impl.render.SkyShaders.assignBootstrapSettings(Module, preparedStars, preparedMode, preparedSecondaryColor, preparedEndDimension, preparedBrightness, preparedCustomColors, preparedSunAndMoon, preparedSpeed, preparedPrimaryColor);

        Module.settings.clear();
        dev.samosa.client.modules.impl.render.SkyShaders.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.utility.SmartPot Module) {

        dev.samosa.client.settings.BooleanSetting preparedAutoBuff = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Auto Buff"), true);
        dev.samosa.client.settings.FloatRangeSetting preparedThrowDelay = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Throw Delay"), 150.0f, 250.0f, 0.0f, 450.0f, 5.0f);
        dev.samosa.client.settings.BooleanSetting preparedThrowPotion = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Throw Potion"), false);
        dev.samosa.client.settings.FloatRangeSetting preparedSwapBackDelay = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Swap Back Delay"), 50.0f, 100.0f, 0.0f, 500.0f, 5.0f);
        dev.samosa.client.settings.BooleanSetting preparedSwapBack = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Swap Back"), false);
        dev.samosa.client.settings.BooleanSetting preparedSilentAim = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Silent Aim"), true);
        dev.samosa.client.settings.BooleanSetting preparedAngleCheck = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Angle Check"), true);
        dev.samosa.client.settings.FloatRangeSetting preparedFov = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("FOV"), 0.0f, 20.0f, 0.0f, 90.0f, 1.0f);
        dev.samosa.client.settings.FloatRangeSetting preparedMinHealth = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Min Health"), 16.0f, 16.0f, 0.0f, 20.0f, 1.0f);
        dev.samosa.client.settings.BooleanSetting preparedAutoAim = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Auto Aim"), false);

        dev.samosa.client.modules.impl.utility.SmartPot.assignBootstrapSettings(Module, preparedAutoBuff, preparedThrowDelay, preparedThrowPotion, preparedSwapBackDelay, preparedSwapBack, preparedSilentAim, preparedAngleCheck, preparedFov, preparedMinHealth, preparedAutoAim);

        Module.settings.clear();
        dev.samosa.client.modules.impl.utility.SmartPot.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.combat.SpearAssist Module) {

        dev.samosa.client.settings.ChoiceSetting preparedAimMath = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Aim Math"), CatalogText.literal("Smooth"), new java.lang.CharSequence[] {CatalogText.literal("Smooth"), CatalogText.literal("Natural"), CatalogText.literal("Blatant")});
        dev.samosa.client.settings.BooleanSetting preparedThroughWalls = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Through Walls"), false);
        dev.samosa.client.settings.ChoiceSetting preparedAimVector = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Aim Vector"), CatalogText.literal("Straight"), new java.lang.CharSequence[] {CatalogText.literal("Straight"), CatalogText.literal("Closest")});
        dev.samosa.client.settings.FloatSetting preparedMultipoint = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Multipoint"), 50.0f, 0.0f, 100.0f, 1.0f, CatalogText.literal("%"));
        dev.samosa.client.settings.FloatSetting preparedVerticalSpeed = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Vertical Speed"), 2.0f, 0.0f, 10.0f, 0.1f);
        dev.samosa.client.settings.ChoiceSetting preparedTargetPriority = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Target Priority"), CatalogText.literal("Nearest"), new java.lang.CharSequence[] {CatalogText.literal("Nearest"), CatalogText.literal("FOV"), CatalogText.literal("HurtTick")});
        dev.samosa.client.settings.FloatSetting preparedRange = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Range"), 28.0f, 1.0f, 128.0f, 0.1f, CatalogText.literal(" blocks"));
        dev.samosa.client.settings.FloatSetting preparedHorizontalSpeed = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Horizontal Speed"), 2.0f, 0.0f, 10.0f, 0.1f);
        dev.samosa.client.settings.FloatSetting preparedFov = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("FOV"), 90.0f, 0.0f, 360.0f, 1.0f, CatalogText.literal(" deg"));
        dev.samosa.client.settings.BooleanSetting preparedRandom = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Random"), false);
        dev.samosa.client.settings.BooleanSetting preparedSilentRotations = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Silent Rotations"), false);

        dev.samosa.client.modules.impl.combat.SpearAssist.assignBootstrapSettings(Module, preparedAimMath, preparedThroughWalls, preparedAimVector, preparedMultipoint, preparedVerticalSpeed, preparedTargetPriority, preparedRange, preparedHorizontalSpeed, preparedFov, preparedRandom, preparedSilentRotations);

        Module.settings.clear();
        dev.samosa.client.modules.impl.combat.SpearAssist.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.combat.SpearLunge Module) {

        dev.samosa.client.settings.ChoiceSetting preparedCooldown = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Cooldown"), CatalogText.literal("Vanilla"), new java.lang.CharSequence[] {CatalogText.literal("Vanilla"), CatalogText.literal("Paper")});
        dev.samosa.client.settings.KeybindSetting preparedActivateKey = new dev.samosa.client.settings.KeybindSetting(CatalogText.literal("Activate Key"), dev.samosa.client.keyboard.InputKey.NONE);
        dev.samosa.client.settings.ChoiceSetting preparedMode = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Mode"), CatalogText.literal("Attack"), new java.lang.CharSequence[] {CatalogText.literal("Attack"), CatalogText.literal("Keypress")});
        dev.samosa.client.settings.ItemListSetting preparedReturnItems = new dev.samosa.client.settings.ItemListSetting(CatalogText.literal("Return Items"));
        dev.samosa.client.settings.IntSetting preparedCooldownPercent = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Cooldown %"), 85, 0, 100);
        dev.samosa.client.settings.HotbarSlotsSetting preparedHotbarWhitelist = new dev.samosa.client.settings.HotbarSlotsSetting(CatalogText.literal("Hotbar Whitelist"));
        dev.samosa.client.settings.ItemListSetting preparedItemWhitelist = new dev.samosa.client.settings.ItemListSetting(CatalogText.literal("Item Whitelist"));
        dev.samosa.client.settings.BooleanSetting preparedSilent = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Silent"), false);
        dev.samosa.client.settings.HotbarSlotsSetting preparedReturnSlots = new dev.samosa.client.settings.HotbarSlotsSetting(CatalogText.literal("Return Slots"));
        dev.samosa.client.settings.ChoiceSetting preparedReturnTo = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Return To"), CatalogText.literal("Original"), new java.lang.CharSequence[] {CatalogText.literal("Original"), CatalogText.literal("Slot"), CatalogText.literal("Item")});

        dev.samosa.client.modules.impl.combat.SpearLunge.assignBootstrapSettings(Module, preparedCooldown, preparedActivateKey, preparedMode, preparedReturnItems, preparedCooldownPercent, preparedHotbarWhitelist, preparedItemWhitelist, preparedSilent, preparedReturnSlots, preparedReturnTo);

        Module.settings.clear();
        dev.samosa.client.modules.impl.combat.SpearLunge.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.combat.SpearReach Module) {

        dev.samosa.client.settings.BooleanSetting preparedPaperMCSupport = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("PaperMC support"), false);
        dev.samosa.client.settings.HotbarSlotsSetting preparedHotbarWhitelist = new dev.samosa.client.settings.HotbarSlotsSetting(CatalogText.literal("Hotbar Whitelist"));
        dev.samosa.client.settings.ItemListSetting preparedItemWhitelist = new dev.samosa.client.settings.ItemListSetting(CatalogText.literal("Item Whitelist"));

        dev.samosa.client.modules.impl.combat.SpearReach.assignBootstrapSettings(Module, preparedPaperMCSupport, preparedHotbarWhitelist, preparedItemWhitelist);

        Module.settings.clear();
        dev.samosa.client.modules.impl.combat.SpearReach.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.movement.Speed Module) {

        dev.samosa.client.settings.FloatSetting preparedStrafe = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Strafe"), 1.0f, 0.01f, 10.0f, 0.01f);
        dev.samosa.client.settings.FloatSetting preparedBoatBoost = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Boat Boost"), 0.5f, 0.01f, 0.75f, 0.01f);
        dev.samosa.client.settings.FloatSetting preparedMotion = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Motion"), 1.0f, 0.01f, 10.0f, 0.01f);
        dev.samosa.client.settings.FloatSetting preparedBoost = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Boost"), 0.1f, 0.01f, 0.5f, 0.01f);
        dev.samosa.client.settings.ChoiceSetting preparedMode = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Mode"), CatalogText.literal("MinemenClub"), new java.lang.CharSequence[] {CatalogText.literal("MinemenClub"), CatalogText.literal("Legit"), CatalogText.literal("Grim Entity"), CatalogText.literal("Motion"), CatalogText.literal("Strafe")});

        dev.samosa.client.modules.impl.movement.Speed.assignBootstrapSettings(Module, preparedStrafe, preparedBoatBoost, preparedMotion, preparedBoost, preparedMode);

        Module.settings.clear();
        dev.samosa.client.modules.impl.movement.Speed.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.movement.Sprint Module) {

        dev.samosa.client.settings.BooleanSetting preparedOmni = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Omni"), false);

        dev.samosa.client.modules.impl.movement.Sprint.assignBootstrapSettings(Module, preparedOmni);

        Module.settings.clear();
        dev.samosa.client.modules.impl.movement.Sprint.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.movement.SprintReset Module) {

        dev.samosa.client.settings.IntSetting preparedDurationBetweenReset = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Duration Between Reset"), 0, 0, 20, CatalogText.literal(" Ticks"));
        dev.samosa.client.settings.IntSetting preparedDuration = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Duration"), 3, 1, 20, CatalogText.literal(" Ticks"));
        dev.samosa.client.settings.BooleanSetting preparedGroundOnly = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Ground Only"), false);
        dev.samosa.client.settings.IntSetting preparedReactionTime = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Reaction Time"), 0, 0, 20, CatalogText.literal(" Ticks"));

        dev.samosa.client.modules.impl.movement.SprintReset.assignBootstrapSettings(Module, preparedDurationBetweenReset, preparedDuration, preparedGroundOnly, preparedReactionTime);

        Module.settings.clear();
        dev.samosa.client.modules.impl.movement.SprintReset.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.movement.Step Module) {

        dev.samosa.client.settings.BooleanSetting preparedDisableOnSneak = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Disable on sneak"), false);
        dev.samosa.client.settings.FloatSetting preparedHeight = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Height"), 1.0f, 1.0f, 3.0f, 0.1f, CatalogText.literal(" blocks"));

        dev.samosa.client.modules.impl.movement.Step.assignBootstrapSettings(Module, preparedDisableOnSneak, preparedHeight);

        Module.settings.clear();
        dev.samosa.client.modules.impl.movement.Step.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.SwingSpeed Module) {

        dev.samosa.client.settings.IntSetting preparedSwingSpeed = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Swing Speed"), 7, 1, 20, CatalogText.literal(" ticks"));

        dev.samosa.client.modules.impl.render.SwingSpeed.swingSpeed = preparedSwingSpeed;

        Module.settings.clear();
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.SwingSpeed.swingSpeed);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.Target Module) {

        Module.settings.clear();
        dev.samosa.client.modules.hud.HudElement.appendBootstrapSettings(Module);
        dev.samosa.client.modules.HudModule.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.TargetESP Module) {

        dev.samosa.client.settings.ColorSetting preparedColor = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Color"), dev.samosa.client.ui.ColorTheme.bootstrapPrimaryColor().getRed(), dev.samosa.client.ui.ColorTheme.bootstrapPrimaryColor().getGreen(), dev.samosa.client.ui.ColorTheme.bootstrapPrimaryColor().getBlue(), 200, true);
        dev.samosa.client.settings.ChoiceSetting preparedMode = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Mode"), dev.samosa.client.modules.impl.render.TargetESP.bootstrapModeOption(), new java.lang.CharSequence[] {dev.samosa.client.modules.impl.render.TargetESP.bootstrapModeOption()});

        dev.samosa.client.modules.impl.render.TargetESP.assignBootstrapSettings(Module, preparedColor, preparedMode);

        Module.settings.clear();
        dev.samosa.client.modules.impl.render.TargetESP.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.internals.Targets Module) {

        dev.samosa.client.settings.BooleanSetting preparedAntiBot = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("AntiBot"), false);
        dev.samosa.client.settings.FloatSetting preparedKeepTargetRange = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Keep Target Range"), 16.0f, 1.0f, 50.0f, 0.5f, CatalogText.literal(" blocks"));
        dev.samosa.client.settings.BooleanSetting preparedIgnoreFriends = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Ignore Friends"), true);
        dev.samosa.client.settings.BooleanSetting preparedLastAttacked = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Last Attacked"), false);
        dev.samosa.client.settings.IntSetting preparedShieldTicks = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Shield Ticks"), 5, 1, 10, CatalogText.literal(" ticks"));
        dev.samosa.client.settings.MultiChoiceSetting preparedAntiBotChecks = new dev.samosa.client.settings.MultiChoiceSetting(CatalogText.literal("AntiBot Checks"), new java.lang.CharSequence[] {CatalogText.literal("Name"), CatalogText.literal("Movement"), CatalogText.literal("Tab List"), CatalogText.literal("Scale"), CatalogText.literal("Bliss"), CatalogText.literal("Zeta / MMC")});
        dev.samosa.client.settings.KeybindSetting preparedManualTargetSelect = new dev.samosa.client.settings.KeybindSetting(CatalogText.literal("Manual Target Select"), dev.samosa.client.keyboard.InputKey.NONE);
        dev.samosa.client.settings.ChoiceSetting preparedShieldDetection = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Shield Detection"), dev.samosa.client.modules.internals.Targets.bootstrapShieldDetectionOption(), new java.lang.CharSequence[] {dev.samosa.client.modules.internals.Targets.bootstrapShieldDetectionOption(), dev.samosa.client.modules.internals.Targets.bootstrapShieldDetectionOption2()});
        dev.samosa.client.settings.BooleanSetting preparedIgnoreTeams = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Ignore Teams"), false);
        dev.samosa.client.settings.MultiChoiceSetting preparedEntityTypes = new dev.samosa.client.settings.MultiChoiceSetting(CatalogText.literal("Entity Types"), new java.lang.CharSequence[] {CatalogText.literal("Players"), CatalogText.literal("Hostile"), CatalogText.literal("Passive"), CatalogText.literal("Neutral"), CatalogText.literal("Armor Stands"), CatalogText.literal("Invisible"), CatalogText.literal("Naked")});
        dev.samosa.client.settings.MultiChoiceSetting preparedTeamChecks = new dev.samosa.client.settings.MultiChoiceSetting(CatalogText.literal("Team Checks"), new java.lang.CharSequence[] {CatalogText.literal("Color"), CatalogText.literal("Name"), CatalogText.literal("Scoreboard")});
        dev.samosa.client.settings.BooleanSetting preparedKeepTarget = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Keep Target"), true);
        dev.samosa.client.settings.KeybindSetting preparedFriendBind = new dev.samosa.client.settings.KeybindSetting(CatalogText.literal("Friend Bind"), dev.samosa.client.keyboard.InputKey.NONE);
        dev.samosa.client.settings.BooleanSetting preparedPingCompensation = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Ping Compensation"), false);

        dev.samosa.client.modules.internals.Targets.assignBootstrapSettings(Module, preparedAntiBot, preparedKeepTargetRange, preparedIgnoreFriends, preparedLastAttacked, preparedShieldTicks, preparedAntiBotChecks, preparedManualTargetSelect, preparedShieldDetection, preparedIgnoreTeams, preparedEntityTypes, preparedTeamChecks, preparedKeepTarget, preparedFriendBind, preparedPingCompensation);

        Module.settings.clear();
        dev.samosa.client.modules.internals.Targets.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.movement.Timer Module) {

        dev.samosa.client.settings.FloatSetting preparedTimer = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Timer"), 1.0f, 0.5f, 10.0f, 0.05f, CatalogText.literal("x"));

        dev.samosa.client.modules.impl.movement.Timer.assignBootstrapSettings(Module, preparedTimer);

        Module.settings.clear();
        dev.samosa.client.modules.impl.movement.Timer.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.utility.TotemHand Module) {

        dev.samosa.client.settings.BooleanSetting preparedSwapBackOnClose = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Swap back on close"), false);
        dev.samosa.client.settings.BooleanSetting preparedAnchors = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Anchors"), true);
        dev.samosa.client.settings.IntSetting preparedInventoryChance = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Inventory chance"), 100, 0, 100, CatalogText.literal("%"));
        dev.samosa.client.settings.BooleanSetting preparedPredictive = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Predictive"), false);
        dev.samosa.client.settings.BooleanSetting preparedKillable = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Killable"), false);
        dev.samosa.client.settings.IntSetting preparedMinDamage = new dev.samosa.client.settings.IntSetting(CatalogText.literal("Min damage"), 10, 1, 30, CatalogText.literal(" dmg"));
        dev.samosa.client.settings.BooleanSetting preparedCrystals = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Crystals"), true);
        dev.samosa.client.settings.BooleanSetting preparedOnPop = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("On pop"), true);
        dev.samosa.client.settings.BooleanSetting preparedSwapBackOnSafe = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Swap back on safe"), true);
        dev.samosa.client.settings.BooleanSetting preparedOnInventoryOpen = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("On inventory open"), false);

        dev.samosa.client.modules.impl.utility.TotemHand.assignBootstrapSettings(Module, preparedSwapBackOnClose, preparedAnchors, preparedInventoryChance, preparedPredictive, preparedKillable, preparedMinDamage, preparedCrystals, preparedOnPop, preparedSwapBackOnSafe, preparedOnInventoryOpen);

        Module.settings.clear();
        dev.samosa.client.modules.impl.utility.TotemHand.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.combat.TotemHit Module) {

        dev.samosa.client.settings.FloatRangeSetting preparedDelay = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Delay"), 1.0f, 1.0f, 1.0f, 20.0f, 1.0f);
        dev.samosa.client.settings.BooleanSetting preparedSilentSwap = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Silent Swap"), false);

        dev.samosa.client.modules.impl.combat.TotemHit.assignBootstrapSettings(Module, preparedDelay, preparedSilentSwap);

        Module.settings.clear();
        dev.samosa.client.modules.impl.combat.TotemHit.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.Trails Module) {

        dev.samosa.client.settings.BooleanSetting preparedGradient = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Gradient"), true);
        dev.samosa.client.settings.FloatSetting preparedHeight = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Height"), 1.0f, 0.2f, 2.5f, 0.1f, CatalogText.literal(" blocks"));
        dev.samosa.client.settings.FloatSetting preparedLifetime = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Lifetime"), 3.0f, 0.5f, 10.0f, 0.5f, CatalogText.literal("s"));
        dev.samosa.client.settings.ColorSetting preparedColor = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Color"), 235, 160, 220, 160);

        dev.samosa.client.modules.impl.render.Trails.assignBootstrapSettings(Module, preparedGradient, preparedHeight, preparedLifetime, preparedColor);

        Module.settings.clear();
        dev.samosa.client.modules.impl.render.Trails.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.Trajectories Module) {

        dev.samosa.client.settings.ColorSetting preparedArrowColor = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Arrow Color"), 255, 128, 128, 200, true);
        dev.samosa.client.settings.ColorSetting preparedPearlColor = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Pearl Color"), 102, 179, 255, 200, true);
        dev.samosa.client.settings.ColorSetting preparedWindChargeColor = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Wind Charge Color"), 255, 209, 102, 200, true);
        dev.samosa.client.settings.ColorSetting preparedPotionColor = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Potion Color"), 124, 192, 255, 200, true);
        dev.samosa.client.settings.ColorSetting preparedFireworkColor = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Firework Color"), 255, 196, 130, 200, true);
        dev.samosa.client.settings.ColorSetting preparedBowColor = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Bow Color"), 148, 114, 255, 200, true);
        dev.samosa.client.settings.ColorSetting preparedCrossbowColor = new dev.samosa.client.settings.ColorSetting(CatalogText.literal("Crossbow Color"), 114, 216, 180, 200, true);
        dev.samosa.client.settings.MultiChoiceSetting preparedTrajectories = new dev.samosa.client.settings.MultiChoiceSetting(CatalogText.literal("Trajectories"), new java.lang.CharSequence[] {dev.samosa.client.modules.impl.render.Trajectories.bootstrapTrajectoriesOption2(), dev.samosa.client.modules.impl.render.Trajectories.bootstrapTrajectoriesOption5(), dev.samosa.client.modules.impl.render.Trajectories.bootstrapTrajectoriesOption(), dev.samosa.client.modules.impl.render.Trajectories.bootstrapTrajectoriesOption3(), dev.samosa.client.modules.impl.render.Trajectories.bootstrapTrajectoriesOption4(), dev.samosa.client.modules.impl.render.Trajectories.bootstrapTrajectoriesOption7(), dev.samosa.client.modules.impl.render.Trajectories.bootstrapTrajectoriesOption6()});

        dev.samosa.client.modules.impl.render.Trajectories.assignBootstrapSettings(Module, preparedArrowColor, preparedPearlColor, preparedWindChargeColor, preparedPotionColor, preparedFireworkColor, preparedBowColor, preparedCrossbowColor, preparedTrajectories);

        Module.settings.clear();
        dev.samosa.client.modules.impl.render.Trajectories.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.internals.Transactions Module) {

        Module.settings.clear();
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.combat.TriggerBot Module) {

        dev.samosa.client.settings.FloatRangeSetting preparedCooldown = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Cooldown"), 90.0f, 95.0f, 0.0f, 100.0f, 1.0f);
        dev.samosa.client.settings.ChoiceSetting preparedCritMode = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Crit Mode"), CatalogText.literal("pCrit"), new java.lang.CharSequence[] {CatalogText.literal("pCrit"), CatalogText.literal("Normal"), CatalogText.literal("None")});
        dev.samosa.client.settings.FloatRangeSetting preparedReactionDelay = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Reaction Delay"), 0.0f, 0.0f, 0.0f, 500.0f, 1.0f);
        dev.samosa.client.settings.BooleanSetting preparedCritOnlyOnSpace = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Crit only on space"), false);
        dev.samosa.client.settings.FloatRangeSetting preparedAttackDelay = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Attack Delay"), 0.0f, 0.0f, 0.0f, 800.0f, 1.0f);
        dev.samosa.client.settings.ItemListSetting preparedItemWhitelist = new dev.samosa.client.settings.ItemListSetting(CatalogText.literal("Item Whitelist"));
        dev.samosa.client.settings.FloatSetting preparedAttackDistance = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Attack Distance"), 0.0f, 0.0f, 6.0f, 0.01f, CatalogText.literal(" blocks"));
        dev.samosa.client.settings.BooleanSetting preparedNoSweepOrPickHits = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("No Sweep or Pick Hits"), false);
        dev.samosa.client.settings.HotbarSlotsSetting preparedHotbarWhitelist = new dev.samosa.client.settings.HotbarSlotsSetting(CatalogText.literal("Hotbar Whitelist"));
        dev.samosa.client.settings.BooleanSetting preparedHurtTimeCheck = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("HurtTime Check"), true);
        dev.samosa.client.settings.BooleanSetting preparedAttackShields = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Attack Shields"), true);
        dev.samosa.client.settings.FloatRangeSetting preparedCritRange = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Crit Range"), 0.0f, 6.0f, 0.0f, 6.0f, 0.1f);
        dev.samosa.client.settings.FloatRangeSetting preparedCritCooldown = new dev.samosa.client.settings.FloatRangeSetting(CatalogText.literal("Crit Cooldown"), 90.0f, 100.0f, 0.0f, 100.0f, 1.0f);

        dev.samosa.client.modules.impl.combat.TriggerBot.assignBootstrapSettings(Module, preparedCooldown, preparedCritMode, preparedReactionDelay, preparedCritOnlyOnSpace, preparedAttackDelay, preparedItemWhitelist, preparedAttackDistance, preparedNoSweepOrPickHits, preparedHotbarWhitelist, preparedHurtTimeCheck, preparedAttackShields, preparedCritRange, preparedCritCooldown);

        Module.settings.clear();
        dev.samosa.client.modules.impl.combat.TriggerBot.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.world.Tunneler Module) {

        dev.samosa.client.settings.BooleanSetting preparedSilent = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Silent"), true);
        dev.samosa.client.settings.ChoiceSetting preparedMode = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Mode"), CatalogText.literal("2x1"), new java.lang.CharSequence[] {CatalogText.literal("2x1"), CatalogText.literal("1x1")});

        dev.samosa.client.modules.impl.world.Tunneler.assignBootstrapSettings(Module, preparedSilent, preparedMode);

        Module.settings.clear();
        dev.samosa.client.modules.impl.world.Tunneler.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.movement.Velocity Module) {

        dev.samosa.client.settings.FloatSetting preparedAmount = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Amount"), 0.0f, 0.0f, 1.0f, 0.01f);
        dev.samosa.client.settings.ChoiceSetting preparedMode = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Mode"), CatalogText.literal("Cancel"), new java.lang.CharSequence[] {CatalogText.literal("Cancel"), CatalogText.literal("MinemenClub")});
        dev.samosa.client.settings.MultiChoiceSetting preparedSources = new dev.samosa.client.settings.MultiChoiceSetting(CatalogText.literal("Sources"), new java.lang.CharSequence[] {CatalogText.literal("Hits"), CatalogText.literal("Explosions")});

        dev.samosa.client.modules.impl.movement.Velocity.assignBootstrapSettings(Module, preparedAmount, preparedMode, preparedSources);

        Module.settings.clear();
        dev.samosa.client.modules.impl.movement.Velocity.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.ViewModel Module) {

        dev.samosa.client.settings.FloatSetting preparedPosXOff = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("PosX Off"), 0.0f, -3.0f, 3.0f, 0.2f);
        dev.samosa.client.settings.FloatSetting preparedRotXMain = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("RotX Main"), 0.0f, -180.0f, 180.0f, 1.0f, CatalogText.literal(" deg"));
        dev.samosa.client.settings.FloatSetting preparedEatingBob = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("EatingBob"), 1.0f, 0.0f, 1.0f, 0.1f);
        dev.samosa.client.settings.FloatSetting preparedRotYMain = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("RotY Main"), 0.0f, -180.0f, 180.0f, 1.0f, CatalogText.literal(" deg"));
        dev.samosa.client.settings.ChoiceSetting preparedStyles = new dev.samosa.client.settings.ChoiceSetting(CatalogText.literal("Styles"), CatalogText.literal("Default"), new java.lang.CharSequence[] {CatalogText.literal("Default"), CatalogText.literal("None"), CatalogText.literal("Custom"), CatalogText.literal("Smooth"), CatalogText.literal("Bounce"), CatalogText.literal("Slash"), CatalogText.literal("Punch"), CatalogText.literal("Swipe"), CatalogText.literal("Spin360"), CatalogText.literal("Scale"), CatalogText.literal("Spin"), CatalogText.literal("Katana"), CatalogText.literal("Sigma"), CatalogText.literal("Push"), CatalogText.literal("Stab"), CatalogText.literal("Slice"), CatalogText.literal("Exhibition")});
        dev.samosa.client.settings.FloatSetting preparedStrengthOff = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Strength Off"), 1.0f, 0.0f, 2.0f, 0.1f, CatalogText.literal("x"));
        dev.samosa.client.settings.FloatSetting preparedStrengthMain = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Strength Main"), 1.0f, 0.0f, 2.0f, 0.1f, CatalogText.literal("x"));
        dev.samosa.client.settings.FloatSetting preparedScaleOff = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Scale Off"), 1.0f, 0.1f, 2.0f, 0.2f, CatalogText.literal("x"));
        dev.samosa.client.settings.FloatSetting preparedRotYOff = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("RotY Off"), 0.0f, -180.0f, 180.0f, 1.0f, CatalogText.literal(" deg"));
        dev.samosa.client.settings.FloatSetting preparedPosXMain = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("PosX Main"), 0.0f, -3.0f, 3.0f, 0.2f);
        dev.samosa.client.settings.FloatSetting preparedRotZMain = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("RotZ Main"), 0.0f, -180.0f, 180.0f, 1.0f, CatalogText.literal(" deg"));
        dev.samosa.client.settings.FloatSetting preparedScaleMain = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("Scale Main"), 1.0f, 0.1f, 2.0f, 0.2f, CatalogText.literal("x"));
        dev.samosa.client.settings.FloatSetting preparedPosYOff = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("PosY Off"), 0.0f, -3.0f, 3.0f, 0.2f);
        dev.samosa.client.settings.FloatSetting preparedRotZOff = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("RotZ Off"), 0.0f, -180.0f, 180.0f, 1.0f, CatalogText.literal(" deg"));
        dev.samosa.client.settings.BooleanSetting preparedEatingAnimation = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Eating Animation"), true);
        dev.samosa.client.settings.FloatSetting preparedPosZMain = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("PosZ Main"), 0.0f, -3.0f, 3.0f, 0.2f);
        dev.samosa.client.settings.FloatSetting preparedPosZOff = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("PosZ Off"), 0.0f, -3.0f, 3.0f, 0.2f);
        dev.samosa.client.settings.FloatSetting preparedRotXOff = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("RotX Off"), 0.0f, -180.0f, 180.0f, 1.0f, CatalogText.literal(" deg"));
        dev.samosa.client.settings.FloatSetting preparedPosYMain = new dev.samosa.client.settings.FloatSetting(CatalogText.literal("PosY Main"), 0.0f, -3.0f, 3.0f, 0.2f);

        dev.samosa.client.modules.impl.render.ViewModel.posXOff = preparedPosXOff;
        dev.samosa.client.modules.impl.render.ViewModel.rotXMain = preparedRotXMain;
        dev.samosa.client.modules.impl.render.ViewModel.eatingBob = preparedEatingBob;
        dev.samosa.client.modules.impl.render.ViewModel.rotYMain = preparedRotYMain;
        dev.samosa.client.modules.impl.render.ViewModel.styles = preparedStyles;
        dev.samosa.client.modules.impl.render.ViewModel.strengthOff = preparedStrengthOff;
        dev.samosa.client.modules.impl.render.ViewModel.strengthMain = preparedStrengthMain;
        dev.samosa.client.modules.impl.render.ViewModel.scaleOff = preparedScaleOff;
        dev.samosa.client.modules.impl.render.ViewModel.rotYOff = preparedRotYOff;
        dev.samosa.client.modules.impl.render.ViewModel.posXMain = preparedPosXMain;
        dev.samosa.client.modules.impl.render.ViewModel.rotZMain = preparedRotZMain;
        dev.samosa.client.modules.impl.render.ViewModel.scaleMain = preparedScaleMain;
        dev.samosa.client.modules.impl.render.ViewModel.posYOff = preparedPosYOff;
        dev.samosa.client.modules.impl.render.ViewModel.rotZOff = preparedRotZOff;
        dev.samosa.client.modules.impl.render.ViewModel.eatingAnimation = preparedEatingAnimation;
        dev.samosa.client.modules.impl.render.ViewModel.posZMain = preparedPosZMain;
        dev.samosa.client.modules.impl.render.ViewModel.posZOff = preparedPosZOff;
        dev.samosa.client.modules.impl.render.ViewModel.rotXOff = preparedRotXOff;
        dev.samosa.client.modules.impl.render.ViewModel.posYMain = preparedPosYMain;

        Module.settings.clear();
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.ViewModel.eatingAnimation);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.ViewModel.eatingBob);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.ViewModel.styles);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.ViewModel.strengthMain);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.ViewModel.strengthOff);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.ViewModel.scaleMain);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.ViewModel.scaleOff);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.ViewModel.posXMain);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.ViewModel.posYMain);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.ViewModel.posZMain);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.ViewModel.posXOff);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.ViewModel.posYOff);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.ViewModel.posZOff);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.ViewModel.rotXMain);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.ViewModel.rotYMain);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.ViewModel.rotZMain);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.ViewModel.rotXOff);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.ViewModel.rotYOff);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.ViewModel.rotZOff);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.combat.XBow Module) {

        dev.samosa.client.settings.MultiChoiceSetting preparedPlace = new dev.samosa.client.settings.MultiChoiceSetting(CatalogText.literal("Place"), new java.lang.CharSequence[] {dev.samosa.client.modules.impl.combat.XBow.bootstrapPlaceOption2(), dev.samosa.client.modules.impl.combat.XBow.bootstrapPlaceOption4(), dev.samosa.client.modules.impl.combat.XBow.bootstrapPlaceOption3(), dev.samosa.client.modules.impl.combat.XBow.bootstrapPlaceOption()});
        dev.samosa.client.settings.KeybindSetting preparedActivateKey = new dev.samosa.client.settings.KeybindSetting(CatalogText.literal("Activate Key"), dev.samosa.client.keyboard.InputKey.NONE);
        dev.samosa.client.settings.BooleanSetting preparedAutoAim = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Auto Aim"), true);
        dev.samosa.client.settings.BooleanSetting preparedSilentRotations = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Silent Rotations"), true);

        dev.samosa.client.modules.impl.combat.XBow.assignBootstrapSettings(Module, preparedPlace, preparedActivateKey, preparedAutoAim, preparedSilentRotations);

        Module.settings.clear();
        dev.samosa.client.modules.impl.combat.XBow.appendBootstrapSettings(Module);
        Module.postInitialize();
    }

    public static void initialize(dev.samosa.client.modules.impl.render.Xray Module) {

        dev.samosa.client.settings.BooleanSetting preparedThroughLiquids = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Through Liquids"), true);
        dev.samosa.client.settings.BooleanSetting preparedExposedToAir = new dev.samosa.client.settings.BooleanSetting(CatalogText.literal("Exposed to Air"), false);

        dev.samosa.client.modules.impl.render.Xray.throughLiquids = preparedThroughLiquids;
        dev.samosa.client.modules.impl.render.Xray.exposedToAir = preparedExposedToAir;

        Module.settings.clear();
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.Xray.throughLiquids);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.Xray.exposedToAir);
        dev.samosa.client.init.CatalogSettings.append(Module, dev.samosa.client.modules.impl.render.Xray.blocks);
        Module.postInitialize();
    }

}