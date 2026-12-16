package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;

public final class MobDetection {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mob", "mob_detection", "Mobs notice players from further away");
	private static final Option<Double> RANGE_MULTIPLIER = FEATURE.range("range_multiplier", 4.0, 1.0, 64.0, "Multiplier for mob detection range");

	public static int modifyRange(int originalRange) {
		if (!FEATURE.enabled()) {
			return originalRange;
		}

		return (int) (originalRange * RANGE_MULTIPLIER.get().floatValue());
	}
}
