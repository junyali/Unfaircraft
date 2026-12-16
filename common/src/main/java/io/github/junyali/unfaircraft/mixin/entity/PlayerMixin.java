package io.github.junyali.unfaircraft.mixin.entity;

import io.github.junyali.unfaircraft.feature.combat.AttackExhaustion;
import io.github.junyali.unfaircraft.feature.combat.CritFail;
import io.github.junyali.unfaircraft.feature.combat.SelfHit;
import io.github.junyali.unfaircraft.feature.item.PickupVanish;
import io.github.junyali.unfaircraft.feature.mining.MiningMorale;
import io.github.junyali.unfaircraft.feature.mining.UnstableGround;
import io.github.junyali.unfaircraft.feature.player.BiomeHazards;
import io.github.junyali.unfaircraft.feature.player.LadderSlip;
import io.github.junyali.unfaircraft.feature.world.BedExplosion;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Player.class)
public abstract class PlayerMixin {
	@Unique
	private int unfaircraft$fatigueTimer = 0;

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
