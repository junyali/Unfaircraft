package io.github.junyali.unfaircraft.feature.player;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public final class SetFire {
	public static void ignite(LivingEntity entity) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.SET_FIRE.enabled)) {
			return;
		}

		if (!(entity instanceof Player player)) {
			return;
		}

		if (player.level().isClientSide() || player.isOnFire() || player.isSpectator() || player.isCreative()) {
			return;
		}

		int radius = UnfaircraftConfig.SET_FIRE.radius.get();
		BlockPos playerPos = player.blockPosition();

		for (BlockPos pos: BlockPos.betweenClosed(playerPos.offset(-radius, -radius, -radius), playerPos.offset(radius, radius, radius))) {
			BlockState blockState = player.level().getBlockState(pos);
			if (blockState.is(Blocks.FIRE) || blockState.is(Blocks.LAVA) || blockState.is(Blocks.MAGMA_BLOCK)) {
				if (player.level().random.nextFloat() < UnfaircraftConfig.SET_FIRE.chance.get()) {
					player.igniteForSeconds(UnfaircraftConfig.SET_FIRE.initialDuration.get());
					return;
				}
			}
		}
	}

	public static void prolong(LivingEntity entity) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.SET_FIRE.enabled)) {
			return;
		}

		if (!(entity instanceof Player player)) {
			return;
		}

		if (player.level().isClientSide() || !player.isOnFire() || player.isSpectator() || player.isCreative()) {
			return;
		}

		int radius = UnfaircraftConfig.SET_FIRE.radius.get();
		BlockPos playerPos = player.blockPosition();

		for (BlockPos pos: BlockPos.betweenClosed(playerPos.offset(-radius, -radius, -radius), playerPos.offset(radius, radius, radius))) {
			BlockState blockState = player.level().getBlockState(pos);
			if (blockState.is(Blocks.FIRE) || blockState.is(Blocks.LAVA) || blockState.is(Blocks.MAGMA_BLOCK)) {
				player.setRemainingFireTicks(player.getRemainingFireTicks() + UnfaircraftConfig.SET_FIRE.durationIncrease.get());
				return;
			}
		}
	}
}
