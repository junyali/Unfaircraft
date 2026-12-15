package io.github.junyali.unfaircraft.feature.combat;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.world.level.Level;

public final class ShieldFail {
	public static boolean onUse(Level level) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.SHIELD.enabled)) {
			return false;
		}

		if (level.isClientSide) {
			return false;
		}

		return level.random.nextFloat() < UnfaircraftConfig.SHIELD.failChance.get().floatValue();
	}
}
