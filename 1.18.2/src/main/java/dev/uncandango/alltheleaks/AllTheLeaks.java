package dev.uncandango.alltheleaks;

import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Vanilla backport of AllTheLeaks for Forge 1.18.2.
 * Original mod by Uncandango (MIT). Third-party 1.20.1 mixins are not included.
 */
@Mod(AllTheLeaks.MOD_ID)
public final class AllTheLeaks {
    public static final String MOD_ID = "alltheleaks";
    public static final Logger LOGGER = LoggerFactory.getLogger("AllTheLeaks");

    public AllTheLeaks() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::setup);
        MinecraftForge.EVENT_BUS.addListener(this::clearLastDamageSource);
    }

    private void setup(FMLCommonSetupEvent event) {
        LOGGER.info("AllTheLeaks 1.18.2 vanilla fixes loaded");
    }

    private void clearLastDamageSource(LivingEvent.LivingUpdateEvent event) {
        LivingEntity entity = event.getEntityLiving();
        if (entity.tickCount % 41 == 0) {
            entity.getLastDamageSource();
        }
    }
}
