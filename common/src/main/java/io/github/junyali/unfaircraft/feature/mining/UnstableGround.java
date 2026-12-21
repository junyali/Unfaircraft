package io.github.junyali.unfaircraft.feature.mining;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;

public final class UnstableGround {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mining", "unstable_ground", "The ground may break under moving players");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.0003, "Chance (0-1) per tick for the block under a moving player to break");

	public static void tick(Player self) {
		if (!FEATURE.enabled()) {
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

		if (self.getRandom().nextFloat() < CHANCE.get().floatValue()) {
			BlockPos below = self.blockPosition().below();
			BlockState state = self.level().getBlockState(below);

			if (state.isAir()) {
				return;
			}

			if (!state.getFluidState().isEmpty()) {
				return;
			}

			if (state.getDestroySpeed(self.level(), below) < 0) {
				return;
			}

			self.level().destroyBlock(below, true);
		}
	}
}
