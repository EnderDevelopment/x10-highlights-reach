package com.enderdev.enhancedgui.mixin;

import com.enderdev.enhancedgui.ModConfig;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.phys.AABB;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(Entity.class)
public class EntityDimensionsMixin {

    @Redirect(
            method = "makeBoundingBox",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/EntityDimensions;makeBoundingBox(DDD)Lnet/minecraft/world/phys/AABB;"
            )
    )
    private AABB enhancedgui$enlargeHitbox(EntityDimensions dimensions, double x, double y, double z) {
        ModConfig config = ModConfig.get();
        Entity self = (Entity) (Object) this;
        AABB box = dimensions.makeBoundingBox(x, y, z);
        if (config.hitboxEnabled && config.hitboxScale > 1.0 && self instanceof net.minecraft.world.entity.LivingEntity && !(self instanceof net.minecraft.world.entity.player.Player)) {
            double cx = box.getCenter().x;
            double cz = box.getCenter().z;
            double cy = box.getCenter().y;
            double hw = box.getXsize() / 2.0 * config.hitboxScale;
            double hh = box.getYsize() / 2.0 * config.hitboxScale;
            return new AABB(cx - hw, cy - hh, cz - hw, cx + hw, cy + hh, cz + hw);
        }
        return box;
    }
}
