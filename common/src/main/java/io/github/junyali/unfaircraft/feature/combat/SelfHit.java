package io.github.junyali.unfaircraft.feature.combat;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;

public final class SelfHit {
	public static void onAttack(Player player) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.PLAYER.enabled)) {
			return;
		}

		if (player.level().random.nextFloat() < UnfaircraftConfig.PLAYER.selfAttackChance.get().floatValue()) {
			float damage = 1.0f + player.level().random.nextFloat() * 2.0f;
			player.hurt(player.level().damageSources().generic(), damage);
			player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.PLAYER_HURT, SoundSource.PLAYERS, 1.0f, 1.0f);
		}
	}
}
