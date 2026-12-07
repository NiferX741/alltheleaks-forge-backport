package dev.uncandango.alltheleaks;

import net.minecraft.entity.LivingEntity;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Vanilla-only backport of AllTheLeaks for Forge 1.16.5.
 * Original mod by Uncandango, MIT licensed.
 */
@Mod(AllTheLeaks.MOD_ID)
public final class AllTheLeaks {
    public static final String MOD_ID = "alltheleaks";
    public static final Logger LOGGER = LogManager.getLogger();

    public AllTheLeaks() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::setup);
        MinecraftForge.EVENT_BUS.addListener(this::clearLastDamageSource);
    }

    private void setup(FMLCommonSetupEvent event) {
        LOGGER.info("AllTheLeaks 1.16.5 vanilla fixes loaded");
    }

    private void clearLastDamageSource(LivingEvent.LivingUpdateEvent event) {
        LivingEntity entity = event.getEntityLiving();
        if (entity.tickCount % 41 == 0) {
            entity.getLastDamageSource();
        }
    }
}
