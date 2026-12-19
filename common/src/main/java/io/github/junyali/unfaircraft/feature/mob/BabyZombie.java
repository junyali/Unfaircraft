package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.Unfaircraft;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Zombie;

public final class BabyZombie {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mob", "baby_zombie", "Baby zombies are even faster");

	private static final AttributeModifier SPEED_MODIFIER = new AttributeModifier(
			ResourceLocation.fromNamespaceAndPath(Unfaircraft.MOD_ID, "baby_zombie_speed"),
			0.5,
			AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
	);

	public static void onSetBaby(Zombie zombie, boolean baby) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (zombie.level().isClientSide()) {
			return;
		}

		AttributeInstance movementSpeed = zombie.getAttribute(Attributes.MOVEMENT_SPEED);
		if (movementSpeed != null) {
			movementSpeed.removeModifier(SPEED_MODIFIER.id());
			if (baby) {
				movementSpeed.addTransientModifier(SPEED_MODIFIER);
			}
		}
	}
}
