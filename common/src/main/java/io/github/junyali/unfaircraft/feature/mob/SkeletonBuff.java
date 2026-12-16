package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.AbstractSkeleton;

public final class SkeletonBuff {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mob", "skeleton_buff", "Skeletons shoot faster and straighter");
	private static final Option<Double> ACCURACY_MULTIPLIER = FEATURE.range("accuracy_multiplier", 0.1, 0.01, 1.0, "Multiplier for skeleton aim spread, lower = more accurate");
	private static final Option<Integer> ATTACK_SPEED_INCREASE = FEATURE.range("attack_speed_increase", 2, 0, 10, "Extra ticks taken off the skeleton attack cooldown every tick");

	public static double modifyInaccuracy(double inaccuracy) {
		if (!FEATURE.enabled()) {
			return inaccuracy;
		}

		return inaccuracy / ACCURACY_MULTIPLIER.get().floatValue();
	}

	public static int modifyAttackTime(Mob mob, int attackTime) {
		if (!FEATURE.enabled()) {
			return attackTime;
		}

		if (!(mob instanceof AbstractSkeleton)) {
			return attackTime;
		}

		if (attackTime > 0) {
			int speedIncrease = ATTACK_SPEED_INCREASE.get();
			return Math.max(0, attackTime - speedIncrease);
		}

		return attackTime;
	}
}
