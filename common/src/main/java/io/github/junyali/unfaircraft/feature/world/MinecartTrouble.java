package io.github.junyali.unfaircraft.feature.world;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.world.entity.vehicle.AbstractMinecart;
import net.minecraft.world.phys.Vec3;

public final class MinecartTrouble {
	public static Vec3 modifyVelocity(Vec3 velocity) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.MINECART.enabled)) {
			return velocity;
		}

		double slowdownFactor = UnfaircraftConfig.MINECART.slowdownFactor.get();
		return velocity.multiply(slowdownFactor, 1.0, slowdownFactor);
	}

	public static void tick(AbstractMinecart minecart) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.MINECART.enabled)) {
			return;
		}

		if (!minecart.level().isClientSide && Math.random() < UnfaircraftConfig.MINECART.stopChance.get().floatValue()) {
			minecart.setDeltaMovement(0, minecart.getDeltaMovement().y, 0);
		}

		if (!minecart.level().isClientSide && Math.random() < UnfaircraftConfig.MINECART.reverseChance.get().floatValue()) {
			Vec3 motion = minecart.getDeltaMovement();
			minecart.setDeltaMovement(motion.multiply(-1.0, 1.0, -1.0));
		}
	}
}
