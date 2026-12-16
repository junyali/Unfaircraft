package io.github.junyali.unfaircraft.feature.player;

import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public final class DrunkJumping {
	public static final UnfairFeature FEATURE = UnfairFeature.disabledByDefault("player", "drunk_jumping", "Jump height is random");

	public static void onJump(LivingEntity entity) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (entity instanceof Player) {
			Vec3 motion = entity.getDeltaMovement();
			float jumpModification = 1.0f;

			int random = entity.level().random.nextInt(5);
			switch (random) {
				case 1 -> jumpModification = 0.3f;
				case 2 -> jumpModification = 0.8f;
				case 3 -> jumpModification = 1.2f;
				case 4 -> jumpModification = 1.5f;
				case 5 -> jumpModification = 2.0f;
			}

			entity.setDeltaMovement(motion.x, motion.y * jumpModification, motion.z);
		}
	}
}
