package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Enemy;

public final class MobRegen {
	public static int tick(LivingEntity entity, int ticksSinceLastDamage) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.MOB_REGEN.enabled)) {
			return ticksSinceLastDamage;
		}

		if (entity.level().isClientSide || (!(entity instanceof Enemy))) {
			return ticksSinceLastDamage;
		}

		if (entity.getHealth() >= entity.getMaxHealth()) {
			return 0;
		}

		ticksSinceLastDamage++;

		int regenDelay = UnfaircraftConfig.MOB_REGEN.delay.get();
		if (ticksSinceLastDamage < regenDelay) {
			return ticksSinceLastDamage;
		}

		int regenRate = UnfaircraftConfig.MOB_REGEN.rate.get();
		if (ticksSinceLastDamage % regenRate == 0) {
			float regenAmount = UnfaircraftConfig.MOB_REGEN.amount.get().floatValue();
			entity.heal(regenAmount);
		}

		return ticksSinceLastDamage;
	}

	public static int onHurt(LivingEntity entity, int ticksSinceLastDamage) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.MOB_REGEN.enabled)) {
			return ticksSinceLastDamage;
		}

		if (entity instanceof Enemy) {
			return 0;
		}

		return ticksSinceLastDamage;
	}
}
