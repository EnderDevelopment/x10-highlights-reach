package com.enderdev.enhancedgui.client;

import com.enderdev.enhancedgui.ModConfig;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

/** The main settings GUI: toggles and sliders for every module. */
public class EnhancedGuiScreen extends Screen {
    private static final ModConfig CFG = ModConfig.get();
    private final Screen parent;

    public EnhancedGuiScreen() {
        this(null);
    }

    public EnhancedGuiScreen(Screen parent) {
        super(Component.literal("Enhanced GUI Settings"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int y = 30;

        addRenderableWidget(Button.builder(onOff("Highlighter", CFG.highlightEnabled), b -> {
            CFG.highlightEnabled = !CFG.highlightEnabled;
            b.setMessage(onOff("Highlighter", CFG.highlightEnabled));
        }).bounds(this.width / 2 - 155, y, 150, 20).build());

        addRenderableWidget(toggle("Players", CFG.highlightPlayers, () -> CFG.highlightPlayers = !CFG.highlightPlayers,
                this.width / 2 + 5, y));
        y += 24;

        addRenderableWidget(toggle("Mobs", CFG.highlightMobs, () -> CFG.highlightMobs = !CFG.highlightMobs,
                this.width / 2 - 155, y));
        addRenderableWidget(toggle("Invisible", CFG.highlightInvisibility, () -> CFG.highlightInvisibility = !CFG.highlightInvisibility,
                this.width / 2 + 5, y));
        y += 24;

        addRenderableWidget(toggle("Crouching", CFG.highlightCrouching, () -> CFG.highlightCrouching = !CFG.highlightCrouching,
                this.width / 2 - 155, y));
        addRenderableWidget(toggle("Night only", CFG.showNightOnly, () -> {
            CFG.showNightOnly = !CFG.showNightOnly;
            if (CFG.showNightOnly) {
                CFG.showDayOnly = false;
            }
        }, this.width / 2 + 5, y));
        y += 24;

        addRenderableWidget(toggle("Day only", CFG.showDayOnly, () -> {
            CFG.showDayOnly = !CFG.showDayOnly;
            if (CFG.showDayOnly) {
                CFG.showNightOnly = false;
            }
        }, this.width / 2 - 155, y));
        addRenderableWidget(slider("Highlight dist", () -> CFG.maxHighlightDistance, v -> CFG.maxHighlightDistance = v, 8.0, 128.0,
                this.width / 2 + 5, y));
        y += 28;

        addRenderableWidget(Button.builder(onOff("Reach", CFG.rangeEnabled), b -> {
            CFG.rangeEnabled = !CFG.rangeEnabled;
            b.setMessage(onOff("Reach", CFG.rangeEnabled));
        }).bounds(this.width / 2 - 155, y, 150, 20).build());
        addRenderableWidget(slider("Block range", () -> CFG.blockRange, v -> {
            CFG.blockRange = v;
            CFG.reach = v;
        }, 1.0, 10.0, this.width / 2 + 5, y));
        y += 24;

        addRenderableWidget(slider("Entity range", () -> CFG.entityRange, v -> CFG.entityRange = v, 1.0, 10.0,
                this.width / 2 - 155, y));
        addRenderableWidget(slider("Reach", () -> CFG.reach, v -> CFG.reach = v, 1.0, 10.0,
                this.width / 2 + 5, y));
        y += 28;

        addRenderableWidget(Button.builder(onOff("Hitboxes", CFG.hitboxEnabled), b -> {
            CFG.hitboxEnabled = !CFG.hitboxEnabled;
            b.setMessage(onOff("Hitboxes", CFG.hitboxEnabled));
        }).bounds(this.width / 2 - 155, y, 150, 20).build());
        addRenderableWidget(slider("Hitbox scale", () -> CFG.hitboxScale, v -> CFG.hitboxScale = v, 1.0, 10.0,
                this.width / 2 + 5, y));
        y += 28;

        addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, b -> onClose())
                .bounds(this.width / 2 - 100, this.height - 30, 200, 20).build());
    }

    private Button toggle(String label, boolean value, Runnable action, int x, int y) {
        return Button.builder(onOff(label, value), b -> {
            action.run();
            b.setMessage(onOff(label, value));
        }).bounds(x, y, 150, 20).build();
    }

    private static Component onOff(String label, boolean value) {
        return Component.literal(label + ": " + (value ? "ON" : "OFF"));
    }

    private interface Getter {
        double get();
    }

    private interface Setter {
        void set(double v);
    }

    private AbstractSliderButton slider(String label, Getter getter, Setter setter, double min, double max, int x, int y) {
        double start = (getter.get() - min) / (max - min);
        return new AbstractSliderButton(x, y, 150, 20, Component.empty(), start) {
            {
                updateMessage();
            }

            @Override
            protected void updateMessage() {
                setMessage(Component.literal(label + ": " + String.format("%.1f", value(getter.get(), min, max))));
            }

            @Override
            protected void applyValue() {
                double v = min + this.value * (max - min);
                v = Math.round(v * 10.0) / 10.0;
                setter.set(v);
            }
        };
    }

    private static double value(double current, double min, double max) {
        return Math.max(min, Math.min(max, current));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        graphics.drawCenteredString(this.font, this.title, this.width / 2, 12, 0xFFFFFF);
    }

    @Override
    public void onClose() {
        this.minecraft.setScreen(parent);
    }
}
