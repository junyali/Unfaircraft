package io.github.junyali.unfaircraft.mixin.entity;

import io.github.junyali.unfaircraft.Unfaircraft;
import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import io.github.junyali.unfaircraft.platform.Services;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.enderdragon.phases.DragonPhaseInstance;
import net.minecraft.world.entity.boss.enderdragon.phases.EnderDragonPhase;
import net.minecraft.world.entity.monster.Blaze;
import net.minecraft.world.entity.monster.Ghast;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Phantom;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.component.DyedItemColor;
import net.minecraft.world.item.component.Unbreakable;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Mob.class)
public abstract class MobMixin {
	@Unique
	private boolean unfaircraft$ironGolemAttributesInitialised = false;

	@Unique
	private boolean unfaircraft$animalAttributesInitialised = false;

	@Inject(
			method = "finalizeSpawn",
			at = @At("RETURN")
	)
	private void unfaircraft$onMobSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType spawnType, SpawnGroupData spawnGroupData, CallbackInfoReturnable<SpawnGroupData> cir) {
		if (level.isClientSide() || (!(level instanceof ServerLevel serverLevel))) {
			return;
		}

		Mob mob = (Mob) (Object) this;

		if (mob instanceof IronGolem) {
			if (UnfaircraftConfig.isEnabled(UnfaircraftConfig.IRON_GOLEM.enabled)) {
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
		} else if (mob instanceof Phantom) {
			if (spawnType != MobSpawnType.NATURAL) {
				return;
			}

			if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.PHANTOM.enabled)) {
				return;
			}

			float summonChance = UnfaircraftConfig.PHANTOM.summonChance.get().floatValue();

			if (serverLevel.random.nextDouble() < summonChance) {
				int minPhantoms = UnfaircraftConfig.PHANTOM.summonMin.get();
				int maxPhantoms = UnfaircraftConfig.PHANTOM.summonMax.get();
				int extras = minPhantoms + serverLevel.random.nextInt(maxPhantoms - minPhantoms + 1);

				for (int i = 0; i < extras; i++) {
					Phantom extra = EntityType.PHANTOM.create(serverLevel);
					if (extra == null) continue;
					double offsetX = mob.getX() + (mob.getRandom().nextDouble() - 0.5) * 10;
					double offsetZ = mob.getZ() + (mob.getRandom().nextDouble() - 0.5) * 10;
					extra.moveTo(offsetX, mob.getY(), offsetZ, mob.getYRot(), 0.0f);
					Services.PLATFORM.finalizeMobSpawn(extra, level, difficulty, MobSpawnType.TRIGGERED, null);
					serverLevel.addFreshEntity(extra);
				}
			}
		} else if (mob instanceof Ghast) {
			if (spawnType != MobSpawnType.NATURAL) {
				return;
			}

			if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.GHAST.enabled)) {
				return;
			}

			float summonChance = UnfaircraftConfig.GHAST.summonChance.get().floatValue();

			if (serverLevel.random.nextDouble() < summonChance) {
				int minGhasts = UnfaircraftConfig.GHAST.summonMin.get();
				int maxGhasts = UnfaircraftConfig.GHAST.summonMax.get();
				int extras = minGhasts + serverLevel.random.nextInt(maxGhasts - minGhasts + 1);

				for (int i = 0; i < extras; i++) {
					Ghast extra = EntityType.GHAST.create(serverLevel);
					if (extra == null) continue;
					double offsetX = mob.getX() + (mob.getRandom().nextDouble() - 0.5) * 10;
					double offsetZ = mob.getZ() + (mob.getRandom().nextDouble() - 0.5) * 10;
					extra.moveTo(offsetX, mob.getY(), offsetZ, mob.getYRot(), 0.0f);
					Services.PLATFORM.finalizeMobSpawn(extra, level, difficulty, MobSpawnType.TRIGGERED, null);
					serverLevel.addFreshEntity(extra);
				}
			}
		} else if (mob instanceof Blaze) {
			if (spawnType != MobSpawnType.SPAWNER) {
				return;
			}

			if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.BLAZE.enabled)) {
				return;
			}

			float summonChance = UnfaircraftConfig.BLAZE.summonChance.get().floatValue();

			if (serverLevel.random.nextDouble() < summonChance) {
				int minBlazes = UnfaircraftConfig.BLAZE.summonMin.get();
				int maxBlazes = UnfaircraftConfig.BLAZE.summonMax.get();
				int extras = minBlazes + serverLevel.random.nextInt(maxBlazes - minBlazes + 1);

				for (int i = 0; i < extras; i++) {
					Blaze extra = EntityType.BLAZE.create(serverLevel);
					if (extra == null) continue;
					double offsetX = mob.getX() + (mob.getRandom().nextDouble() - 0.5) * 10;
					double offsetZ = mob.getZ() + (mob.getRandom().nextDouble() - 0.5) * 10;
					extra.moveTo(offsetX, mob.getY(), offsetZ, mob.getYRot(), 0.0f);
					Services.PLATFORM.finalizeMobSpawn(extra, level, difficulty, MobSpawnType.TRIGGERED, null);
					serverLevel.addFreshEntity(extra);
				}
			}
		} else if (mob instanceof EnderDragon) {
			if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.ENDER_DRAGON.enabled)) {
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
	}

	@Inject(
			method = "checkSpawnRules",
			at = @At("RETURN"),
			cancellable = true
	)
	private void unfaircraft$daytimeSpawn(LevelAccessor level, MobSpawnType reason, CallbackInfoReturnable<Boolean> cir) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.MOB.allowHostileDaylightSpawn)) {
			return;
		}

		if (cir.getReturnValue()) {
			return;
		}

		Mob self = (Mob) (Object) this;

		if (!(self instanceof Monster)) {
			return;
		}

		if (self.getRandom().nextFloat() < UnfaircraftConfig.MOB.hostileDaylightSpawnChance.get().floatValue()) {
			cir.setReturnValue(true);
		}
	}

	@Inject(
			method = "tick",
			at = @At("HEAD")
	)
	private void unfaircraft$initialiseAttributes(CallbackInfo ci) {
		Mob mob = (Mob) (Object) this;

		if (mob instanceof IronGolem) {
			if (!unfaircraft$ironGolemAttributesInitialised) {
				unfaircraft$ironGolemAttributesInitialised = true;

				if (UnfaircraftConfig.isEnabled(UnfaircraftConfig.IRON_GOLEM.enabled)) {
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
			}
		} else if (mob instanceof Animal) {
			if (!unfaircraft$animalAttributesInitialised) {
				unfaircraft$animalAttributesInitialised = true;
				if (UnfaircraftConfig.isEnabled(UnfaircraftConfig.MOB.passiveRetaliationEnabled)) {
					AttributeInstance attackDamage = mob.getAttribute(Attributes.ATTACK_DAMAGE);
					if (attackDamage != null) {
						attackDamage.setBaseValue(1.0);
					}

					mob.goalSelector.addGoal(1, new MeleeAttackGoal((PathfinderMob) mob, 1.2D, true));
					mob.targetSelector.addGoal(1, new HurtByTargetGoal((PathfinderMob) mob));
				}
			}
		}
	}

	@Inject(
			method = "tick",
			at = @At("TAIL")
	)
	private void unfaircraft$onTickTail(CallbackInfo ci) {
		Mob mob = (Mob) (Object) this;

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

	@Inject(
			method = "registerGoals",
			at = @At("TAIL")
	)
	private void unfaircraft$registerGoals(CallbackInfo ci) {
		Mob self = (Mob) (Object) this;

		if (self instanceof IronGolem ironGolem) {
			if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.IRON_GOLEM.enabled)) {
				return;
			}

			ironGolem.goalSelector.addGoal(0, new FloatGoal(ironGolem));
			ironGolem.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(ironGolem, Player.class, true));
		} else if (self instanceof Animal animal) {
			if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.MOB.passiveRetaliationEnabled)) {
				return;
			}

			animal.goalSelector.addGoal(1, new MeleeAttackGoal(animal, 1.2D, true));
			animal.targetSelector.addGoal(1, new HurtByTargetGoal(animal));
		}
	}
}
