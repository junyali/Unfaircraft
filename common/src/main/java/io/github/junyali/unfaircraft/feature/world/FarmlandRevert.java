package io.github.junyali.unfaircraft.feature.world;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;

public final class FarmlandRevert {
	public static void onRandomTick(ServerLevel level, BlockPos blockPos, RandomSource random) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.FARMLAND.enabled)) {
			return;
		}

		if (random.nextFloat() < UnfaircraftConfig.FARMLAND.revertChance.get().floatValue()) {
			level.setBlock(blockPos, Blocks.DIRT.defaultBlockState(), 3);

			BlockPos abovePos = blockPos.above();
			BlockState aboveState = level.getBlockState(abovePos);
			if (aboveState.getBlock() instanceof CropBlock) {
				level.destroyBlock(abovePos, false);
			}
		}
	}
}
