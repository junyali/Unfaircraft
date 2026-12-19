package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.DefaultAttributes;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;

public final class PassiveRetaliation {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mob", "passive_retaliation", "Animals fight back when hit");

	public static void addAttributes(AttributeSupplier.Builder builder) {
		builder.add(Attributes.ATTACK_DAMAGE, 1.0f);
	}

	public static void onHurt(LivingEntity self, DamageSource source) {
		if (self instanceof Animal animal) {
			if (!FEATURE.enabled()) {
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

	@SuppressWarnings("unchecked")
	public static void repairAttackDamage(Mob mob) {
		if (!(mob instanceof Animal) || mob.level().isClientSide()) {
			return;
		}

		AttributeInstance attackDamage = mob.getAttribute(Attributes.ATTACK_DAMAGE);
		double defaultDamage = DefaultAttributes.getSupplier((EntityType<? extends LivingEntity>) mob.getType()).getBaseValue(Attributes.ATTACK_DAMAGE);
		if (attackDamage != null && attackDamage.getBaseValue() == 1.0 && defaultDamage != 1.0) {
			attackDamage.setBaseValue(defaultDamage);
		}
	}

	public static void registerGoals(Mob mob) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (!(mob instanceof Animal animal)) {
			return;
		}

		animal.goalSelector.addGoal(1, new MeleeAttackGoal(animal, 1.2D, true));
		animal.targetSelector.addGoal(1, new HurtByTargetGoal(animal));
	}
}
