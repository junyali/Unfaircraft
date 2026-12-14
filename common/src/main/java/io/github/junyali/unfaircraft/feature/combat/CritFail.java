package io.github.junyali.unfaircraft.feature.combat;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.world.entity.player.Player;

public final class CritFail {
	public static boolean onAttack(Player player) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.PLAYER.enabled)) {
			return false;
		}

		boolean isCritical = player.getAttackStrengthScale(0.5f) > 0.9f &&
				player.fallDistance > 0.0f &&
				!player.onGround() &&
				!player.onClimbable() &&
				!player.isInWater() &&
				!player.isPassenger();

		if (isCritical) {
			return player.level().random.nextFloat() < UnfaircraftConfig.PLAYER.critFailChance.get().floatValue();
		}

		return false;
	}
}
