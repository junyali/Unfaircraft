package io.github.junyali.unfaircraft;

import io.github.junyali.unfaircraft.config.FabricConfig;
import net.fabricmc.api.ModInitializer;

public class UnfaircraftFabric implements ModInitializer {
	@Override
	public void onInitialize() {
		FabricConfig.init();
	}
}
