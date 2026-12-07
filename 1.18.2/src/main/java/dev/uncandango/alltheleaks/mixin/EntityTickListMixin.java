package dev.uncandango.alltheleaks.mixin;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.entity.EntityTickList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Consumer;

/**
 * 1.18.2 keeps the previous active map in {@code passive} after an add/remove during iteration.
 * Clearing it drops those duplicate entity references. Same idea as the 1.20.1 fix, different bytecode.
 */
@Mixin(EntityTickList.class)
public class EntityTickListMixin {
    @Shadow
    private Int2ObjectMap<Entity> passive;

    @Inject(method = "forEach", at = @At("RETURN"))
    private void atl$clearPassive(Consumer<Entity> consumer, CallbackInfo ci) {
        this.passive.clear();
    }
}
