package io.github.junyali.unfaircraft.feature;

import io.github.junyali.unfaircraft.config.Option;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class UnfairFeature {
	private final String category;
	private final String name;
	private final String description;
	private final List<Option<?>> options = new ArrayList<>();
	private final Option<Boolean> enabled;

	private UnfairFeature(String category, String name, String description, boolean enabledByDefault) {
		this.category = category;
		this.name = name;
		this.description = description;
		this.enabled = flag("enabled", enabledByDefault, description);
	}

	public static UnfairFeature of(String category, String name, String description) {
		return new UnfairFeature(category, name, description, true);
	}

	public static UnfairFeature disabledByDefault(String category, String name, String description) {
		return new UnfairFeature(category, name, description, false);
	}

	public boolean enabled() {
		return UnfaircraftFeatures.ENABLE_UNFAIR_MODE.get() && enabled.get();
	}

	public Option<Boolean> flag(String key, boolean defaultValue, String comment) {
		return add(key, comment, defaultValue, null, null);
	}

	public Option<Double> chance(String key, double defaultValue, String comment) {
		return range(key, defaultValue, 0.0, 1.0, comment);
	}

	public Option<Double> range(String key, double defaultValue, double min, double max, String comment) {
		return add(key, comment, defaultValue, min, max);
	}

	public Option<Integer> range(String key, int defaultValue, int min, int max, String comment) {
		return add(key, comment, defaultValue, min, max);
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

	private <T> Option<T> add(String key, String comment, T defaultValue, @Nullable T min, @Nullable T max) {
		Option<T> option = new Option<>(List.of(category, name, key), comment, defaultValue, min, max);
		options.add(option);
		return option;
	}
}
