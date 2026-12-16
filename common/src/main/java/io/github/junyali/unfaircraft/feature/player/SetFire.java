package io.github.junyali.unfaircraft.feature.player;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public final class SetFire {
	public static final UnfairFeature FEATURE = UnfairFeature.of("player", "set_fire", "Standing near fire, lava or magma sets players alight");
	private static final Option<Integer> RADIUS = FEATURE.range("radius", 3, 1, 16, "Distance in blocks to look for fire, lava and magma");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.005, "Chance (0-1) per tick and nearby heat block for the player to catch fire");
	private static final Option<Integer> INITIAL_DURATION = FEATURE.range("initial_duration", 40, 20, 6000, "How long the player burns at first, in ticks");
	private static final Option<Integer> DURATION_INCREASE = FEATURE.range("duration_increase", 20, 1, 6000, "Ticks of burning added per tick and nearby heat block while on fire");

	public static void ignite(LivingEntity entity) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (!(entity instanceof Player player)) {
			return;
		}

		if (player.level().isClientSide() || player.isOnFire() || player.isSpectator() || player.isCreative()) {
			return;
		}

		int radius = RADIUS.get();
		BlockPos playerPos = player.blockPosition();

		for (BlockPos pos: BlockPos.betweenClosed(playerPos.offset(-radius, -radius, -radius), playerPos.offset(radius, radius, radius))) {
			BlockState blockState = player.level().getBlockState(pos);
			if (blockState.is(Blocks.FIRE) || blockState.is(Blocks.LAVA) || blockState.is(Blocks.MAGMA_BLOCK)) {
				if (player.level().random.nextFloat() < CHANCE.get()) {
					player.igniteForSeconds(INITIAL_DURATION.get());
					return;
				}
			}
		}
	}

	public static void prolong(LivingEntity entity) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (!(entity instanceof Player player)) {
			return;
		}

		if (player.level().isClientSide() || !player.isOnFire() || player.isSpectator() || player.isCreative()) {
			return;
		}

		int radius = RADIUS.get();
		BlockPos playerPos = player.blockPosition();

		for (BlockPos pos: BlockPos.betweenClosed(playerPos.offset(-radius, -radius, -radius), playerPos.offset(radius, radius, radius))) {
			BlockState blockState = player.level().getBlockState(pos);
			if (blockState.is(Blocks.FIRE) || blockState.is(Blocks.LAVA) || blockState.is(Blocks.MAGMA_BLOCK)) {
				player.setRemainingFireTicks(player.getRemainingFireTicks() + DURATION_INCREASE.get());
				return;
			}
		}
	}
}
