package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.AbstractSkeleton;

public final class SkeletonBuff {
	public static double modifyInaccuracy(double inaccuracy) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.SKELETON.enabled)) {
			return inaccuracy;
		}

		return inaccuracy / UnfaircraftConfig.SKELETON.accuracyMultiplier.get().floatValue();
	}

	public static int modifyAttackTime(Mob mob, int attackTime) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.SKELETON.enabled)) {
			return attackTime;
		}

		if (!(mob instanceof AbstractSkeleton)) {
			return attackTime;
		}

		if (attackTime > 0) {
			int speedIncrease = UnfaircraftConfig.SKELETON.attackSpeedIncrease.get();
			return Math.max(0, attackTime - speedIncrease);
		}

		return attackTime;
	}
}
