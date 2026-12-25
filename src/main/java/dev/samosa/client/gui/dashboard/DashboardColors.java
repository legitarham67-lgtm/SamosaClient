package dev.samosa.client.gui.dashboard;

/**
 * Samosa palette + theme engine.
 *
 * <p>Echo's original dashboard was painted with a neutral grey scale (white overlays on
 * charcoal). Samosa keeps every original interaction surface but re-tempers the paint:
 * neutral tones are remapped onto a warm espresso / saffron ramp, translucent white
 * highlights become saffron glass, and the old blue accent is replaced with
 * Samosa's signature {@code #FFB648} amber. Because the mapping is applied where colours
 * are emitted, all four dashboard pages (modules, overlays, configs, friends, scripts,
 * editor) inherit the new identity without any functional change.</p>
 */
public final class DashboardColors {
    /** Signature saffron amber. */
    public static final int ACCENT = 0xFFE8A85C;
    /** Deeper orange used at the end of Samosa gradients. */
    public static final int ACCENT_DEEP = 0xFFD89458;
    /** Pale saffron highlight. */
    public static final int ACCENT_LIGHT = 0xFFF2BE7A;
    /** Mint used for enabled / positive states. */
    public static final int MINT = 0xFF9ECBA8;
    /** Rose used for destructive / danger copy. */
    public static final int ROSE = 0xFFE58A80;
    /** Espresso used for ink on top of saffron fills. */
    public static final int ESPRESSO_INK = 0xFF2A1708;
    public static final int CREAM = 0xFFFFF4E2;
    /** Warm charcoal panel base. */
    public static final int ESPRESSO = 0xFF17100B;

    private DashboardColors() {
    }

    /**
     * Re-tempers one ARGB colour into the Samosa palette.
     * Idempotent: colours that already carry the warm tint pass through untouched.
     */
    public static int theme(int color) {
        int alpha = color >>> 24;
        int red = color >> 16 & 0xff;
        int green = color >> 8 & 0xff;
        int blue = color & 0xff;
        int max = Math.max(red, Math.max(green, blue));
        int min = Math.min(red, Math.min(green, blue));
        if (max - min > 6) {
            // Saturated base colours: replace the single legacy blue accent with saffron,
            // leave semantic colours (rose danger, mint success) as authored.
            if (blue > red && blue >= green && alpha > 0) {
                return alpha << 24 | ACCENT & 0x00ffffff;
            }
            return color;
        }
        if (alpha < 255) {
            if (red >= 128) {
                // Translucent white = highlight / hover / selection wash. Re-tint to saffron.
                return alpha << 24 | ACCENT & 0x00ffffff;
            }
            // Translucent black = scrims and shadows: keep them dark, just warm the ink.
            return alpha << 24 | 0x0B0604;
        }
        // Opaque neutral: walk it up the espresso → cream ramp.
        float t = red / 255.0f;
        int warmRed = Math.round(20.0f + 235.0f * t);
        int warmGreen = Math.round(13.0f + 231.0f * t);
        int warmBlue = Math.round(8.0f + 218.0f * t);
        if (t < 0.30f) {
            // Force deep charcoal tones onto the brown axis rather than neutral grey.
            float shade = (red - 12.0f) / 30.0f;
            if (shade < 0.0f) shade = 0.0f;
            if (shade > 1.0f) shade = 1.0f;
            warmRed = Math.round(24.0f + 22.0f * shade);
            warmGreen = Math.round(16.0f + 16.0f * shade);
            warmBlue = Math.round(10.0f + 11.0f * shade);
        }
        return 0xFF000000 | (clamp(warmRed) << 16) | (clamp(warmGreen) << 8) | clamp(warmBlue);
    }

    private static int clamp(int channel) {
        return Math.max(0, Math.min(255, channel));
    }

    /** Linear blend of two ARGB colours (no theme pass). */
    public static int mix(int from, int to, float amount) {
        float t = Math.clamp(amount, 0.0f, 1.0f);
        int alpha = Math.round((from >>> 24 & 0xff) + ((to >>> 24 & 0xff) - (from >>> 24 & 0xff)) * t);
        int red = Math.round((from >>> 16 & 0xff) + ((to >>> 16 & 0xff) - (from >>> 16 & 0xff)) * t);
        int green = Math.round((from >>> 8 & 0xff) + ((to >>> 8 & 0xff) - (from >>> 8 & 0xff)) * t);
        int blue = Math.round((from & 0xff) + ((to & 0xff) - (from & 0xff)) * t);
        return alpha << 24 | red << 16 | green << 8 | blue;
    }

    /** Applies the Samosa gradient (pale saffron → deep amber) at the given progress. */
    public static int accentGradient(float progress) {
        return mix(ACCENT_LIGHT, ACCENT_DEEP, progress);
    }

    public static float brightness(int color) {
        return Math.max(color >> 16 & 0xff, Math.max(color >> 8 & 0xff, color & 0xff)) / 255.0f;
    }

    public static int interpolate(int from, int to, float progress) {
        int themedFrom = theme(from);
        int themedTo = theme(to);
        float amount = Math.clamp(progress, 0.0f, 1.0f);
        int alpha = Math.round((themedFrom >>> 24 & 0xff)
                + ((themedTo >>> 24 & 0xff) - (themedFrom >>> 24 & 0xff)) * amount);
        int red = Math.round((themedFrom >>> 16 & 0xff)
                + ((themedTo >>> 16 & 0xff) - (themedFrom >>> 16 & 0xff)) * amount);
        int green = Math.round((themedFrom >>> 8 & 0xff)
                + ((themedTo >>> 8 & 0xff) - (themedFrom >>> 8 & 0xff)) * amount);
        int blue = Math.round((themedFrom & 0xff) + ((themedTo & 0xff) - (themedFrom & 0xff)) * amount);
        return alpha << 24 | red << 16 | green << 8 | blue;
    }

    public static int multiplyAlpha(int color, float opacity) {
        int themed = theme(color);
        // "Simplified" build: temper every translucent wash so the UI reads calmer.
        int alphaChannel = themed >>> 24 & 0xff;
        if (alphaChannel > 0 && alphaChannel < 255) {
            int tempered = Math.max(16, Math.round(alphaChannel * 0.75f));
            themed = themed & 0x00ffffff | tempered << 24;
        }
        int alpha = Math.round((themed >>> 24 & 0xff) * Math.clamp(opacity, 0.0f, 1.0f));
        return themed & 0x00ffffff | alpha << 24;
    }
}
