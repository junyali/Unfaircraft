package io.github.junyali.unfaircraft.feature.world;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.level.Level;

public final class DoorJam {
	public static final UnfairFeature FEATURE = UnfairFeature.of("world", "door_jam", "Doors may jam");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.2, "Chance (0-1) for a door to stay put when used");

	public static boolean onUse(Level level) {
		if (!FEATURE.enabled()) {
			return false;
		}

		if (level.isClientSide()) {
			return false;
		}

		return level.getRandom().nextFloat() < CHANCE.get().floatValue();
	}
}
