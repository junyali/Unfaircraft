package io.github.junyali.unfaircraft.feature.mining;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.server.level.ServerLevel;

public final class BreakFail {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mining", "break_fail", "Breaking a block may fail");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.05, "Chance (0-1) for a broken block to come back");

	public static boolean onDestroyBlock(ServerLevel level) {
		if (!FEATURE.enabled()) {
			return false;
		}

		return level.random.nextFloat() < CHANCE.get().floatValue();
	}
}
