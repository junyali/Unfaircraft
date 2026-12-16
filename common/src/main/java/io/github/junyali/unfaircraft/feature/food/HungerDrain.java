package io.github.junyali.unfaircraft.feature.food;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;

public final class HungerDrain {
	public static final UnfairFeature FEATURE = UnfairFeature.of("food", "hunger_drain", "Natural regeneration costs more hunger");
	private static final Option<Double> MULTIPLIER = FEATURE.range("multiplier", 3.0, 1.0, 10.0, "Multiplier for the exhaustion natural regeneration causes");

	public static float modifyExhaustion(float exhaustion) {
		if (!FEATURE.enabled()) {
			return exhaustion;
		}

		float multiplier = MULTIPLIER.get().floatValue();
		return exhaustion * multiplier;
	}
}
