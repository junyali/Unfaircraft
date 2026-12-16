package io.github.junyali.unfaircraft.feature.world;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.Blocks;

public final class AnvilBreak {
	public static final UnfairFeature FEATURE = UnfairFeature.of("world", "anvil_break", "Anvils may break in one use");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.1, "Chance (0-1) for an anvil to break when its result is taken");

	public static void onTake(Player player, ContainerLevelAccess access) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (player.getRandom().nextFloat() < CHANCE.get().floatValue()) {
			access.execute((level, blockPos) -> {
				if (level.getBlockState(blockPos).getBlock() instanceof AnvilBlock) {
					level.setBlockAndUpdate(blockPos, Blocks.AIR.defaultBlockState());
					level.playSound(null, blockPos, SoundEvents.ANVIL_DESTROY, SoundSource.BLOCKS, 1.0f, level.random.nextFloat() * 0.1f + 0.9f);
				}
			});
		}
	}
}
