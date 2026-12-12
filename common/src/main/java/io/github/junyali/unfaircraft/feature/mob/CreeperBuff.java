package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;

public final class CreeperBuff {
	public static int tickFuse(int swell, int maxSwell) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.CREEPER.enabled)) {
			return swell;
		}

		if (swell > 0) {
			float fuseSpeedMultiplier = UnfaircraftConfig.CREEPER.fuseSpeedMultiplier.get().floatValue();
			int additionalTicks = (int) Math.ceil(fuseSpeedMultiplier - 1.0f);

			swell += additionalTicks;

			if (swell >= maxSwell) {
				swell = maxSwell;
			}
		}

		return swell;
	}

	public static float modifyExplosionRadius(float originalRadius) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.CREEPER.enabled)) {
			return originalRadius;
		}

		return originalRadius * UnfaircraftConfig.CREEPER.explosionRadiusMultiplier.get().floatValue();
	}
}
