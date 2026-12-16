package io.github.junyali.unfaircraft.datagen;

import io.github.junyali.unfaircraft.Unfaircraft;
import io.github.junyali.unfaircraft.config.NeoForgeConfig;
import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import io.github.junyali.unfaircraft.feature.UnfaircraftFeatures;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class UnfaircraftLanguageProvider extends LanguageProvider {
	public UnfaircraftLanguageProvider(PackOutput output, String locale) {
		super(output, Unfaircraft.MOD_ID, locale);
	}

	private void section(String section, String translation, String tooltip) {
		add(Unfaircraft.MOD_ID + ".configuration." + section, translation);
		add(Unfaircraft.MOD_ID + ".configuration." + section + ".button", translation);
		add(Unfaircraft.MOD_ID + ".configuration." + section + ".tooltip", tooltip);
	}

	private void option(Option<?> option) {
		String key = NeoForgeConfig.translationKey(option.path());
		add(key, UnfaircraftFeatures.label(option.name()));
		add(key + ".tooltip", option.comment());
	}

	@Override
	protected void addTranslations() {
		add("pack." + Unfaircraft.MOD_ID + ".description", "Unfaircraft");
		add(Unfaircraft.MOD_ID + ".configuration.title", "Unfaircraft Configuration");
		add(Unfaircraft.MOD_ID + ".configuration.section." + Unfaircraft.MOD_ID + ".server.toml.title", "Unfaircraft");
		add(Unfaircraft.MOD_ID + ".configuration.section." + Unfaircraft.MOD_ID + ".server.toml", "Unfaircraft");

		section("general", "General", "General Configuration");
		option(UnfaircraftFeatures.ENABLE_UNFAIR_MODE);

		for (String category : UnfaircraftFeatures.categories()) {
			String label = UnfaircraftFeatures.label(category);
			section(category, label, label + " Configuration");
		}

		for (UnfairFeature feature : UnfaircraftFeatures.ALL) {
			section(feature.name(), UnfaircraftFeatures.label(feature.name()), feature.description());
			feature.options().forEach(this::option);
		}
	}
}
