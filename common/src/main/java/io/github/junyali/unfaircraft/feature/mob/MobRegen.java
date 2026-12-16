package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Enemy;

public final class MobRegen {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mob", "mob_regen", "Hostile mobs regenerate health");
	private static final Option<Integer> DELAY = FEATURE.range("delay", 300, 0, 72000, "Ticks a hurt mob waits before it starts to regenerate");
	private static final Option<Integer> INTERVAL = FEATURE.range("interval", 20, 1, 1200, "Ticks between heals");
	private static final Option<Double> AMOUNT = FEATURE.range("amount", 0.5, 0.0, 10.0, "Health restored per heal, in half hearts");

	public static int tick(LivingEntity entity, int ticksSinceLastDamage) {
		if (!FEATURE.enabled()) {
			return ticksSinceLastDamage;
		}

		if (entity.level().isClientSide || (!(entity instanceof Enemy))) {
			return ticksSinceLastDamage;
		}

		if (entity.getHealth() >= entity.getMaxHealth()) {
			return 0;
		}

		ticksSinceLastDamage++;

		int regenDelay = DELAY.get();
		if (ticksSinceLastDamage < regenDelay) {
			return ticksSinceLastDamage;
		}

		int regenRate = INTERVAL.get();
		if (ticksSinceLastDamage % regenRate == 0) {
			float regenAmount = AMOUNT.get().floatValue();
			entity.heal(regenAmount);
		}

		return ticksSinceLastDamage;
	}

	public static int onHurt(LivingEntity entity, int ticksSinceLastDamage) {
		if (!FEATURE.enabled()) {
			return ticksSinceLastDamage;
		}

		if (entity instanceof Enemy) {
			return 0;
		}

		return ticksSinceLastDamage;
	}
}
