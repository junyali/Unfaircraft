package io.github.junyali.unfaircraft.feature.world;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AbstractFurnaceBlock;
import net.minecraft.world.level.block.state.BlockState;

public final class FurnaceExplosion {
	public static final UnfairFeature FEATURE = UnfairFeature.of("world", "furnace_explosion", "Furnaces left running may explode");
	private static final Option<Integer> THRESHOLD = FEATURE.range("threshold", 6000, 0, 72000, "Ticks a furnace can stay lit before it may explode");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.002, "Chance (0-1) per tick for an overheated furnace to explode");

	public static int tick(Level level, BlockPos pos, BlockState state, int continuousCookTime) {
		if (!FEATURE.enabled()) {
			return continuousCookTime;
		}

		if (level.isClientSide()) {
			return continuousCookTime;
		}

		if (!state.getValue(AbstractFurnaceBlock.LIT)) {
			return 0;
		}

		continuousCookTime++;

		int threshold = THRESHOLD.get();
		if (continuousCookTime >= threshold) {
			if (level.getRandom().nextFloat() < CHANCE.get().floatValue()) {
				continuousCookTime = 0;
				level.explode(
						null,
						pos.getX() + 0.5,
						pos.getY() + 0.5,
						pos.getZ() + 0.5,
						3.0f,
						Level.ExplosionInteraction.BLOCK
				);
			} else {
				if (level instanceof ServerLevel serverLevel) {
					int overThreshold = continuousCookTime - threshold;
					int particleCount = Math.min(1 + (overThreshold / 20), 10);
					for (int i = 0; i < particleCount; i++) {
						double offsetX = (level.getRandom().nextDouble() - 0.5) * 0.5;
						double offsetZ = (level.getRandom().nextDouble() - 0.5) * 0.5;
						double velocityY = 0.05 + (level.getRandom().nextDouble() * 0.5);
						serverLevel.sendParticles(
								ParticleTypes.LARGE_SMOKE,
								pos.getX() + 0.5 + offsetX,
								pos.getY() + 1.0,
								pos.getZ() + 0.5 + offsetZ,
								1,
								0.0,
								velocityY,
								0.0,
								0.01
						);
					}
				}
			}
		}

		return continuousCookTime;
	}
}
