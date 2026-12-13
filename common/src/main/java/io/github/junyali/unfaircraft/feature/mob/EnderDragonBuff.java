package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.Unfaircraft;
import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.enderdragon.phases.DragonPhaseInstance;
import net.minecraft.world.entity.boss.enderdragon.phases.EnderDragonPhase;

public final class EnderDragonBuff {
	public static void onSpawn(Mob mob) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.ENDER_DRAGON.enabled)) {
			return;
		}

		if (!(mob instanceof EnderDragon)) {
			return;
		}

		AttributeInstance health = mob.getAttribute(Attributes.MAX_HEALTH);
		if (health != null) {
			health.addPermanentModifier(new AttributeModifier(
					ResourceLocation.fromNamespaceAndPath(Unfaircraft.MOD_ID, "dragon_health"),
					(UnfaircraftConfig.ENDER_DRAGON.healthMultiplier.get().floatValue() * 100),
					AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
			));
			mob.setHealth(mob.getMaxHealth());
		}

		AttributeInstance speed = mob.getAttribute(Attributes.MOVEMENT_SPEED);
		if (speed != null) {
			speed.addPermanentModifier(new AttributeModifier(
					ResourceLocation.fromNamespaceAndPath(Unfaircraft.MOD_ID, "dragon_speed"),
					(UnfaircraftConfig.ENDER_DRAGON.speedMultiplier.get().floatValue()) - 1.0,
					AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
			));
		}
	}

	public static void tick(Mob mob) {
		if (mob instanceof EnderDragon) {
			if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.ENDER_DRAGON.enabled)) {
				return;
			}

			DragonPhaseInstance dragonPhaseInstance = ((EnderDragon) mob).getPhaseManager().getCurrentPhase();

			if (dragonPhaseInstance.getPhase() == EnderDragonPhase.HOLDING_PATTERN) {
				if (mob.getRandom().nextDouble() < UnfaircraftConfig.ENDER_DRAGON.aggressionChance.get().floatValue()) {
					((EnderDragon) mob).getPhaseManager().setPhase(EnderDragonPhase.STRAFE_PLAYER);
				}
			}

			if (dragonPhaseInstance.getPhase() == EnderDragonPhase.LANDING_APPROACH) {
				if (mob.getRandom().nextDouble() < UnfaircraftConfig.ENDER_DRAGON.aggressionChance.get().floatValue()) {
					((EnderDragon) mob).getPhaseManager().setPhase(EnderDragonPhase.CHARGING_PLAYER);
				}
			}
		}
	}
}
