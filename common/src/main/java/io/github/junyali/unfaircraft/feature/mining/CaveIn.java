package io.github.junyali.unfaircraft.feature.mining;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public final class CaveIn {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mining", "cave_in", "Mining deep underground may cause a cave-in");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.05, "Chance (0-1) for breaking a block below Y 32 to bring down the ceiling");

	private static final int SCAN_HEIGHT = 16;

	public static void onBlockDestroyed(ServerLevel level, BlockPos blockPos) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (blockPos.getY() < 32) {
			if (level.getRandom().nextFloat() < CHANCE.get().floatValue()) {
				int radius = 3;
				for (int x = -radius; x <= radius; x++) {
					for (int z = -radius; z <= radius; z++) {
						for (int y = 1; y <= SCAN_HEIGHT; y++) {
							BlockPos target = blockPos.offset(x, y, z);
							BlockState state = level.getBlockState(target);
							if (state.isAir() || !state.getFluidState().isEmpty()) continue;
							if (state.getDestroySpeed(level, target) < 0) continue;
							level.removeBlock(target, false);
							FallingBlockEntity fallingBlockEntity = FallingBlockEntity.fall(level, target, state);
							level.addFreshEntity(fallingBlockEntity);
						}
					}
				}
			}
		}
	}
}
