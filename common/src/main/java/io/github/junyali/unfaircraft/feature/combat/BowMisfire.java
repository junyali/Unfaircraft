package io.github.junyali.unfaircraft.feature.combat;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public final class BowMisfire {
	public static boolean onRelease(Level level, LivingEntity entity) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.BOW.enabled)) {
			return false;
		}

		if (!level.isClientSide && entity instanceof Player player) {
			if (level.random.nextFloat() < UnfaircraftConfig.BOW.misfireChance.get().floatValue()) {
				if (level.random.nextFloat() < UnfaircraftConfig.BOW.backfireChance.get().floatValue()) {
					// maths idk
					float damage = UnfaircraftConfig.BOW.backfireDamageMin.get().floatValue() + level.random.nextFloat() * (UnfaircraftConfig.BOW.backfireDamageMax.get().floatValue() - UnfaircraftConfig.BOW.backfireDamageMin.get().floatValue());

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
