package io.github.junyali.unfaircraft.feature.mining;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import io.github.junyali.unfaircraft.tag.UnfaircraftTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.level.block.state.BlockState;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

public final class VeinCollapse {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mining", "vein_collapse", "Ore veins may collapse when mined");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.05, "Chance (0-1) for mining an ore to destroy the rest of its vein");

	public static void onBlockDestroyed(ServerLevel level, ServerPlayer player, BlockPos blockPos, BlockState state) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (!state.is(UnfaircraftTags.ORES)) {
			return;
		}

		if (level.getRandom().nextFloat() < CHANCE.get().floatValue()) {
			Queue<BlockPos> queue = new LinkedList<>();
			Set<BlockPos> visited = new HashSet<>();

			queue.add(blockPos);
			visited.add(blockPos);
			int destroyed = 0;

			while (!queue.isEmpty() && destroyed < 16) {
				BlockPos current = queue.poll();
				for (Direction direction : Direction.values()) {
					BlockPos neighbour = current.relative(direction);
					if (visited.contains(neighbour)) continue;
					visited.add(neighbour);
					BlockState neighbourState = level.getBlockState(neighbour);
					if (!neighbourState.is(UnfaircraftTags.ORES)) continue;
					level.removeBlock(neighbour, false);
					level.levelEvent(LevelEvent.PARTICLES_DESTROY_BLOCK, neighbour, Block.getId(neighbourState));
					level.playSound(null, player.blockPosition(), SoundEvents.STONE_BREAK, SoundSource.BLOCKS, 1.0F, 0.0F);
					queue.add(neighbour);
					destroyed++;
				}
			}
		}
	}
}
