package io.github.junyali.unfaircraft.mixin.entity;

import io.github.junyali.unfaircraft.feature.world.MinecartTrouble;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractMinecart.class)
public abstract class AbstractMinecartMixin {
	@ModifyVariable(
			method = "moveAlongTrack",
			at = @At("STORE"),
			ordinal = 0
	)
	private Vec3 unfaircraft$modifyMinecartVelocity(Vec3 velocity) {
		return MinecartTrouble.modifyVelocity(velocity);
	}

	@Inject(
			method = "tick",
			at = @At("TAIL")
	)
	private void unfaircraft$tick(CallbackInfo ci) {
		MinecartTrouble.tick((AbstractMinecart) (Object) this);
	}
}
