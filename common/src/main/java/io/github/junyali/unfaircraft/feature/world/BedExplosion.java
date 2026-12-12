package io.github.junyali.unfaircraft.feature.world;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public final class BedExplosion {
	public static boolean onUse(Level level, BlockPos pos, Player player) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.SAPLING.enabled)) {
			return false;
		}

		if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {
			if (level.random.nextFloat() < UnfaircraftConfig.BED.explosionChance.get().floatValue()) {
				level.explode(null, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, UnfaircraftConfig.BED.explosionRadius.get().floatValue(), Level.ExplosionInteraction.BLOCK);

				if (level.random.nextFloat() < UnfaircraftConfig.BED.fireChance.get().floatValue()) {
					serverPlayer.setRemainingFireTicks(UnfaircraftConfig.BED.fireDuration.get());
				}

				serverPlayer.hurt(level.damageSources().badRespawnPointExplosion(pos.getCenter()), Float.MAX_VALUE);
				return true;
			}
		}

		return false;
	}
}
