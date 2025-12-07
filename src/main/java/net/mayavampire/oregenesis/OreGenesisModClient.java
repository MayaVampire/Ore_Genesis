package net.mayavampire.oregenesis;

import net.mayavampire.oregenesis.init.OreGenesisModBlocksRenderers;
import net.mayavampire.oregenesis.init.OreGenesisModArmorModels;

import net.fabricmc.api.Environment;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.ClientModInitializer;

@Environment(EnvType.CLIENT)
public class OreGenesisModClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// Start of user code block mod constructor
		// End of user code block mod constructor
		OreGenesisModBlocksRenderers.clientLoad();
		OreGenesisModArmorModels.clientLoad();
		// Start of user code block mod init
		// End of user code block mod init
	}
	// Start of user code block mod methods
	// End of user code block mod methods
}