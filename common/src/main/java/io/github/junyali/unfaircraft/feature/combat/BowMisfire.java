package io.github.junyali.unfaircraft.feature.combat;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public final class BowMisfire {
	public static final UnfairFeature FEATURE = UnfairFeature.of("combat", "bow_misfire", "Bows may misfire or backfire");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.5, "Chance (0-1) for a bow to not shoot");
	private static final Option<Double> BACKFIRE_CHANCE = FEATURE.chance("backfire_chance", 0.4, "Chance (0-1) for a misfire to hurt the player");
	private static final Option<Double> BACKFIRE_DAMAGE_MIN = FEATURE.range("backfire_damage_min", 2.0, 0.0, 1000.0, "Lowest backfire damage, in half hearts");
	private static final Option<Double> BACKFIRE_DAMAGE_MAX = FEATURE.range("backfire_damage_max", 20.0, 0.0, 1000.0, "Highest backfire damage, in half hearts");

	public static boolean onRelease(Level level, LivingEntity entity) {
		if (!FEATURE.enabled()) {
			return false;
		}

		if (!level.isClientSide && entity instanceof Player player) {
			if (level.random.nextFloat() < CHANCE.get().floatValue()) {
				if (level.random.nextFloat() < BACKFIRE_CHANCE.get().floatValue()) {
					// maths idk
					float damage = BACKFIRE_DAMAGE_MIN.get().floatValue() + level.random.nextFloat() * (BACKFIRE_DAMAGE_MAX.get().floatValue() - BACKFIRE_DAMAGE_MIN.get().floatValue());

					player.hurt(level.damageSources().generic(), damage);
					level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.PLAYER_HURT, SoundSource.PLAYERS, 1.0f, 1.0f);

					player.invulnerableTime = 0;
				}

				level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ITEM_BREAK, SoundSource.PLAYERS, 1.0f, 0.8f);
				return true;
			}
		}

		return false;
	}
}
