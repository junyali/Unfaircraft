package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.ServerLevelAccessor;

public final class DaylightSpawns {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mob", "daylight_spawns", "Hostile mobs may spawn in daylight");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.02, "Chance (0-1) for a hostile mob to spawn where it is too bright, unless a torch or other block light reaches the spot");

	public static boolean forceSpawn(ServerLevelAccessor levelAccessor, BlockPos blockPos, RandomSource random) {
		if (!FEATURE.enabled()) {
			return false;
		}

		if (levelAccessor.getBrightness(LightLayer.BLOCK, blockPos) > 0) {
			return false;
		}

		return  random.nextFloat() < CHANCE.get().floatValue();
	}

	public static boolean ignoresBrightness(PathfinderMob mob) {
		return FEATURE.enabled() && mob instanceof Monster;
	}
}
