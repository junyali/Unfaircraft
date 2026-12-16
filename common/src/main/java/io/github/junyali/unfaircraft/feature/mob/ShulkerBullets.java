package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.ShulkerBullet;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

public final class ShulkerBullets {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mob", "shulker_bullets", "Shulker bullets are faster and track for longer");
	private static final Option<Double> SPEED_MULTIPLIER = FEATURE.range("speed_multiplier", 2.2, 0.1, 10.0, "Multiplier for the speed a bullet sets off at");
	private static final Option<Integer> TRACKING_RANGE = FEATURE.range("tracking_range", 128, 0, 256, "Distance in blocks to the target within which bullets keep tracking");

	public static double speedMultiplier() {
		if (!FEATURE.enabled()) {
			return 1.0;
		}

		return SPEED_MULTIPLIER.get();
	}

	public static boolean shouldResetTracking(ShulkerBullet self, @Nullable Entity target) {
		if (!FEATURE.enabled()) {
			return false;
		}

		return target != null && self.distanceTo(target) < TRACKING_RANGE.get();
	}
}
