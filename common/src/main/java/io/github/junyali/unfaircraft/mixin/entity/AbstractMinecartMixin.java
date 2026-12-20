package io.github.junyali.unfaircraft.mixin.entity;

import io.github.junyali.unfaircraft.feature.world.MinecartTrouble;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractMinecart.class)
public abstract class AbstractMinecartMixin {
	@Shadow
	protected abstract double getMaxSpeed();

	@Inject(
			method = "tick",
			at = @At("TAIL")
	)
	private void unfaircraft$tick(CallbackInfo ci) {
		MinecartTrouble.tick((AbstractMinecart) (Object) this, this.getMaxSpeed());
	}
}
