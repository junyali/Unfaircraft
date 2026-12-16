package io.github.junyali.unfaircraft.mixin.entity;

import io.github.junyali.unfaircraft.feature.mob.ShulkerBullets;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ShulkerBullet;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ShulkerBullet.class)
public abstract class ShulkerBulletMixin {
	@Shadow
	@Nullable
	private Entity finalTarget;

	@Shadow
	private int flightSteps;

	@Shadow
	private double targetDeltaX;

	@Shadow
	private double targetDeltaY;

	@Shadow
	private double targetDeltaZ;

	@Inject(
			method = "selectNextMoveDirection",
			at = @At("RETURN")
	)
	private void unfaircraft$selectNextMoveDirection(@Nullable Direction.Axis axis, CallbackInfo ci) {
		double multiplier = ShulkerBullets.speedMultiplier();
		this.targetDeltaX *= multiplier;
		this.targetDeltaY *= multiplier;
		this.targetDeltaZ *= multiplier;
	}

	@Inject(
			method = "tick",
			at = @At("HEAD")
	)
	private void unfaircraft$tick(CallbackInfo ci) {
		if (ShulkerBullets.shouldResetTracking((ShulkerBullet) (Object) this, this.finalTarget)) {
			this.flightSteps = 0;
		}
	}
}
