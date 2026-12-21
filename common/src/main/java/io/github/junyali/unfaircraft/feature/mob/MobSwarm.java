package io.github.junyali.unfaircraft.feature.mob;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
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
	public static final UnfairFeature PHANTOM = UnfairFeature.of("mob", "phantom_swarm", "Phantoms spawn in bigger swarms");
	private static final Option<Double> PHANTOM_CHANCE = PHANTOM.chance("chance", 0.5, "Chance (0-1) for a naturally spawned phantom to bring extras");
	private static final Option<Integer> PHANTOM_MIN = PHANTOM.range("min", 1, 0, 16, "Fewest extra phantoms");
	private static final Option<Integer> PHANTOM_MAX = PHANTOM.range("max", 3, 0, 16, "Most extra phantoms");

	public static final UnfairFeature GHAST = UnfairFeature.of("mob", "ghast_swarm", "Ghasts spawn in groups");
	private static final Option<Double> GHAST_CHANCE = GHAST.chance("chance", 0.35, "Chance (0-1) for a naturally spawned ghast to bring extras");
	private static final Option<Integer> GHAST_MIN = GHAST.range("min", 1, 0, 16, "Fewest extra ghasts");
	private static final Option<Integer> GHAST_MAX = GHAST.range("max", 2, 0, 16, "Most extra ghasts");

	public static final UnfairFeature BLAZE = UnfairFeature.of("mob", "blaze_swarm", "Blaze spawners spawn extra blazes");
	private static final Option<Double> BLAZE_CHANCE = BLAZE.chance("chance", 0.3, "Chance (0-1) for a blaze from a spawner to bring extras");
	private static final Option<Integer> BLAZE_MIN = BLAZE.range("min", 1, 0, 16, "Fewest extra blazes");
	private static final Option<Integer> BLAZE_MAX = BLAZE.range("max", 2, 0, 16, "Most extra blazes");

	public static void onSpawn(Mob mob, ServerLevel level, DifficultyInstance difficulty, MobSpawnType spawnType) {
		if (mob instanceof Phantom) {
			if (spawnType != MobSpawnType.NATURAL) {
				return;
			}

			if (!PHANTOM.enabled()) {
				return;
			}

			summon(mob, level, difficulty, EntityType.PHANTOM, PHANTOM_CHANCE.get().floatValue(), PHANTOM_MIN.get(), PHANTOM_MAX.get());
		} else if (mob instanceof Ghast) {
			if (spawnType != MobSpawnType.NATURAL) {
				return;
			}

			if (!GHAST.enabled()) {
				return;
			}

			summon(mob, level, difficulty, EntityType.GHAST, GHAST_CHANCE.get().floatValue(), GHAST_MIN.get(), GHAST_MAX.get());
		} else if (mob instanceof Blaze) {
			if (spawnType != MobSpawnType.SPAWNER) {
				return;
			}

			if (!BLAZE.enabled()) {
				return;
			}

			summon(mob, level, difficulty, EntityType.BLAZE, BLAZE_CHANCE.get().floatValue(), BLAZE_MIN.get(), BLAZE_MAX.get());
		}
	}

	private static void summon(Mob mob, ServerLevel level, DifficultyInstance difficulty, EntityType<? extends Mob> type, float summonChance, int min, int max) {
		if (level.random.nextDouble() < summonChance) {
			int extras = min + level.random.nextInt(Math.max(max - min, 0) + 1);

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
