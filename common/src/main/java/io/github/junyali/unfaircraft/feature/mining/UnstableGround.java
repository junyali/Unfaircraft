package io.github.junyali.unfaircraft.feature.mining;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;

public final class UnstableGround {
	public static void tick(Player self) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.PLAYER.enabled)) {
			return;
		}

		if (self.level().isClientSide()) {
			return;
		}

		if (!self.onGround()) {
			return;
		}

		double horizontalSpeed = self.getDeltaMovement().horizontalDistanceSqr();
		if (horizontalSpeed < 0.0001) {
			return;
		}

		if (self.getRandom().nextFloat() < UnfaircraftConfig.PLAYER.groundBreakChance.get().floatValue()) {
			BlockPos below = self.blockPosition().below();
			BlockState state = self.level().getBlockState(below);

			if (state.isAir()) {
				return;
			}

			if (state.getFluidState().isEmpty()) {
				return;
			}

			if (state.getDestroySpeed(self.level(), below) < 0) {
				return;
			}

			self.level().destroyBlock(below, true);
		}
	}
}
