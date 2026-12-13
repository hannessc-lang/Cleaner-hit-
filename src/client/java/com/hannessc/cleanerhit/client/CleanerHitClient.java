package com.hannessc.cleanerhit.client;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CleanerHitClient implements ClientModInitializer {
	public static final String MOD_ID = "cleanerhit";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitializeClient() {
		CleanerHitConfig.load();
		LOGGER.info("Cleaner Hit geladen (enabled={})", CleanerHitConfig.enabled);
	}
}
