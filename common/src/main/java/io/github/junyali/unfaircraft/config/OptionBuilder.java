package io.github.junyali.unfaircraft.config;

import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public final class OptionBuilder {
	private final List<Option<?>> options = new ArrayList<>();
	private final List<String> currentPath = new ArrayList<>();
	private String comment;
	private String translation;

	public OptionBuilder push(String section) {
		currentPath.add(section);
		return this;
	}

	public OptionBuilder pop() {
		currentPath.removeLast();
		return this;
	}

	public OptionBuilder comment(String comment) {
		this.comment = comment;
		return this;
	}

	public OptionBuilder translation(String translation) {
		this.translation = translation;
		return this;
	}

	public <T> Option<T> define(String name, T defaultValue) {
		return add(name, defaultValue, null, null);
	}

	public Option<Double> defineInRange(String name, double defaultValue, double min, double max) {
		return add(name, defaultValue, min, max);
	}

	public Option<Integer> defineInRange(String name, int defaultValue, int min, int max) {
		return add(name, defaultValue, min, max);
	}

	public List<Option<?>> build() {
		return List.copyOf(options);
	}

	private <T> Option<T> add(String name, T defaultValue, @Nullable T min, @Nullable T max) {
		List<String> path = new ArrayList<>(currentPath);
		path.add(name);
		Option<T> option = new Option<>(List.copyOf(path), comment, translation, defaultValue, min, max);
		options.add(option);
		comment = null;
		translation = null;
		return option;
	}
}
