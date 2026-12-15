package io.github.junyali.unfaircraft.feature.mining;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public final class CaveIn {
	private static final int SCAN_HEIGHT = 16;

	public static void onBlockDestroyed(ServerLevel level, BlockPos blockPos) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.BLOCK.enabled)) {
			return;
		}

		if (blockPos.getY() < 32) {
			if (level.getRandom().nextFloat() < UnfaircraftConfig.BLOCK.caveInChance.get().floatValue()) {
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
