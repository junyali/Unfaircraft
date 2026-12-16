package io.github.junyali.unfaircraft.feature.world;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;

public final class SaplingDeath {
	public static final UnfairFeature FEATURE = UnfairFeature.of("world", "sapling_death", "Saplings may die instead of growing");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.005, "Chance (0-1) per random tick for a sapling to turn into a dead bush");

	public static boolean onRandomTick(ServerLevel level, BlockPos blockPos, RandomSource random) {
		if (!FEATURE.enabled()) {
			return false;
		}

		if (random.nextFloat() < CHANCE.get().floatValue()) {
			level.setBlock(blockPos, Blocks.DEAD_BUSH.defaultBlockState(), 3);
			return true;
		}

		return false;
	}
}
