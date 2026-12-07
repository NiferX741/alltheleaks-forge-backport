package dev.uncandango.alltheleaks.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public class MinecraftMixin {
    @Inject(method = "updateLevelInEngines", at = @At("TAIL"))
    private void atl$clearPickedEntities(ClientLevel level, CallbackInfo ci) {
        Minecraft minecraft = (Minecraft) (Object) this;
        minecraft.crosshairPickEntity = null;
        minecraft.hitResult = null;
    }
}
