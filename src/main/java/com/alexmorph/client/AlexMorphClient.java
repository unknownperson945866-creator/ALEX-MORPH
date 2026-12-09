package com.alexmorph.client;

import com.alexmorph.AlexMorph;
import net.fabricmc.api.ClientModInitializer;

public final class AlexMorphClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        AlexMorph.LOGGER.info("ALEX MORPH client systems initialized.");
    }
}
