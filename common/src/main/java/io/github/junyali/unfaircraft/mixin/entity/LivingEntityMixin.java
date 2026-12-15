package io.github.junyali.unfaircraft.mixin.entity;

import io.github.junyali.unfaircraft.feature.combat.*;
import io.github.junyali.unfaircraft.feature.food.CookedFoodDebuff;
import io.github.junyali.unfaircraft.feature.food.FoodRot;
import io.github.junyali.unfaircraft.feature.food.OvereatNausea;
import io.github.junyali.unfaircraft.feature.food.SaturationDecay;
import io.github.junyali.unfaircraft.feature.item.RandomDrop;
import io.github.junyali.unfaircraft.feature.mob.EndCrystalBuff;
import io.github.junyali.unfaircraft.feature.mob.MobRegen;
import io.github.junyali.unfaircraft.feature.mob.PassiveRetaliation;
import io.github.junyali.unfaircraft.feature.mob.VillagerRetaliation;
import io.github.junyali.unfaircraft.feature.player.DrunkJumping;
import io.github.junyali.unfaircraft.feature.player.FallDamage;
import io.github.junyali.unfaircraft.feature.player.SetFire;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.HashMap;
import java.util.Map;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
	@Unique
	private int unfaircraft$ticksSinceLastDamage = 0;

	@Unique
	private float unfaircraft$previousHealth = -1f;

	@Unique
	private boolean unfaircraft$isSettingHealth = false;

	@Unique
	private int unfaircraft$hungerBeforeEat = -1;

	@Unique
	private final Map<ResourceLocation, Integer> unfaircraft$eatCounts = new HashMap<>();

	@Inject(
			method = "actuallyHurt",
			at = @At("HEAD")
	)
	private void unfaircraft$actuallyHurt(DamageSource damageSource, float damageAmount, CallbackInfo ci) {
		LivingEntity self = (LivingEntity) (Object) this;
		DamageReflection.onHurt(self, damageSource, damageAmount);
		unfaircraft$ticksSinceLastDamage = MobRegen.onHurt(self, unfaircraft$ticksSinceLastDamage);
	}

	@Inject(
			method = "knockback",
			at = @At("HEAD")
	)
	private void unfaircraft$knockback(double strength, double x, double z, CallbackInfo ci) {
		KnockbackReversal.onKnockback((LivingEntity) (Object) this, strength, x, z);
	}

	@Inject(
			method = "hurt",
			at = @At("RETURN")
	)
	private void unfaircraft$hurtReturn(DamageSource damageSource, float amount, CallbackInfoReturnable<Boolean> cir) {
		if (cir.getReturnValue()) {
			PassiveRetaliation.onHurt((LivingEntity) (Object) this, damageSource);
		}
	}

	@Inject(
			method = "createLivingAttributes",
			at = @At("RETURN")
	)
	private static void unfaircraft$createLivingAttributes(CallbackInfoReturnable<AttributeSupplier.Builder> cir) {
		PassiveRetaliation.addAttributes(cir.getReturnValue());
	}

	@Inject(
			method = "setHealth",
			at = @At("HEAD"),
			cancellable = true
	)
	private void unfaircraft$setHealth(float health, CallbackInfo ci) {
		LivingEntity self = (LivingEntity) (Object) this;
		if (unfaircraft$isSettingHealth || !EndCrystalBuff.boostsHealing(self)) {
			return;
		}

		float boosted = EndCrystalBuff.boostedHealth(unfaircraft$previousHealth, health);
		unfaircraft$previousHealth = boosted;

		if (boosted != health) {
			unfaircraft$isSettingHealth = true;
			self.setHealth(boosted);
			unfaircraft$isSettingHealth = false;
			ci.cancel();
		}
	}

	@Inject(
			method = "tick",
			at = @At("HEAD")
	)
	private void unfaircraft$tickHead(CallbackInfo ci) {
		unfaircraft$ticksSinceLastDamage = MobRegen.tick((LivingEntity) (Object) this, unfaircraft$ticksSinceLastDamage);
	}

	@Inject(
			method = "hurt",
			at = @At("HEAD")
	)
	private void unfaircraft$hurtHead(DamageSource damageSource, float amount, CallbackInfoReturnable<Boolean> cir) {
		VillagerRetaliation.onHurt((LivingEntity) (Object) this, damageSource);
	}

	@Inject(
			method = "eat(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/food/FoodProperties;)Lnet/minecraft/world/item/ItemStack;",
			at = @At("HEAD")
	)
	private void unfaircraft$eatHead(Level level, ItemStack stack, FoodProperties foodProperties, CallbackInfoReturnable<ItemStack> cir) {
		unfaircraft$hungerBeforeEat = OvereatNausea.hungerBeforeEat(level, (LivingEntity) (Object) this, unfaircraft$hungerBeforeEat);
	}

	@Inject(
			method = "eat(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/food/FoodProperties;)Lnet/minecraft/world/item/ItemStack;",
			at = @At("RETURN")
	)
	private void unfaircraft$eatReturn(Level level, ItemStack stack, FoodProperties foodProperties, CallbackInfoReturnable<ItemStack> cir) {
		LivingEntity self = (LivingEntity) (Object) this;
		CookedFoodDebuff.onEat(level, self, stack);
		unfaircraft$hungerBeforeEat = OvereatNausea.onEat(level, self, stack, foodProperties, unfaircraft$hungerBeforeEat);
	}

	@ModifyVariable(
			method = "eat(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/food/FoodProperties;)Lnet/minecraft/world/item/ItemStack;",
			at = @At("HEAD"),
			argsOnly = true,
			ordinal = 0
	)
	private FoodProperties unfaircraft$modifyFoodProperties(FoodProperties foodProperties) {
		return SaturationDecay.modify((LivingEntity) (Object) this, foodProperties, unfaircraft$eatCounts);
	}

	@ModifyVariable(
			method = "getDamageAfterArmorAbsorb",
			at = @At("HEAD"),
			argsOnly = true,
			ordinal = 0
	)
	private float unfaircraft$modifyArmourDamage(float damage, DamageSource damageSource) {
		return ArmourFail.modifyDamage((LivingEntity) (Object) this, damage);
	}

	@Inject(
			method = "hurtArmor",
			at = @At("HEAD")
	)
	private void unfaircraft$hurtArmour(DamageSource damageSource, float damage, CallbackInfo ci) {
		ArmourWear.onHurtArmour((LivingEntity) (Object) this);
	}

	@Inject(
			method = "jumpFromGround",
			at = @At("TAIL")
	)
	private void unfaircraft$jumpFromGround(CallbackInfo ci) {
		DrunkJumping.onJump((LivingEntity) (Object) this);
	}

	@ModifyVariable(
			method = "causeFallDamage",
			at = @At("HEAD"),
			argsOnly = true,
			ordinal = 0
	)
	private float unfaircraft$modifyFallDistance(float fallDistance) {
		return FallDamage.modifyDistance((LivingEntity) (Object) this, fallDistance);
	}

	@Inject(
			method = "tick",
			at = @At("TAIL")
	)
	private void unfaircraft$tickTail(CallbackInfo ci) {
		LivingEntity self = (LivingEntity) (Object) this;
		FoodRot.tick(self);
		RandomDrop.tick(self);
		SetFire.ignite(self);
		SetFire.prolong(self);
	}

	@Inject(
			method = "checkTotemDeathProtection",
			at = @At("HEAD"),
			cancellable = true
	)
	private void unfaircraft$checkTotemDeathProtection(DamageSource damageSource, CallbackInfoReturnable<Boolean> cir) {
		if (TotemFail.onDeathProtection((LivingEntity) (Object) this)) {
			cir.setReturnValue(false);
		}
	}
}
