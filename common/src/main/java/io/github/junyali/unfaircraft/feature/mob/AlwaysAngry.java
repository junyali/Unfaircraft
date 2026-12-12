package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public final class AlwaysAngry {
	public static boolean isAngryAt(LivingEntity target) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.MOB.hostileRegardlessEnabled)) {
			return false;
		}

		return target instanceof Player;
	}
}
