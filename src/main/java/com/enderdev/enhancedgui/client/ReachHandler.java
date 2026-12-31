package com.enderdev.enhancedgui.client;

import com.enderdev.enhancedgui.ModConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/** Utilities for the extended block and entity picking range (up to 10 blocks). */
public final class ReachHandler {
    private ReachHandler() {
    }

    /** Re-runs the camera clip with the configured max range; returns the hit or null. */
    public static HitResult pickExtended(LocalPlayer player, double range) {
        Minecraft client = Minecraft.getInstance();
        ClientLevel level = client.level;
        if (level == null) {
            return null;
        }
        Vec3 eye = player.getEyePosition();
        Vec3 dir = player.getViewVector(1.0F);
        Vec3 end = eye.add(dir.scale(range));
        BlockHitResult hit = level.clip(new ClipContext(eye, end, ClipContext.Block.OUTLINE, ClipContext.Fluid.NONE, player));
        return hit.getType() == HitResult.Type.BLOCK ? hit : null;
    }
}
