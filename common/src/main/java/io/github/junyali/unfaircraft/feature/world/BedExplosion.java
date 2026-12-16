package io.github.junyali.unfaircraft.feature.world;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public final class BedExplosion {
	public static final UnfairFeature FEATURE = UnfairFeature.of("world", "bed_explosion", "Beds may explode when used");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.25, "Chance (0-1) for a bed to explode when used");
	private static final Option<Double> RADIUS = FEATURE.range("radius", 5.0, 0.0, 32.0, "Explosion power (TNT is 4)");
	private static final Option<Double> FIRE_CHANCE = FEATURE.chance("fire_chance", 0.5, "Chance (0-1) for the explosion to set the player on fire");
	private static final Option<Integer> FIRE_DURATION = FEATURE.range("fire_duration", 200, 0, 6000, "How long the player burns, in ticks");

	// NaN kill fix - use 1.0E9f rather than MAX_VALUE
	private static final float LETHAL_DAMAGE = 1.0E9f;

	public static boolean onUse(Level level, BlockPos pos, Player player) {
		if (!FEATURE.enabled()) {
			return false;
		}

		if (!level.isClientSide && player instanceof ServerPlayer serverPlayer) {
			if (level.random.nextFloat() < CHANCE.get().floatValue()) {
				level.explode(null, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, RADIUS.get().floatValue(), Level.ExplosionInteraction.BLOCK);

				if (level.random.nextFloat() < FIRE_CHANCE.get().floatValue()) {
					serverPlayer.setRemainingFireTicks(FIRE_DURATION.get());
				}

				serverPlayer.hurt(level.damageSources().badRespawnPointExplosion(pos.getCenter()), LETHAL_DAMAGE);
				return true;
			}
		}

		return false;
	}

	public static void repairHealth(Player player) {
		if (Float.isNaN(player.getHealth())) {
			player.setAbsorptionAmount(0.0f);
			player.setHealth(player.getMaxHealth());
		}
	}
}
