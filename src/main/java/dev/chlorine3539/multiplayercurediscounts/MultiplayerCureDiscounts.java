package dev.chlorine3539.multiplayercurediscounts;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MultiplayerCureDiscounts implements ModInitializer {
    public static final String MOD_ID = "multiplayercurediscounts";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Multiplayer Cure Discounts initialized.");
    }
}
