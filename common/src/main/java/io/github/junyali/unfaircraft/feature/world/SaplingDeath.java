package io.github.junyali.unfaircraft.feature.world;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;

public final class SaplingDeath {
	public static boolean onRandomTick(ServerLevel level, BlockPos blockPos, RandomSource random) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.SAPLING.enabled)) {
			return false;
		}

		if (random.nextFloat() < UnfaircraftConfig.SAPLING.deathChance.get().floatValue()) {
			level.setBlock(blockPos, Blocks.DEAD_BUSH.defaultBlockState(), 3);
			return true;
		}

		return false;
	}
}
