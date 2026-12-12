package io.github.junyali.unfaircraft;

import io.github.junyali.unfaircraft.config.NeoForgeConfig;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@Mod(Unfaircraft.MOD_ID)
public class UnfaircraftNeoForge {
	public UnfaircraftNeoForge(IEventBus modEventBus, ModContainer modContainer) {
		modContainer.registerConfig(ModConfig.Type.COMMON, NeoForgeConfig.SPEC, "unfaircraft.toml");
		modEventBus.addListener(this::registerNetworking);
	}

	private void registerNetworking(RegisterPayloadHandlersEvent event) {
		PayloadRegistrar payloadRegistrar = event.registrar(Unfaircraft.MOD_ID)
				.versioned("1.1.0");
	}
}
