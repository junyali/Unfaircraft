package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.player.Player;

public final class ZombieReinforcements {
	public static void onHurt(Zombie zombie, DamageSource source) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.ZOMBIE.enabled)) {
			return;
		}

		if (zombie.level().isClientSide() || zombie.isDeadOrDying()) {
			return;
		}

		if (!(source.getEntity() instanceof Player)) {
			return;
		}

		if (zombie.level().random.nextFloat() < UnfaircraftConfig.ZOMBIE.summonChance.get()) {
			summonZombies(zombie);
		}
	}

	private static void summonZombies(Zombie zombie) {
		ServerLevel level = (ServerLevel) zombie.level();
		int minZombies = UnfaircraftConfig.ZOMBIE.summonMin.get();
		int maxZombies = UnfaircraftConfig.ZOMBIE.summonMax.get();
		int zombiesToSummon = minZombies + level.random.nextInt(maxZombies - minZombies + 1);
		int summonRadius = 5;

		BlockPos zombiePos = zombie.blockPosition();

		for (int i = 0; i < zombiesToSummon; i++) {
			int offsetX = level.random.nextInt(summonRadius * 2 + 1) - summonRadius;
			int offsetZ = level.random.nextInt(summonRadius * 2 + 1) - summonRadius;
			int offsetY = level.random.nextInt(3) - 1;

			BlockPos spawnPos = zombiePos.offset(offsetX, offsetY, offsetZ);

			Zombie newZombie = EntityType.ZOMBIE.create(level);
			if (newZombie != null) {
				newZombie.moveTo(spawnPos.getX() + 0.5, spawnPos.getY() + 0.5, spawnPos.getZ() + 0.5);
				level.addFreshEntity(newZombie);
			}
		}
	}
}
