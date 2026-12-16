package io.github.junyali.unfaircraft.config;

import io.github.junyali.unfaircraft.config.owo.UnfaircraftOwoConfig;
import io.github.junyali.unfaircraft.feature.UnfaircraftFeatures;
import io.wispforest.owo.config.Option.Key;
import io.wispforest.owo.config.annotation.RangeConstraint;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class FabricConfig {
	public static final UnfaircraftOwoConfig CONFIG = UnfaircraftOwoConfig.createAndLoad();

	public static void init() {
		List<Option<?>> options = UnfaircraftFeatures.options();
		if (CONFIG.allOptions().size() != options.size()) {
			throw new IllegalStateException("UCConfig and UnfaircraftFeatures have a different number of options");
		}

		for (Option<?> option : options) {
			bind(option);
		}
	}

	public static Key key(List<String> path) {
		List<String> names = new ArrayList<>();
		for (String name : path.subList(1, path.size())) {
			names.add(camelCase(name));
		}
		return new Key(names);
	}

	private static <T> void bind(Option<T> option) {
		Key key = key(option.path());
		var owoOption = CONFIG.<T>optionForKey(key);

		if (owoOption == null || !option.defaultValue().equals(owoOption.defaultValue()) || !sameRange(option, owoOption.backingField().getAnnotation(RangeConstraint.class))) {
			throw new IllegalStateException("UCConfig does not match UnfaircraftConfig at " + key.asString());
		}

		option.bind(owoOption::value);
	}

	private static boolean sameRange(Option<?> option, @Nullable RangeConstraint range) {
		if (option.min() == null || option.max() == null) {
			return range == null;
		}

		return range != null && ((Number) option.min()).doubleValue() == range.min() && ((Number) option.max()).doubleValue() == range.max();
	}

	public static String camelCase(String name) {
		StringBuilder builder = new StringBuilder();
		for (String part : name.split("_")) {
			builder.append(builder.isEmpty() ? part : Character.toUpperCase(part.charAt(0)) + part.substring(1));
		}
		return builder.toString();
	}
}
