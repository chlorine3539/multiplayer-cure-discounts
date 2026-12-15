package dev.chlorine3539.multiplayervillagerdiscounts;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class MultiplayerVillagerDiscounts implements ModInitializer {
    public static final String MOD_ID = "multiplayervillagerdiscounts";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Multiplayer Villager Discounts initialized.");
    }
}
