package io.github.junyali.unfaircraft.mixin.entity;

import io.github.junyali.unfaircraft.feature.mob.ShulkerBullets;
import net.minecraft.world.entity.projectile.ShulkerBullet;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ShulkerBullet.class)
public abstract class ShulkerBulletMixin {
	@Shadow
	private int flightSteps;

	@Redirect(
			method = "tick",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/world/entity/projectile/ShulkerBullet;setDeltaMovement(Lnet/minecraft/world/phys/Vec3;)V"
			)
	)
	private void unfaircraft$modifyMovement(ShulkerBullet instance, Vec3 vec3) {
		instance.setDeltaMovement(ShulkerBullets.modifyMovement(vec3));
	}

	@Inject(
			method = "tick",
			at = @At("HEAD")
	)
	private void unfaircraft$tick(CallbackInfo ci) {
		if (ShulkerBullets.shouldResetTracking((ShulkerBullet) (Object) this)) {
			this.flightSteps = 0;
		}
	}
}
