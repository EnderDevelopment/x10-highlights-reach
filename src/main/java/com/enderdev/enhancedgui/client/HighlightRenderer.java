package com.enderdev.enhancedgui.client;

import com.enderdev.enhancedgui.ModConfig;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.List;

/** Collects the entities that match the highlighter filters each frame. */
public final class HighlightRenderer {
    private static final List<LivingEntity> highlighted = new ArrayList<>();

    private HighlightRenderer() {
    }

    public static void init() {
        WorldRenderEvents.START_MAIN.register(context -> collect(Minecraft.getInstance()));
    }

    private static void collect(Minecraft client) {
        highlighted.clear();
        ModConfig cfg = ModConfig.get();
        if (!cfg.highlightEnabled || client.level == null || client.player == null) {
            return;
        }
        LocalPlayer self = client.player;
        ClientLevel level = client.level;
        boolean night = isNight(level);
        if (cfg.showNightOnly && !night) {
            return;
        }
        if (cfg.showDayOnly && night) {
            return;
        }
        for (Entity entity : level.entitiesForRendering()) {
            if (!(entity instanceof LivingEntity living) || living == self || living.isSpectator()) {
                continue;
            }
            if (living.distanceToSqr(self) > cfg.maxHighlightDistance * cfg.maxHighlightDistance) {
                continue;
            }
            boolean isPlayer = living instanceof Player;
            if (isPlayer && !cfg.highlightPlayers) {
                continue;
            }
            if (!isPlayer && !cfg.highlightMobs) {
                continue;
            }
            if (living.isInvisible() && !cfg.highlightInvisibility) {
                continue;
            }
            if (living.isCrouching() && !cfg.highlightCrouching) {
                continue;
            }
            highlighted.add(living);
        }
    }

    private static boolean isNight(Level level) {
        long dayTime = level.getDayTime() % 24000L;
        return dayTime > 12542L && dayTime < 23459L;
    }

    public static List<LivingEntity> getHighlighted() {
        return highlighted;
    }
}
