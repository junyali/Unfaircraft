package io.github.junyali.unfaircraft.platform;

import io.github.junyali.unfaircraft.Unfaircraft;
import io.github.junyali.unfaircraft.platform.services.IPlatformHelper;

import java.util.ServiceLoader;

public class Services {
	public static final IPlatformHelper PLATFORM = load(IPlatformHelper.class);

	public static <T> T load(Class<T> clazz) {
		final T loadedService = ServiceLoader.load(clazz)
				.findFirst()
				.orElseThrow(() -> new NullPointerException("Failed to load service for " + clazz.getName()));
		Unfaircraft.LOGGER.debug("Loaded {} for service {}", loadedService, clazz);
		return loadedService;
	}
}