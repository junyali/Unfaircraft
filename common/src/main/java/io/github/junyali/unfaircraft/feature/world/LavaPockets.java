package io.github.junyali.unfaircraft.feature.world;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;

public final class LavaPockets {
	public static final UnfairFeature FEATURE = UnfairFeature.of("world", "lava_pockets", "Extra lava pockets generate underground");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.8, "Chance (0-1) for extra lava pockets to generate in a chunk");

	private static boolean hasAdjacentSolidBlock(ChunkAccess chunkAccess, BlockPos blockPos) {
		BlockPos[] adjacentPositions = {
				blockPos.above(),
				blockPos.below(),
				blockPos.north(),
				blockPos.south(),
				blockPos.east(),
				blockPos.west()
		};

		for (BlockPos adjacentPos : adjacentPositions) {
			BlockState state = chunkAccess.getBlockState(adjacentPos);
			if (state.canOcclude() && !state.is(Blocks.BEDROCK)) {
				return true;
			}
		}

		return false;
	}

	private static boolean isValidLavaPosition(ChunkAccess chunkAccess, BlockPos blockPos) {
		BlockState state = chunkAccess.getBlockState(blockPos);
		return (state.isAir() || state.canBeReplaced()) && hasAdjacentSolidBlock(chunkAccess, blockPos);
	}

	private static void generateLavaPocket(ChunkAccess chunkAccess, BlockPos centre, RandomSource random, int size) {
		BlockState flowingLava = Blocks.LAVA.defaultBlockState().setValue(LiquidBlock.LEVEL, 0);

		int radiusSquared = size * size;
		for (int dx = -size; dx <= size; dx++) {
			for (int dz = -size; dz <= size; dz++) {
				for (int dy = -size; dy <= size; dy++) {
					int distSquared = dx * dx + dz * dz + dy * dy;

					if (distSquared <= radiusSquared && random.nextFloat() < 0.7f) {
						BlockPos lavaPos = centre.offset(dx, dz, dy);
						if (isValidLavaPosition(chunkAccess, lavaPos)) {
							chunkAccess.setBlockState(lavaPos, flowingLava, false);
						}
					}
				}
			}
		}
	}

	public static void onCarve(ChunkAccess chunkAccess, RandomSource random, ChunkPos chunkPos) {
		if (!FEATURE.enabled()) {
			return;
		}

		// js some random nums lol
		long chunkSeed = (long) chunkPos.x * 123456789L + (long) chunkPos.z * 987654321;
		RandomSource chunkRandom = RandomSource.create(chunkSeed);

		if (chunkRandom.nextFloat() < CHANCE.get().floatValue()) {
			int pocketCount = 1;
			if (random.nextFloat() < 0.3f) pocketCount = 2;
			if (random.nextFloat() < 0.1f) pocketCount = 3;

			for (int i = 0; i < pocketCount; i++) {
				int x = chunkPos.getMinBlockX() + random.nextInt(16);
				int z = chunkPos.getMinBlockZ() + random.nextInt(16);
				int y = random.nextInt(60) - 55;
				if (random.nextFloat() < 0.7f) {
					y = random.nextInt(40) - 50;
				}

				BlockPos centrePos = new BlockPos(x, y, z);

				int size;
				float sizeRoll = random.nextFloat();
				if (sizeRoll < 0.6f) {
					size = 1;
				} else if (sizeRoll < 0.9f) {
					size = 2;
				} else {
					size = 3;
				}

				if (isValidLavaPosition(chunkAccess, centrePos)) {
					generateLavaPocket(chunkAccess, centrePos, random, size);
				}
			}
		}
	}
}
