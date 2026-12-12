package io.github.junyali.unfaircraft.mixin.entity;

import io.github.junyali.unfaircraft.feature.mob.CreeperBuff;
import net.minecraft.world.entity.monster.Creeper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Creeper.class)
public abstract class CreeperMixin {
	@Shadow
	private int swell;

	@Shadow
	private int maxSwell;

	@Inject(
			method = "tick",
			at = @At("HEAD")
	)
	private void unfaircraft$tick(CallbackInfo ci) {
		this.swell = CreeperBuff.tickFuse(this.swell, this.maxSwell);
	}

	@ModifyVariable(
			method = "explodeCreeper",
			at = @At("STORE"),
			ordinal = 0
	)
	private float unfaircraft$modifyExplosionRadius(float originalRadius) {
		return CreeperBuff.modifyExplosionRadius(originalRadius);
	}
}
