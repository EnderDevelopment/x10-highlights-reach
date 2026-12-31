package com.enderdev.enhancedgui;

/** Client-side configuration for all Enhanced GUI modules. */
public final class ModConfig {
    // Highlighter
    public boolean highlightEnabled = true;
    public boolean highlightPlayers = true;
    public boolean highlightMobs = true;
    public boolean highlightInvisibility = true;
    public boolean highlightCrouching = true;
    public boolean showNightOnly = false;
    public boolean showDayOnly = false;
    public double maxHighlightDistance = 64.0;

    // Interaction range (blocks, 1-10)
    public double blockRange = 5.0;
    public double entityRange = 5.0;
    public boolean rangeEnabled = true;

    // Enlarged hitboxes (1x-10x)
    public boolean hitboxEnabled = false;
    public double hitboxScale = 1.0;

    // Reach (blocks, up to 10)
    public boolean reachEnabled = true;
    public double reach = 5.0;

    public double clampRange(double v) {
        return Math.max(1.0, Math.min(10.0, v));
    }

    public double clampScale(double v) {
        return Math.max(1.0, Math.min(10.0, v));
    }

    public static ModConfig get() {
        return Holder.INSTANCE;
    }

    private static final class Holder {
        private static final ModConfig INSTANCE = new ModConfig();
    }
}
