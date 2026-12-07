package dev.uncandango.alltheleaks.mixin;

import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ResourceLocation.class)
public class ResourceLocationMixin {
    @Shadow
    @Final
    @Mutable
    protected String namespace;

    @Shadow
    @Final
    @Mutable
    protected String path;

    @Inject(method = "<init>([Ljava/lang/String;)V", at = @At("RETURN"))
    private void atl$internArray(String[] parts, CallbackInfo ci) {
        this.namespace = this.namespace.intern();
        this.path = this.path.intern();
    }

    @Inject(method = "<init>(Ljava/lang/String;Ljava/lang/String;Lnet/minecraft/resources/ResourceLocation$ForgeDummy;)V", at = @At("RETURN"))
    private void atl$internForge(String namespace, String path, Object dummy, CallbackInfo ci) {
        this.namespace = namespace.intern();
        this.path = path.intern();
    }
}
