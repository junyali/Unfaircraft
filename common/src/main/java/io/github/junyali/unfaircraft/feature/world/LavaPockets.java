package io.github.junyali.unfaircraft.feature.world;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.level.levelgen.LegacyRandomSource;
import net.minecraft.world.level.levelgen.WorldgenRandom;
import net.minecraft.world.level.material.Fluids;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class LavaPockets {
	public static final UnfairFeature FEATURE = UnfairFeature.of("world", "lava_pockets", "Extra lava pockets generate underground");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.25, "Chance (0-1) per chunk for a lava pocket to generate underground");

	private static final int MIN_Y = -58;
	private static final int MAX_Y = 20;
	// just something random to keep generation rolls separate from vanilla's carvers
	// LAVA in leetspeak hex because y not?
	private static final long SEED_SALT = 0x1A7AL;

	public static void onDecorate(WorldGenLevel level, ChunkAccess chunk) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (level.getLevel().dimension() != Level.OVERWORLD) {
			return;
		}

		ChunkPos chunkPos = chunk.getPos();
		WorldgenRandom random = new WorldgenRandom(new LegacyRandomSource(0L));
		random.setLargeFeatureSeed(level.getSeed() ^ SEED_SALT, chunkPos.x, chunkPos.z);
		if (random.nextFloat() >= CHANCE.get().floatValue()) {
			return;
		}

		BlockPos center = new BlockPos(
				chunkPos.getBlockX(4 + random.nextInt(8)),
				MIN_Y + random.nextInt(MAX_Y - MIN_Y + 1),
				chunkPos.getBlockZ(4 + random.nextInt(8))
		);

		Set<BlockPos> shape = new HashSet<>();
		int blobs = 2 + random.nextInt(2);
		// just some simple maths :3
		for (int i = 0; i < blobs; i++) {
			BlockPos blobCenter = center.offset(random.nextInt(3) - 1, random.nextInt(3) - 1, random.nextInt(3) - 1);
			float radius = 1.5f + random.nextFloat();
			for (BlockPos pos : BlockPos.betweenClosed(blobCenter.offset(-2, -2, -2), blobCenter.offset(2, 2, 2))) {
				if (pos.distSqr(blobCenter) <= radius * radius) {
					shape.add(pos.immutable());
				}
			}
		}

		List<BlockPos> sorted = shape.stream().sorted(Comparator.comparingInt(BlockPos::getY)).toList();
		for (BlockPos pos: sorted) {
			if (canPlace(level, pos)) {
				level.setBlock(pos, Blocks.LAVA.defaultBlockState(), 2);
				level.scheduleTick(pos, Fluids.LAVA, 0);
			}
		}
	}

	private static boolean canPlace(WorldGenLevel level, BlockPos pos) {
		BlockState state = level.getBlockState(pos);
		BlockPos below = pos.below();
		BlockState floor = level.getBlockState(below);
		boolean solidFloor = floor.isFaceSturdy(level, below, Direction.UP);

		if (state.is(BlockTags.BASE_STONE_OVERWORLD)) {
			return solidFloor || floor.getFluidState().is(FluidTags.LAVA);
		}

		return state.isAir() && solidFloor;
	}
}
