package io.github.junyali.unfaircraft.config;

import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Supplier;

public final class Option<T> implements Supplier<T> {
	private final List<String> path;
	private final String comment;
	private final T defaultValue;
	@Nullable
	private final T min;
	@Nullable
	private final T max;
	private Supplier<T> source;

	public Option(List<String> path, String comment, T defaultValue, @Nullable T min, @Nullable T max) {
		this.path = path;
		this.comment = comment;
		this.defaultValue = defaultValue;
		this.min = min;
		this.max = max;
		this.source = () -> defaultValue;
	}

	@Override
	public T get() {
		return source.get();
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
		return defaultValue;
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
