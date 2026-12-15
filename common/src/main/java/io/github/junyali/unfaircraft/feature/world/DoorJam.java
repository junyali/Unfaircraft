package io.github.junyali.unfaircraft.feature.world;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.world.level.Level;

public final class DoorJam {
	public static boolean onUse(Level level) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.DOOR.enabled)) {
			return false;
		}

		if (level.isClientSide()) {
			return false;
		}

		return level.getRandom().nextFloat() < UnfaircraftConfig.DOOR.jamChance.get().floatValue();
	}
}
