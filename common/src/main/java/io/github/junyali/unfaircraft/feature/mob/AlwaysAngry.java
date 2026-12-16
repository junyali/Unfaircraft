package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public final class AlwaysAngry {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mob", "always_angry", "Neutral mobs are always angry at players");

	public static boolean isAngryAt(LivingEntity target) {
		if (!FEATURE.enabled()) {
			return false;
		}

		return target instanceof Player;
	}
}
