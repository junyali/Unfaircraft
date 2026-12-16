package io.github.junyali.unfaircraft.feature.world;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;

public final class FarmlandRevert {
	public static final UnfairFeature FEATURE = UnfairFeature.of("world", "farmland_revert", "Farmland may turn back into dirt");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.005, "Chance (0-1) per random tick for farmland to turn into dirt and lose its crop");

	public static void onRandomTick(ServerLevel level, BlockPos blockPos, RandomSource random) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (random.nextFloat() < CHANCE.get().floatValue()) {
			level.setBlock(blockPos, Blocks.DIRT.defaultBlockState(), 3);

			BlockPos abovePos = blockPos.above();
			BlockState aboveState = level.getBlockState(abovePos);
			if (aboveState.getBlock() instanceof CropBlock) {
				level.destroyBlock(abovePos, false);
			}
		}
	}
}
