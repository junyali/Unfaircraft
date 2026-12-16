package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Monster;

public final class DaylightSpawns {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mob", "daylight_spawns", "Hostile mobs may spawn in daylight");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.02, "Chance (0-1) for a hostile mob to spawn where the rules would not allow it");

	public static boolean forceSpawn(Mob self) {
		if (!FEATURE.enabled()) {
			return false;
		}

		if (!(self instanceof Monster)) {
			return false;
		}

		return self.getRandom().nextFloat() < CHANCE.get().floatValue();
	}
}
