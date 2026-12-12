package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ShulkerBullet;
import net.minecraft.world.phys.Vec3;

public final class ShulkerBullets {
	public static Vec3 modifyMovement(Vec3 vec3) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.SHULKER.enabled)) {
			return vec3;
		}

		return vec3.scale(UnfaircraftConfig.SHULKER.bulletMovementVector.get().floatValue());
	}

	public static boolean shouldResetTracking(ShulkerBullet self) {
		Entity target = self.getOwner();
		return target != null && self.distanceTo(target) < UnfaircraftConfig.SHULKER.bulletDistanceTarget.get();
	}
}
