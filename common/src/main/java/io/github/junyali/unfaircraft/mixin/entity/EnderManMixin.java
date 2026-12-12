package io.github.junyali.unfaircraft.mixin.entity;

import io.github.junyali.unfaircraft.feature.mob.EndermanAggro;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.EnderMan;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EnderMan.class)
public abstract class EnderManMixin {
	@Shadow
	public abstract void setTarget(LivingEntity target);

	@Inject(
			method = "aiStep",
			at = @At("HEAD")
	)
	private void unfaircraft$aiStep(CallbackInfo ci) {
		EndermanAggro.tick((EnderMan) (Object) this);
	}
}
