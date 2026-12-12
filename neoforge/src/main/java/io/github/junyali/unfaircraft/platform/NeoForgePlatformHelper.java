package io.github.junyali.unfaircraft.platform;

import io.github.junyali.unfaircraft.platform.services.IPlatformHelper;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.level.ServerLevelAccessor;
import net.neoforged.neoforge.event.EventHooks;
import org.jetbrains.annotations.Nullable;

public class NeoForgePlatformHelper implements IPlatformHelper {
	@Override
	@Nullable
	public SpawnGroupData finalizeMobSpawn(Mob mob, ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType spawnType, @Nullable SpawnGroupData spawnGroupData) {
		return EventHooks.finalizeMobSpawn(mob, level, difficulty, spawnType, spawnGroupData);
	}
}