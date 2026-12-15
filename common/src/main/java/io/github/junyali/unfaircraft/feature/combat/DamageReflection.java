package io.github.junyali.unfaircraft.feature.combat;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public final class DamageReflection {
	public static void onHurt(LivingEntity entity, DamageSource damageSource, float damageAmount) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.DAMAGE_REFLECTION.enabled)) {
			return;
		}

		if (damageSource.getEntity() instanceof Player player) {
			if (entity.level().random.nextFloat() < UnfaircraftConfig.DAMAGE_REFLECTION.chance.get().floatValue()) {
				float reflectionPercentage = UnfaircraftConfig.DAMAGE_REFLECTION.percentageMin.get().floatValue() +
						entity.level().random.nextFloat() * (UnfaircraftConfig.DAMAGE_REFLECTION.percentageMax.get().floatValue() -
								UnfaircraftConfig.DAMAGE_REFLECTION.percentageMin.get().floatValue());

				float reflectedDamage = damageAmount * reflectionPercentage;

				if (UnfaircraftConfig.DAMAGE_REFLECTION.ignoreThorns.get()) {
					player.hurt(damageSource, reflectedDamage);
				} else {
					player.hurt(player.damageSources().thorns(entity), reflectedDamage);
				}
			}
		}
	}
}
