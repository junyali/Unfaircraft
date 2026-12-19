package io.github.junyali.unfaircraft.mixin.entity;

import io.github.junyali.unfaircraft.feature.combat.AttackExhaustion;
import io.github.junyali.unfaircraft.feature.combat.CritFail;
import io.github.junyali.unfaircraft.feature.combat.SelfHit;
import io.github.junyali.unfaircraft.feature.food.OvereatNausea;
import io.github.junyali.unfaircraft.feature.food.SaturationDecay;
import io.github.junyali.unfaircraft.feature.item.PickupVanish;
import io.github.junyali.unfaircraft.feature.mining.MiningMorale;
import io.github.junyali.unfaircraft.feature.mining.UnstableGround;
import io.github.junyali.unfaircraft.feature.player.BiomeHazards;
import io.github.junyali.unfaircraft.feature.player.LadderSlip;
import io.github.junyali.unfaircraft.feature.world.BedExplosion;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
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

@Mixin(Player.class)
public abstract class PlayerMixin {
	@Unique
	private int unfaircraft$fatigueTimer = 0;

	@Unique
	private final Map<ResourceLocation, Integer> unfaircraft$eatCounts = new HashMap<>();

	@Inject(
			method = "attack",
			at = @At("HEAD"),
			cancellable = true
	)
	private void unfaircraft$attack(Entity target, CallbackInfo ci) {
		Player self = (Player) (Object) this;
		if (CritFail.onAttack(self)) {
			ci.cancel();
		}

		SelfHit.onAttack(self);
		AttackExhaustion.onAttack(self);
	}

	@Inject(
			method = "eat",
			at = @At("HEAD")
	)
	private void unfaircraft$eat(Level level, ItemStack food, FoodProperties foodProperties, CallbackInfoReturnable<ItemStack> cir) {
		OvereatNausea.onEat((Player) (Object) this, foodProperties);
	}

	@ModifyVariable(
			method = "eat",
			at = @At("HEAD"),
			argsOnly = true,
			ordinal = 0
	)
	private FoodProperties unfaircraft$modifyFoodProperties(FoodProperties foodProperties, Level level, ItemStack food) {
		return SaturationDecay.modify((Player) (Object) this, food, foodProperties, unfaircraft$eatCounts);
	}

	@Inject(
			method = "addItem",
			at = @At("HEAD"),
			cancellable = true
	)
	private void unfaircraft$addItem(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
		if (PickupVanish.onAddItem((Player) (Object) this)) {
			cir.setReturnValue(false);
		}
	}

	@Inject(
			method = "tick",
			at = @At("HEAD")
	)
	private void unfaircraft$tickHead(CallbackInfo ci) {
		LadderSlip.tick((Player) (Object) this);
	}

	@Inject(
			method = "tick",
			at = @At("TAIL")
	)
	private void unfaircraft$tickTail(CallbackInfo ci) {
		Player self = (Player) (Object) this;
		BiomeHazards.tick(self);
		unfaircraft$fatigueTimer = MiningMorale.tick(self, unfaircraft$fatigueTimer);
		UnstableGround.tick(self);
	}

	@Inject(
			method = "readAdditionalSaveData",
			at = @At("TAIL")
	)
	private void unfaircraft$readAdditionalSaveData(CompoundTag compound, CallbackInfo ci) {
		BedExplosion.repairHealth((Player) (Object) this);
	}
}
