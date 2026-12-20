package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.player.Player;

public final class ZombieReinforcements {
	public static final UnfairFeature FEATURE = UnfairFeature.of("mob", "zombie_reinforcements", "Zombies may call reinforcements when hit");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.05, "Chance (0-1) for a zombie to summon more zombies when a player hits it");
	private static final Option<Integer> MIN = FEATURE.range("min", 1, 0, 16, "Fewest zombies to summon");
	private static final Option<Integer> MAX = FEATURE.range("max", 3, 0, 16, "Most zombies to summon");

	public static void onHurt(Zombie zombie, DamageSource source) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (zombie.level().isClientSide() || zombie.isDeadOrDying()) {
			return;
		}

		if (!(source.getEntity() instanceof Player)) {
			return;
		}

		if (zombie.level().random.nextFloat() < CHANCE.get()) {
			summonZombies(zombie);
		}
	}

	private static void summonZombies(Zombie zombie) {
		ServerLevel level = (ServerLevel) zombie.level();
		int minZombies = MIN.get();
		int maxZombies = MAX.get();
		int zombiesToSummon = minZombies + level.random.nextInt(Math.max(maxZombies - minZombies, 0) + 1);
		int summonRadius = 5;

		BlockPos zombiePos = zombie.blockPosition();

		for (int i = 0; i < zombiesToSummon; i++) {
			Zombie newZombie = EntityType.ZOMBIE.create(level);
			if (newZombie == null) {
				return;
			}

			for (int attempt = 0; attempt < 8; attempt++) {
				int offsetX = level.random.nextInt(summonRadius * 2 + 1) - summonRadius;
				int offsetZ = level.random.nextInt(summonRadius * 2 + 1) - summonRadius;
				int offsetY = level.random.nextInt(3) - 1;

				BlockPos spawnPos = zombiePos.offset(offsetX, offsetY, offsetZ);
				if (!SpawnPlacements.isSpawnPositionOk(EntityType.ZOMBIE, level, spawnPos)) {
					continue;
				}

				newZombie.moveTo(spawnPos.getX() + 0.5, spawnPos.getY() + 0.5, spawnPos.getZ() + 0.5);
				if (level.noCollision(newZombie)) {
					level.addFreshEntity(newZombie);
					break;
				}
			}
		}
	}
}
