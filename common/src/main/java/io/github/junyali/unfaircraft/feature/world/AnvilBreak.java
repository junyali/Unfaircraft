package io.github.junyali.unfaircraft.feature.world;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public final class AnvilBreak {
	public static final UnfairFeature FEATURE = UnfairFeature.of("world", "anvil_break", "Anvils may break in one use");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.1, "Chance (0-1) for an anvil to break when its result is taken");

	public static void onTake(Player player) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (Math.random() < CHANCE.get().floatValue()) {
			if (player.level() instanceof ServerLevel serverLevel) {
				BlockPos playerPos = player.blockPosition();
				for (int x = -2; x <= 2; x++) {
					for (int y = -1; y <= 1; y++) {
						for (int z = -2; z <= 2; z++) {
							BlockPos checkPos = playerPos.offset(x, y, z);
							BlockState state = serverLevel.getBlockState(checkPos);

							if (state.getBlock() instanceof AnvilBlock) {
								serverLevel.setBlockAndUpdate(checkPos, Blocks.AIR.defaultBlockState());
								serverLevel.playSound(null, checkPos, SoundEvents.ANVIL_DESTROY, SoundSource.BLOCKS, 1.0f, serverLevel.random.nextFloat() * 0.1f + 0.9f);
								return;
							}
						}
					}
				}
			}
		}
	}
}
