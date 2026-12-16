package io.github.junyali.unfaircraft.feature.player;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public final class FallDamage {
	public static final UnfairFeature FEATURE = UnfairFeature.of("player", "fall_damage", "Falls hurt more");
	private static final Option<Double> MIN_DISTANCE = FEATURE.range("min_distance", 1.5, 0.0, 256.0, "Falls longer than this many blocks are multiplied");
	private static final Option<Double> MULTIPLIER = FEATURE.range("multiplier", 3.0, 1.0, 100.0, "Multiplier for the fall distance used to work out damage");

	public static float modifyDistance(LivingEntity entity, float fallDistance) {
		if (!FEATURE.enabled()) {
			return fallDistance;
		}

		if (!(entity instanceof Player player)) {
			return fallDistance;
		}

		if (fallDistance > MIN_DISTANCE.get().floatValue()) {
			return fallDistance * MULTIPLIER.get().floatValue();
		}

		return fallDistance;
	}
}
