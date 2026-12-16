package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Zombie;

public final class BabyZombie {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mob", "baby_zombie", "Baby zombies are faster and hit harder");

	public static void onSetBaby(Zombie zombie, boolean baby) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (!baby) {
			return;
		}

		if (zombie.level().isClientSide() || zombie.isDeadOrDying()) {
			return;
		}

		AttributeInstance attackDamage = zombie.getAttribute(Attributes.ATTACK_DAMAGE);
		if (attackDamage != null) {
			attackDamage.setBaseValue(3.0);
		}

		AttributeInstance movementSpeed = zombie.getAttribute(Attributes.MOVEMENT_SPEED);
		if (movementSpeed != null) {
			double currentSpeed = movementSpeed.getBaseValue();
			movementSpeed.setBaseValue(currentSpeed * 1.5);
		}
	}
}
