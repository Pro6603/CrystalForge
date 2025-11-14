package de.pro.crystalforge;

import de.pro.crystalforge.block.ModBlocks;
import de.pro.crystalforge.item.ModItemGroups;
import de.pro.crystalforge.item.ModItems;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CrystalForge implements ModInitializer {
	public static final String MOD_ID = "crystalforge";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {

		ModItemGroups.registerItemGroups();

		ModItems.registerModItems();
		ModBlocks.registerModBlocks();

	}
}