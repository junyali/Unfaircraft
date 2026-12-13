package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;

public final class MobDetection {
	public static int modifyRange(int originalRange) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.MOB_DETECTION.enabled)) {
			return originalRange;
		}

		return (int) (originalRange * UnfaircraftConfig.MOB_DETECTION.rangeMultiplier.get().floatValue());
	}
}
