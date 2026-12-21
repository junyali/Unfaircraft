package io.github.junyali.unfaircraft.feature.combat;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public final class DamageReflection {
	public static final UnfairFeature FEATURE = UnfairFeature.of("combat", "damage_reflection", "Mobs may reflect part of a player's damage back at them");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.1, "Chance (0-1) for a player's hit to be reflected");
	private static final Option<Integer> PERCENTAGE_MIN = FEATURE.range("percentage_min", 10, 1, 100, "Lowest share of the damage to reflect, in percent");
	private static final Option<Integer> PERCENTAGE_MAX = FEATURE.range("percentage_max", 20, 1, 100, "Highest share of the damage to reflect, in percent");
	private static final Option<Boolean> IGNORE_THORNS = FEATURE.flag("ignore_thorns", true, "Reflect as the original damage type instead of thorns damage");

	public static void onHurt(LivingEntity entity, DamageSource damageSource, float damageAmount) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (damageSource.getEntity() instanceof Player player && entity != player) {
			if (entity.level().random.nextFloat() < CHANCE.get().floatValue()) {
				float reflectionPercentage = PERCENTAGE_MIN.get().floatValue() +
						entity.level().random.nextFloat() * (PERCENTAGE_MAX.get().floatValue() -
								PERCENTAGE_MIN.get().floatValue());

				float reflectedDamage = damageAmount * reflectionPercentage / 100.0f;

				if (IGNORE_THORNS.get()) {
					player.hurt(damageSource, reflectedDamage);
				} else {
					player.hurt(player.damageSources().thorns(entity), reflectedDamage);
				}
			}
		}
	}
}
