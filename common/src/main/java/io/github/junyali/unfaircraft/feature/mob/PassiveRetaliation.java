package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;

public final class PassiveRetaliation {
	public static void addAttributes(AttributeSupplier.Builder builder) {
		builder.add(Attributes.ATTACK_DAMAGE, 1.0f);
	}

	public static void onHurt(LivingEntity self, DamageSource source) {
		if (self instanceof Animal animal) {
			if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.MOB.passiveRetaliationEnabled)) {
				return;
			}

			if (animal.level().isClientSide()) {
				return;
			}

			Entity attacker = source.getEntity();
			if (!(attacker instanceof Player player)) {
				return;
			}

			animal.setTarget(player);
			AABB alertBox = self.getBoundingBox().inflate(8.0);
			animal.level().getEntitiesOfClass(animal.getClass(), alertBox, nearby ->
					nearby != self && nearby.getTarget() == null
			).forEach(nearby -> nearby.setTarget(player));
		}
	}

	public static void initialiseAttributes(Mob mob) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.MOB.passiveRetaliationEnabled)) {
			return;
		}

		if (!(mob instanceof Animal)) {
			return;
		}

		AttributeInstance attackDamage = mob.getAttribute(Attributes.ATTACK_DAMAGE);
		if (attackDamage != null) {
			attackDamage.setBaseValue(1.0);
		}

		mob.goalSelector.addGoal(1, new MeleeAttackGoal((PathfinderMob) mob, 1.2D, true));
		mob.targetSelector.addGoal(1, new HurtByTargetGoal((PathfinderMob) mob));
	}

	public static void registerGoals(Mob mob) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.MOB.passiveRetaliationEnabled)) {
			return;
		}

		if (!(mob instanceof Animal animal)) {
			return;
		}

		animal.goalSelector.addGoal(1, new MeleeAttackGoal(animal, 1.2D, true));
		animal.targetSelector.addGoal(1, new HurtByTargetGoal(animal));
	}
}
