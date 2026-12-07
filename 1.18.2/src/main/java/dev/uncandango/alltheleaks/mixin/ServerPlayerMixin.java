package dev.uncandango.alltheleaks.mixin;

import com.mojang.authlib.GameProfile;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.common.util.FakePlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
public class ServerPlayerMixin {
    @Inject(method = "<init>", at = @At("TAIL"))
    private void atl$fakePlayerStopAdvancements(MinecraftServer server, ServerLevel level, GameProfile profile, CallbackInfo ci) {
        if ((Object) this instanceof FakePlayer) {
            ((ServerPlayer) (Object) this).getAdvancements().stopListening();
        }
    }
}
