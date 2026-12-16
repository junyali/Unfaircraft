package io.github.junyali.unfaircraft;

import io.github.junyali.unfaircraft.config.NeoForgeConfig;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

@Mod(Unfaircraft.MOD_ID)
public class UnfaircraftNeoForge {
	public UnfaircraftNeoForge(IEventBus modEventBus, ModContainer modContainer) {
		modContainer.registerConfig(ModConfig.Type.SERVER, NeoForgeConfig.SPEC);
	}
}
