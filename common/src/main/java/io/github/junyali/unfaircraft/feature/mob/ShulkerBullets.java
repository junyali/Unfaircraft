package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ShulkerBullet;
import net.minecraft.world.phys.Vec3;

public final class ShulkerBullets {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mob", "shulker_bullets", "Shulker bullets are faster and track for longer");
	private static final Option<Double> SPEED_MULTIPLIER = FEATURE.range("speed_multiplier", 2.2, 0.1, 10.0, "Multiplier applied to bullet speed every tick");
	private static final Option<Integer> TRACKING_RANGE = FEATURE.range("tracking_range", 128, 0, 256, "Distance in blocks within which bullets keep tracking");

	public static Vec3 modifyMovement(Vec3 vec3) {
		if (!FEATURE.enabled()) {
			return vec3;
		}

		return vec3.scale(SPEED_MULTIPLIER.get().floatValue());
	}

	public static boolean shouldResetTracking(ShulkerBullet self) {
		Entity target = self.getOwner();
		return target != null && self.distanceTo(target) < TRACKING_RANGE.get();
	}
}
