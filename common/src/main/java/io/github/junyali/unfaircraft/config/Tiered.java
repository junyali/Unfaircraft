package io.github.junyali.unfaircraft.config;

import io.github.junyali.unfaircraft.difficulty.UnfaircraftDifficulty;

import java.util.List;

public record Tiered<T>(T unfair, T cruel, T diabolical, T nightmare) {
	public static <T> Tiered<T> of (T value) {
		return new Tiered<>(value, value, value, value);
	}

	public static <T> Tiered<T> of(T unfair, T cruel, T diabolical, T nightmare) {
		return new Tiered<>(unfair, cruel, diabolical, nightmare);
	}

	public T get(UnfaircraftDifficulty level) {
		return switch (level) {
			case FAIR, UNFAIR -> unfair;
			case CRUEL -> cruel;
			case DIABOLICAL -> diabolical;
			case NIGHTMARE -> nightmare;
		};
	}

	public List<T> values() {
		return List.of(unfair, cruel, diabolical, nightmare);
	}
}
