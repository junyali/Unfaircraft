package io.github.junyali.unfaircraft.feature.combat;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;

public final class SelfHit {
	public static final UnfairFeature FEATURE = UnfairFeature.of("combat", "self_hit", "Players may hurt themselves when attacking");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.05, "Chance (0-1) for an attack to also hurt the attacker");

	public static void onAttack(Player player) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (player.level().isClientSide()) {
			return;
		}

		if (player.level().random.nextFloat() < CHANCE.get().floatValue()) {
			float damage = 1.0f + player.level().random.nextFloat() * 2.0f;
			player.hurt(player.level().damageSources().generic(), damage);
			player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.PLAYER_HURT, SoundSource.PLAYERS, 1.0f, 1.0f);
		}
	}
}
