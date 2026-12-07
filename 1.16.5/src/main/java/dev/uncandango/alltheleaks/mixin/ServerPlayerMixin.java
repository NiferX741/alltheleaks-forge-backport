package dev.uncandango.alltheleaks.mixin;

import com.mojang.authlib.GameProfile;
import net.minecraft.entity.player.ServerPlayerEntity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.management.PlayerInteractionManager;
import net.minecraft.world.server.ServerWorld;
import net.minecraftforge.common.util.FakePlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayerEntity.class)
public class ServerPlayerMixin {
    @Inject(method = "<init>", at = @At("TAIL"))
    private void atl$fakePlayerStopAdvancements(MinecraftServer server, ServerWorld world, GameProfile profile, PlayerInteractionManager interactionManager, CallbackInfo ci) {
        if ((Object) this instanceof FakePlayer) {
            ((ServerPlayerEntity) (Object) this).getAdvancements().stopListening();
        }
    }
}
