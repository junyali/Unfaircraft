package io.github.junyali.unfaircraft.feature;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.config.Tiered;
import io.github.junyali.unfaircraft.difficulty.UnfaircraftDifficulty;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class UnfairFeature {
	private final String category;
	private final String name;
	private final String description;
	@Nullable
	private final UnfaircraftDifficulty minimum;
	private final List<Option<?>> options = new ArrayList<>();
	private final Option<Boolean> customize;
	private final Option<Boolean> enabled;

	private UnfairFeature(String category, String name, String description, @Nullable UnfaircraftDifficulty minimum) {
		this.category = category;
		this.name = name;
		this.description = description;
		this.minimum = minimum;
		this.customize = add("customize", "Use these values instead of the world's Unfairness. Fair is equivalent to Vanilla", Tiered.of(false), null, null, true);
		this.enabled = add("enabled", description, Tiered.of(minimum == UnfaircraftDifficulty.UNFAIR), null, null, true);
	}

	public static UnfairFeature of(String category, String name, String description) {
		return of(category, name, description, UnfaircraftDifficulty.UNFAIR);
	}

	public static UnfairFeature of(String category, String name, String description, UnfaircraftDifficulty minimum) {
		return new UnfairFeature(category, name, description, minimum);
	}

	public static UnfairFeature disabledByDefault(String category, String name, String description) {
		return new UnfairFeature(category, name, description, null);
	}

	public boolean enabled() {
		UnfaircraftDifficulty level = UnfaircraftDifficulty.current();
		if (level == UnfaircraftDifficulty.FAIR) {
			return false;
		}

		if (customize.get()) {
			return enabled.get();
		}

		return minimum != null && level.isAtLeast(minimum);
	}

	public Option<Boolean> flag(String key, boolean defaultValue, String comment) {
		return add(key, comment, Tiered.of(defaultValue), null, null, false);
	}

	public Option<Double> chance(String key, double defaultValue, String comment) {
		return chance(key, Tiered.of(defaultValue), comment);
	}

	public Option<Double> chance(String key, Tiered<Double> values, String comment) {
		return range(key, values, 0.0, 1.0, comment);
	}

	public Option<Double> range(String key, double defaultValue, double min, double max, String comment) {
		return range(key, Tiered.of(defaultValue), min, max, comment);
	}

	public Option<Double> range(String key, Tiered<Double> values, double min, double max, String comment) {
		return add(key, comment, values, min, max, false);
	}

	public Option<Integer> range(String key, int defaultValue, int min, int max, String comment) {
		return range(key, Tiered.of(defaultValue), min, max, comment);
	}

	public Option<Integer> range(String key, Tiered<Integer> values, int min, int max, String comment) {
		return add(key, comment, values, min, max, false);
	}

	public String category() {
		return category;
	}

	public String name() {
		return name;
	}

	public String description() {
		return description;
	}

	public List<Option<?>> options() {
		return Collections.unmodifiableList(options);
	}

	private <T extends Comparable<T>> Option<T> add(String key, String comment, Tiered<T> values, @Nullable T min, @Nullable T max, boolean configOnly) {
		for (T value : values.values()) {
			if ((min != null && value.compareTo(min) < 0) || (max != null && value.compareTo(max) > 0)) {
				throw new IllegalArgumentException(category + "." + name + "." + key + " value " + value + " is outside " + min + " to " + max);
			}
		}

		Option<T> option = new Option<>(List.of(category, name, key), comment, values, min, max, configOnly ? () -> true : Objects.requireNonNull(customize)::get);
		options.add(option);
		return option;
	}
}
