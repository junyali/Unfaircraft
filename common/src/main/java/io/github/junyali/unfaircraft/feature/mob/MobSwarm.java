package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import io.github.junyali.unfaircraft.platform.Services;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.monster.Blaze;
import net.minecraft.world.entity.monster.Ghast;
import net.minecraft.world.entity.monster.Phantom;

public final class MobSwarm {
	public static void onSpawn(Mob mob, ServerLevel level, DifficultyInstance difficulty, MobSpawnType spawnType) {
		if (mob instanceof Phantom) {
			if (spawnType != MobSpawnType.NATURAL) {
				return;
			}

			if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.PHANTOM.enabled)) {
				return;
			}

			summon(mob, level, difficulty, EntityType.PHANTOM, UnfaircraftConfig.PHANTOM.summonChance.get().floatValue(), UnfaircraftConfig.PHANTOM.summonMin.get(), UnfaircraftConfig.PHANTOM.summonMax.get());
		} else if (mob instanceof Ghast) {
			if (spawnType != MobSpawnType.NATURAL) {
				return;
			}

			if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.GHAST.enabled)) {
				return;
			}

			summon(mob, level, difficulty, EntityType.GHAST, UnfaircraftConfig.GHAST.summonChance.get().floatValue(), UnfaircraftConfig.GHAST.summonMin.get(), UnfaircraftConfig.GHAST.summonMax.get());
		} else if (mob instanceof Blaze) {
			if (spawnType != MobSpawnType.SPAWNER) {
				return;
			}

			if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.BLAZE.enabled)) {
				return;
			}

			summon(mob, level, difficulty, EntityType.BLAZE, UnfaircraftConfig.BLAZE.summonChance.get().floatValue(), UnfaircraftConfig.BLAZE.summonMin.get(), UnfaircraftConfig.BLAZE.summonMax.get());
		}
	}

	private static void summon(Mob mob, ServerLevel level, DifficultyInstance difficulty, EntityType<? extends Mob> type, float summonChance, int min, int max) {
		if (level.random.nextDouble() < summonChance) {
			int extras = min + level.random.nextInt(max - min + 1);

			for (int i = 0; i < extras; i++) {
				Mob extra = type.create(level);
				if (extra == null) continue;

				double offsetX = mob.getX() + (mob.getRandom().nextDouble() - 0.5) * 10;
				double offsetZ = mob.getZ() + (mob.getRandom().nextDouble() - 0.5) * 10;
				extra.moveTo(offsetX, mob.getY(), offsetZ, mob.getYRot(), 0.0f);

				Services.PLATFORM.finalizeMobSpawn(extra, level, difficulty, MobSpawnType.TRIGGERED, null);
				level.addFreshEntity(extra);
			}
		}
	}
}
