package dev.uncandango.alltheleaks.mixin;

import net.minecraft.client.renderer.entity.EnderDragonRenderer;
import net.minecraft.entity.boss.dragon.EnderDragonEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(EnderDragonRenderer.EnderDragonModel.class)
public interface EnderDragonModelAccessor {
    @Mutable
    @Accessor("entity")
    void atl$setEntity(EnderDragonEntity dragon);
}
