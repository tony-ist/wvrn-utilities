package tony.wvrnutilities;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import tony.wvrnutilities.command.ThatSelectCommand;

public class WvrnUtilities implements ModInitializer {
	public static final String MOD_ID = "wvrn-utilities";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Hello Fabric world!");

		WvrnUtilitiesConfig.load();
		// ThatSelectCommand uses WorldEdit classes, so it must not even be loaded when WorldEdit is missing.
		if (FabricLoader.getInstance().isModLoaded("worldedit")) {
			ThatSelectCommand.register();
		} else {
			LOGGER.info("WorldEdit not found, //that is disabled");
		}
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
