package io.github.junyali.unfaircraft.difficulty;

import io.github.junyali.unfaircraft.Unfaircraft;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;
import org.jetbrains.annotations.NotNull;

public final class UnfaircraftDifficultyData extends SavedData {
	private static final String KEY = "difficulty";
	private static final Factory<UnfaircraftDifficultyData> FACTORY = new Factory<>(UnfaircraftDifficultyData::create, UnfaircraftDifficultyData::read, null);

	private final UnfaircraftDifficulty level;

	private UnfaircraftDifficultyData(UnfaircraftDifficulty level) {
		this.level = level;
	}

	public static UnfaircraftDifficulty load(ServerLevel overworld) {
		return overworld.getDataStorage().computeIfAbsent(FACTORY, Unfaircraft.MOD_ID).level;
	}

	private static UnfaircraftDifficultyData create() {
		UnfaircraftDifficultyData data = new UnfaircraftDifficultyData(UnfaircraftDifficulty.UNFAIR);
		data.setDirty();
		return data;
	}

	private static UnfaircraftDifficultyData read(CompoundTag tag, HolderLookup.Provider registries) {
		return new UnfaircraftDifficultyData(UnfaircraftDifficulty.byId(tag.getString(KEY)));
	}

	@Override
	@NotNull
	public CompoundTag save(CompoundTag tag, @NotNull HolderLookup.Provider registries) {
		tag.putString(KEY, level.id());
		return tag;
	}
}
