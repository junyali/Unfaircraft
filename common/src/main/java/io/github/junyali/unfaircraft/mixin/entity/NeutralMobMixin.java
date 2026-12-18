package io.github.junyali.unfaircraft.mixin.entity;

import io.github.junyali.unfaircraft.feature.mob.AlwaysAngry;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.NeutralMob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(NeutralMob.class)
public interface NeutralMobMixin {
	@Inject(
			method = "isAngryAt",
			at = @At("HEAD"),
			cancellable = true
	)
	private void unfaircraft$isAngryAt(LivingEntity target, CallbackInfoReturnable<Boolean> cir) {
		if (AlwaysAngry.isAngryAt((NeutralMob) this, target)) {
			cir.setReturnValue(true);
		}
	}
}
