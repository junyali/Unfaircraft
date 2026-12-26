package io.github.junyali.unfaircraft.difficulty;

import java.util.Locale;

public enum UnfaircraftDifficulty {
	FAIR,
	UNFAIR,
	CRUEL,
	DIABOLICAL,
	NIGHTMARE;

	private static volatile UnfaircraftDifficulty current = FAIR;

	public static UnfaircraftDifficulty current() {
		return current;
	}

	public static void setCurrent(UnfaircraftDifficulty level) {
		current = level;
	}

	public boolean isAtLeast(UnfaircraftDifficulty other) {
		return ordinal() >= other.ordinal();
	}

	public String id() {
		return name().toLowerCase(Locale.ROOT);
	}

	public static UnfaircraftDifficulty byId(String id) {
		for (UnfaircraftDifficulty level : values()) {
			if (level.id().equals(id)) {
				return level;
			}
		}
		return UNFAIR;
	}
}