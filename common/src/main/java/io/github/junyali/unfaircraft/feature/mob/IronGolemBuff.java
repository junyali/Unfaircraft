package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.item.component.Unbreakable;
import net.minecraft.world.item.enchantment.Enchantments;

public final class IronGolemBuff {
	public static void addAttributes(AttributeSupplier.Builder builder) {
		builder.add(Attributes.WATER_MOVEMENT_EFFICIENCY, 0.0);
	}

	public static void onSpawn(Mob mob, ServerLevel level) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.IRON_GOLEM.enabled)) {
			return;
		}

		if (!(mob instanceof IronGolem)) {
			return;
		}

		ItemStack boots = new ItemStack((Items.LEATHER_BOOTS));
		boots.enchant(
				level.registryAccess()
						.registryOrThrow(Registries.ENCHANTMENT)
						.getHolderOrThrow(Enchantments.DEPTH_STRIDER),
				3
		);
		boots.set(DataComponents.UNBREAKABLE, new Unbreakable(true));
		boots.set(DataComponents.DYED_COLOR, new DyedItemColor(0x00000000, false));
		mob.setItemSlot(EquipmentSlot.FEET, boots);
		mob.setDropChance(EquipmentSlot.FEET, 0.0F);
	}

	public static void initialiseAttributes(Mob mob) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.IRON_GOLEM.enabled)) {
			return;
		}

		if (!(mob instanceof IronGolem)) {
			return;
		}

		AttributeInstance maxHealth = mob.getAttribute(Attributes.MAX_HEALTH);
		if (maxHealth != null) {
			maxHealth.setBaseValue(200.0);
			mob.setHealth(200.0f);
		}

		AttributeInstance movementSpeed = mob.getAttribute(Attributes.MOVEMENT_SPEED);
		if (movementSpeed != null) {
			movementSpeed.setBaseValue(0.35);
		}

		AttributeInstance attackDamage = mob.getAttribute(Attributes.ATTACK_DAMAGE);
		if (attackDamage != null) {
			attackDamage.setBaseValue(20.0);
		}

		AttributeInstance attackKnockback = mob.getAttribute(Attributes.ATTACK_KNOCKBACK);
		if (attackKnockback != null) {
			attackKnockback.setBaseValue(2.0);
		}

		AttributeInstance interactionRange = mob.getAttribute(Attributes.ENTITY_INTERACTION_RANGE);
		if (interactionRange != null) {
			interactionRange.setBaseValue(6.0);
		}

		AttributeInstance waterMovement = mob.getAttribute(Attributes.WATER_MOVEMENT_EFFICIENCY);
		if (waterMovement != null) {
			waterMovement.setBaseValue(1.0);
		}

		AttributeInstance followRange = mob.getAttribute(Attributes.FOLLOW_RANGE);
		if (followRange != null) {
			followRange.setBaseValue(32.0);
		}
	}

	public static void registerGoals(Mob mob) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.IRON_GOLEM.enabled)) {
			return;
		}

		if (!(mob instanceof IronGolem)) {
			return;
		}

		mob.goalSelector.addGoal(0, new FloatGoal(mob));
		mob.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(mob, Player.class, true));
	}
}
