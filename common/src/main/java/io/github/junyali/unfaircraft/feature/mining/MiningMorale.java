package io.github.junyali.unfaircraft.feature.mining;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;

public final class MiningMorale {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mining", "mining_morale", "Players underground get waves of mining fatigue");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.25, "Chance (0-1) for mining fatigue, rolled every 30 to 120 seconds below Y 32");

	public static int tick(Player self, int fatigueTimer) {
		if (!FEATURE.enabled()) {
			return fatigueTimer;
		}

		if (self.level().isClientSide()) {
			return fatigueTimer;
		}

		if (self.getY() >= 32) {
			return fatigueTimer;
		}

		if (!self.level().dimensionType().natural()) {
			return fatigueTimer;
		}

		fatigueTimer--;
		if (fatigueTimer > 0) {
			return fatigueTimer;
		}

		fatigueTimer = 600 + self.getRandom().nextInt(1800);
		if (self.hasEffect(MobEffects.DIG_SLOWDOWN)) {
			return fatigueTimer;
		}

		if (self.getRandom().nextFloat() < CHANCE.get().floatValue()) {
			self.addEffect(
					new MobEffectInstance(
							MobEffects.DIG_SLOWDOWN,
							30 + self.getRandom().nextInt(30),
							0
					)
			);
			self.playSound(SoundEvents.PLAYER_HURT_DROWN);
		}

		return fatigueTimer;
	}
}
