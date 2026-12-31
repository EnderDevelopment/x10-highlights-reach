package com.enderdev.enhancedgui.mixin;

import com.enderdev.enhancedgui.ModConfig;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Extends the block and entity interaction range of the local player. */
@Mixin(Entity.class)
public class InteractionRangeMixin {

    @Inject(method = "blockInteractionRange", at = @At("TAIL"), cancellable = true)
    private void enhancedgui$blockInteractionRange(CallbackInfoReturnable<Double> cir) {
        ModConfig cfg = ModConfig.get();
        if (cfg.rangeEnabled) {
            cir.setReturnValue(Math.max(cir.getReturnValue(), cfg.clampRange(cfg.blockRange)));
        }
    }

    @Inject(method = "entityInteractionRange", at = @At("TAIL"), cancellable = true)
    private void enhancedgui$entityInteractionRange(CallbackInfoReturnable<Double> cir) {
        ModConfig cfg = ModConfig.get();
        if (cfg.rangeEnabled) {
            cir.setReturnValue(Math.max(cir.getReturnValue(), cfg.clampRange(cfg.entityRange)));
        }
    }
}
