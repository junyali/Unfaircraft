package io.github.junyali.unfaircraft.config;

import net.neoforged.neoforge.common.ModConfigSpec;

import java.util.function.Supplier;

public class NeoForgeConfig {
	public static final ModConfigSpec SPEC = build();

	private static ModConfigSpec build() {
		ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
		for (Option<?> option : UnfaircraftConfig.OPTIONS) {
			define(builder, option);
		}
		return builder.build();
	}

	@SuppressWarnings("unchecked")
	private static <T> void define(ModConfigSpec.Builder builder, Option<T> option) {
		builder.comment(option.comment()).translation(option.translation());

		T value = option.defaultValue();
		Supplier<?> configValue;
		if (option.min() == null || option.max() == null) {
			configValue = builder.define(option.path(), value);
		} else if (value instanceof Double) {
			configValue = builder.defineInRange(option.path(), (Double) value, (Double) option.min(), (Double) option.max());
		} else {
			configValue = builder.defineInRange(option.path(), (Integer) value, (Integer) option.min(), (Integer) option.max());
		}
		option.bind((Supplier<T>) configValue);
	}
}
