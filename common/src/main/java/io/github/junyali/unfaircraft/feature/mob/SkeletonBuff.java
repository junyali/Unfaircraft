package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;

public final class SkeletonBuff {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mob", "skeleton_buff", "Skeletons shoot faster and straighter");
	private static final Option<Double> ACCURACY_MULTIPLIER = FEATURE.range("accuracy_multiplier", 0.1, 0.01, 1.0, "Multiplier for skeleton aim spread, lower = more accurate");
	private static final Option<Integer> ATTACK_SPEED_INCREASE = FEATURE.range("attack_speed_increase", 2, 0, 10, "Extra ticks taken off the skeleton attack cooldown every tick");

	public static float modifyInaccuracy(float inaccuracy) {
		if (!FEATURE.enabled()) {
			return inaccuracy;
		}

		return inaccuracy * ACCURACY_MULTIPLIER.get().floatValue();
	}

	public static int modifyAttackInterval(int attackInterval) {
		if (!FEATURE.enabled()) {
			return attackInterval;
		}

		return attackInterval / (1 + ATTACK_SPEED_INCREASE.get());
	}
}
