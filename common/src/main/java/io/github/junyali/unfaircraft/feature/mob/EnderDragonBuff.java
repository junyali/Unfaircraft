package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.Unfaircraft;
import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.enderdragon.phases.DragonPhaseInstance;
import net.minecraft.world.entity.boss.enderdragon.phases.EnderDragonPhase;

public final class EnderDragonBuff {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mob", "ender_dragon_buff", "The ender dragon is tougher, faster and more aggressive");
	private static final Option<Double> HEALTH_MULTIPLIER = FEATURE.range("health_multiplier", 2.0, 1.0, 100.0, "Multiplier for the dragon's health");
	private static final Option<Double> SPEED_MULTIPLIER = FEATURE.range("speed_multiplier", 2.5, 1.0, 10.0, "Multiplier for the dragon's speed");
	private static final Option<Double> AGGRESSION_CHANCE = FEATURE.chance("aggression_chance", 0.02, "Chance (0-1) per tick for the dragon to switch to an attack");

	public static void onSpawn(Mob mob) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (!(mob instanceof EnderDragon)) {
			return;
		}

		AttributeInstance health = mob.getAttribute(Attributes.MAX_HEALTH);
		if (health != null) {
			health.addPermanentModifier(new AttributeModifier(
					ResourceLocation.fromNamespaceAndPath(Unfaircraft.MOD_ID, "dragon_health"),
					(HEALTH_MULTIPLIER.get().floatValue() * 100),
					AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
			));
			mob.setHealth(mob.getMaxHealth());
		}

		AttributeInstance speed = mob.getAttribute(Attributes.MOVEMENT_SPEED);
		if (speed != null) {
			speed.addPermanentModifier(new AttributeModifier(
					ResourceLocation.fromNamespaceAndPath(Unfaircraft.MOD_ID, "dragon_speed"),
					(SPEED_MULTIPLIER.get().floatValue()) - 1.0,
					AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
			));
		}
	}

	public static void tick(Mob mob) {
		if (mob instanceof EnderDragon) {
			if (!FEATURE.enabled()) {
				return;
			}

			DragonPhaseInstance dragonPhaseInstance = ((EnderDragon) mob).getPhaseManager().getCurrentPhase();

			if (dragonPhaseInstance.getPhase() == EnderDragonPhase.HOLDING_PATTERN) {
				if (mob.getRandom().nextDouble() < AGGRESSION_CHANCE.get().floatValue()) {
					((EnderDragon) mob).getPhaseManager().setPhase(EnderDragonPhase.STRAFE_PLAYER);
				}
			}

			if (dragonPhaseInstance.getPhase() == EnderDragonPhase.LANDING_APPROACH) {
				if (mob.getRandom().nextDouble() < AGGRESSION_CHANCE.get().floatValue()) {
					((EnderDragon) mob).getPhaseManager().setPhase(EnderDragonPhase.CHARGING_PLAYER);
				}
			}
		}
	}
}
