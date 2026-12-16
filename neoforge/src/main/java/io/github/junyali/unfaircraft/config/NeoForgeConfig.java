package io.github.junyali.unfaircraft.config;

import io.github.junyali.unfaircraft.Unfaircraft;
import io.github.junyali.unfaircraft.feature.UnfaircraftFeatures;
import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.List;
import java.util.function.Supplier;

public class NeoForgeConfig {
	public static final ModConfigSpec SPEC = build();

	public static String translationKey(List<String> path) {
		return Unfaircraft.MOD_ID + ".config." + String.join(".", path);
	}

	private static ModConfigSpec build() {
		ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
		for (Option<?> option : UnfaircraftFeatures.options()) {
			define(builder, option);
		}
		return builder.build();
	}

	@SuppressWarnings("unchecked")
	private static <T> void define(ModConfigSpec.Builder builder, Option<T> option) {
		builder.comment(option.comment()).translation(translationKey(option.path()));

		T value = option.defaultValue();
		Supplier<?> configValue;
		if (value instanceof Boolean) {
			configValue = builder.define(option.path(), ((Boolean) value).booleanValue());
		} else if (value instanceof Double) {
			configValue = builder.defineInRange(option.path(), (Double) value, (Double) option.min(), (Double) option.max());
		} else {
			configValue = builder.defineInRange(option.path(), (Integer) value, (Integer) option.min(), (Integer) option.max());
		}

		Supplier<T> loaded = (Supplier<T>) configValue;
		option.bind(() -> SPEC.isLoaded() ? loaded.get() : value);
	}
}
