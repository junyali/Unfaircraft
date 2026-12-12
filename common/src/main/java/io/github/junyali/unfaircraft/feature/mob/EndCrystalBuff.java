package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;

public final class EndCrystalBuff {
	public static float explosionRadius(float radius) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.END_CRYSTAL.enabled)) {
			return radius;
		}

		return UnfaircraftConfig.END_CRYSTAL.explosionRadius.get().floatValue();
	}

	public static boolean boostsHealing(LivingEntity entity) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.END_CRYSTAL.enabled)) {
			return false;
		}

		return entity instanceof EnderDragon;
	}

	public static float boostedHealth(float previousHealth, float health) {
		if (previousHealth >= 0 && health > previousHealth) {
			float healAmount = health - previousHealth;
			float modifiedAmount = healAmount * UnfaircraftConfig.END_CRYSTAL.healingMultiplier.get().floatValue();
			return previousHealth + modifiedAmount;
		}

		return health;
	}
}
