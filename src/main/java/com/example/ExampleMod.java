package com.example;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExampleMod implements ModInitializer {
	public static final String MOD_ID = "modid";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ArcaneBlocks.register();
		ArcaneItems.register();
		ArcaneItemGroups.register();
		LOGGER.info("Mythic Frontier loaded with massive vanilla-texture fantasy content.");
	}
}
