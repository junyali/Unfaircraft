package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;

public final class CreeperBuff {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mob", "creeper_buff", "Creepers fuse faster and explode harder");
	private static final Option<Double> FUSE_SPEED_MULTIPLIER = FEATURE.range("fuse_speed_multiplier", 5.0, 1.0, 10.0, "Multiplier for creeper fuse speed");
	private static final Option<Double> EXPLOSION_RADIUS_MULTIPLIER = FEATURE.range("explosion_radius_multiplier", 1.5, 1.0, 100.0, "Multiplier for creeper explosion radius");

	public static int tickFuse(int swell, int maxSwell) {
		if (!FEATURE.enabled()) {
			return swell;
		}

		if (swell > 0) {
			float fuseSpeedMultiplier = FUSE_SPEED_MULTIPLIER.get().floatValue();
			int additionalTicks = (int) Math.ceil(fuseSpeedMultiplier - 1.0f);

			swell += additionalTicks;

			if (swell >= maxSwell) {
				swell = maxSwell;
			}
		}

		return swell;
	}

	public static float modifyExplosionRadius(float originalRadius) {
		if (!FEATURE.enabled()) {
			return originalRadius;
		}

		return originalRadius * EXPLOSION_RADIUS_MULTIPLIER.get().floatValue();
	}
}
