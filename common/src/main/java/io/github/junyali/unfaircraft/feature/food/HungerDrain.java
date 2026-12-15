package io.github.junyali.unfaircraft.feature.food;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;

public final class HungerDrain {
	public static float modifyExhaustion(float exhaustion) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.FOOD_DATA.enabled)) {
			return exhaustion;
		}

		float multiplier = UnfaircraftConfig.FOOD_DATA.exhaustionMultiplier.get().floatValue();
		return exhaustion * multiplier;
	}
}
