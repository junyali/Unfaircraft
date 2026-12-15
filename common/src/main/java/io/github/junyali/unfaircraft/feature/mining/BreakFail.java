package io.github.junyali.unfaircraft.feature.mining;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.server.level.ServerLevel;

public final class BreakFail {
	public static boolean onDestroyBlock(ServerLevel level) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.BLOCK_INTERACTION.enabled)) {
			return false;
		}

		return level.random.nextFloat() < UnfaircraftConfig.BLOCK_INTERACTION.breakFailChance.get().floatValue();
	}
}
