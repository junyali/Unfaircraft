package io.github.junyali.unfaircraft.config;

import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.Supplier;

public final class Option<T> implements Supplier<T> {
	private final List<String> path;
	private final String comment;
	private final String translation;
	private final T defaultValue;
	@Nullable
	private final T min;
	@Nullable
	private final T max;
	private Supplier<T> source;

	Option(List<String> path, String comment, String translation, T defaultValue, @Nullable T min, @Nullable T max) {
		this.path = path;
		this.comment = comment;
		this.translation = translation;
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

	public String comment() {
		return translation;
	}

	public String translation() {
		return translation;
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
