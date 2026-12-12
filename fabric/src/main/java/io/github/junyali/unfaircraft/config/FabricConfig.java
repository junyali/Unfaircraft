package io.github.junyali.unfaircraft.config;

import io.github.junyali.unfaircraft.config.UnfaircraftOwoConfig;
import io.wispforest.owo.config.Option.Key;

import java.util.ArrayList;
import java.util.List;

public class FabricConfig {
	public static final UnfaircraftOwoConfig CONFIG = UnfaircraftOwoConfig.createAndLoad();

	public static void init() {
		if (CONFIG.allOptions().size() != UnfaircraftConfig.OPTIONS.size()) {
			throw new IllegalStateException("UCConfig and UnfaircraftConfig have a different number of options");
		}

		for (Option<?> option : UnfaircraftConfig.OPTIONS) {
			bind(option);
		}
	}

	private static <T> void bind(Option<T> option) {
		Key key = key(option.path());
		io.wispforest.owo.config.Option<T> owoOption = CONFIG.optionForKey(key);

		if (owoOption == null || !option.defaultValue().equals(owoOption.defaultValue())) {
			throw new IllegalStateException("UCConfig does not match UnfaircraftConfig at " + key.asString());
		}

		option.bind(owoOption::value);
	}

	private static Key key(List<String> path) {
		List<String> names = new ArrayList<>();
		for (String name : path) {
			names.add(camelCase(name));
		}

		if (names.getFirst().equals("general")) {
			names.removeFirst();
		}

		return new Key(names);
	}

	private static String camelCase(String name) {
		StringBuilder builder = new StringBuilder();
		for (String part : name.split("_")) {
			builder.append(builder.isEmpty() ? part : Character.toUpperCase(part.charAt(0)) + part.substring(1));
		}
		return builder.toString();
	}
}
