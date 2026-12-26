package io.github.junyali.unfaircraft.config;

import io.github.junyali.unfaircraft.difficulty.UnfaircraftDifficulty;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;

public final class Option<T> implements Supplier<T> {
	private final List<String> path;
	private final String comment;
	private final Tiered<T> values;
	@Nullable
	private final T min;
	@Nullable
	private final T max;
	private final BooleanSupplier configured;
	private Supplier<T> source;

	public Option(List<String> path, String comment, Tiered<T> values, @Nullable T min, @Nullable T max, BooleanSupplier configured) {
		this.path = path;
		this.comment = comment;
		this.values = values;
		this.min = min;
		this.max = max;
		this.configured = configured;
		this.source = values::unfair;
	}

	@Override
	public T get() {
		return configured.getAsBoolean() ? source.get() : values.get(UnfaircraftDifficulty.current());
	}

	public void bind(Supplier<T> source) {
		this.source = source;
	}

	public List<String> path() {
		return path;
	}

	public String name() {
		return path.getLast();
	}

	public String comment() {
		return comment;
	}

	public T defaultValue() {
		return values.unfair();
	}

	@Nullable
	public T min() {
		return min;
	}

	@Nullable
	public T max() {
		return max;
	}
}
