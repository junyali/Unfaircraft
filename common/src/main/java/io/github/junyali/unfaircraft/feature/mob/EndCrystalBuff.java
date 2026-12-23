package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;

public final class EndCrystalBuff {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mob", "end_crystal_buff", "End crystals heal the dragon faster and explode harder");
	private static final Option<Double> HEALING_MULTIPLIER = FEATURE.range("healing_multiplier", 3.0, 0.0, 100.0, "Multiplier for the healing the dragon receives");
	private static final Option<Double> EXPLOSION_RADIUS = FEATURE.range("explosion_radius", 8.0, 0.0, 64.0, "Explosion power of a destroyed crystal (vanilla is 6)");

	public static float explosionRadius(float radius) {
		if (!FEATURE.enabled()) {
			return radius;
		}

		return EXPLOSION_RADIUS.get().floatValue();
	}

	public static boolean boostsHealing(LivingEntity entity) {
		if (!FEATURE.enabled()) {
			return false;
		}

		return entity instanceof EnderDragon && !entity.level().isClientSide();
	}

	public static float boostedHealth(float previousHealth, float health) {
		if (previousHealth >= 0 && health > previousHealth) {
			float healAmount = health - previousHealth;
			float modifiedAmount = healAmount * HEALING_MULTIPLIER.get().floatValue();
			return previousHealth + modifiedAmount;
		}

		return health;
	}
}
