package io.github.junyali.unfaircraft.feature.combat;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import io.github.junyali.unfaircraft.util.DelayedTasks;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.TickTask;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public final class BowWobble {
	public static final UnfairFeature FEATURE = UnfairFeature.of("combat", "bow_wobble", "Arrows may wobble off course");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.25, "Chance (0-1) for a fired arrow to wobble");
	private static final Option<Double> DEVIATION = FEATURE.range("deviation", 0.8, 0.0, 10.0, "How far a wobble can shift the arrow's velocity, in blocks per tick");

	public static void onRelease(Level level, LivingEntity entity) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (!level.isClientSide && entity instanceof Player player) {
			if (level.random.nextFloat() < CHANCE.get().floatValue()) {
				for (int delay = 1; delay <= 5; delay++) {
					final int tickDelay = delay;
					DelayedTasks.schedule((ServerLevel) level, tickDelay, () -> level.getEntitiesOfClass(AbstractArrow.class, player.getBoundingBox().inflate(10.0f))
							.stream()
							.filter(arrow -> arrow.getOwner() == player)
							.filter(arrow -> arrow.tickCount < 10)
							.forEach(arrow -> {
								Vec3 currentMotion = arrow.getDeltaMovement();
								Vec3 wonkyMotion = new Vec3(
										currentMotion.x + (level.random.nextDouble() - 0.5) * DEVIATION.get(),
										currentMotion.y + (level.random.nextDouble() - 0.5) * DEVIATION.get(),
										currentMotion.z + (level.random.nextDouble() - 0.5) * DEVIATION.get()
								);
								arrow.setDeltaMovement(wonkyMotion);
								arrow.hasImpulse = true;
								if (tickDelay == 1) {
									level.playSound(null, arrow.getX(), arrow.getY(), arrow.getZ(), SoundEvents.ARROW_SHOOT, SoundSource.PLAYERS, 0.5f, 0.7f);
								}
							}));
				}
			}
		}
	}
}
