package io.github.junyali.unfaircraft.feature.player;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public final class FallDamage {
	public static float modifyDistance(LivingEntity entity, float fallDistance) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.PLAYER.enabled)) {
			return fallDistance;
		}

		if (!(entity instanceof Player player)) {
			return fallDistance;
		}

		if (fallDistance > UnfaircraftConfig.PLAYER.fallDamageDistance.get().floatValue()) {
			return fallDistance * UnfaircraftConfig.PLAYER.fallDamageMultiplier.get().floatValue();
		}

		return fallDistance;
	}
}
