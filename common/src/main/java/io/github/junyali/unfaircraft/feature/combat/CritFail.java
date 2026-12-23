package io.github.junyali.unfaircraft.feature.combat;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.entity.player.Player;

public final class CritFail {
	public static final UnfairFeature FEATURE = UnfairFeature.of("combat", "crit_fail", "Critical hits may fail");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.2, "Chance (0-1) for a critical hit to do nothing");

	public static boolean onAttack(Player player) {
		if (!FEATURE.enabled()) {
			return false;
		}

		if (player.level().isClientSide()) {
			return false;
		}

		boolean isCritical = player.getAttackStrengthScale(0.5f) > 0.9f &&
				player.fallDistance > 0.0f &&
				!player.onGround() &&
				!player.onClimbable() &&
				!player.isInWater() &&
				!player.isPassenger();

		if (isCritical) {
			return player.level().random.nextFloat() < CHANCE.get().floatValue();
		}

		return false;
	}
}
