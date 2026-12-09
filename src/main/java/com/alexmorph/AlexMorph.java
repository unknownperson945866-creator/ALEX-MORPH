package com.alexmorph;

import com.alexmorph.core.MorphRegistry;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class AlexMorph implements ModInitializer {
    public static final String MOD_ID = "alexmorph";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        MorphRegistry.registerBuiltIns();
        LOGGER.info("ALEX MORPH foundation initialized.");
    }
}
