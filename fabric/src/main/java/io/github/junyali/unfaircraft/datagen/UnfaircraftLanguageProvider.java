package io.github.junyali.unfaircraft.datagen;

import io.github.junyali.unfaircraft.Unfaircraft;
import io.github.junyali.unfaircraft.config.FabricConfig;
import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import io.github.junyali.unfaircraft.feature.UnfaircraftFeatures;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;

import java.util.concurrent.CompletableFuture;

public class UnfaircraftLanguageProvider extends FabricLanguageProvider {
	private static final String PREFIX = "text.config." + Unfaircraft.MOD_ID;

	protected UnfaircraftLanguageProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
		super(dataOutput, "en_us", registryLookup);
	}

	private void translateOption(TranslationBuilder translationBuilder, Option<?> option) {
		String key = PREFIX + ".option." + FabricConfig.key(option.path()).asString();
		translationBuilder.add(key, UnfaircraftFeatures.label(option.name()));
		translationBuilder.add(key + ".tooltip", option.comment());
	}

	@Override
	public void generateTranslations(HolderLookup.Provider wrapperLookup, TranslationBuilder translationBuilder) {
		translationBuilder.add(PREFIX + ".title", "Unfaircraft");

		// Mod Menu support
		translationBuilder.add("modmenu.nameTranslation." + Unfaircraft.MOD_ID, "Unfaircraft");
		translationBuilder.add("modmenu.descriptionTranslation." + Unfaircraft.MOD_ID, "Minecraft, but everything hates you");
		translationBuilder.add("modmenu.summaryTranslation." + Unfaircraft.MOD_ID, "Minecraft, but everything hates you");

		translationBuilder.add(PREFIX + ".section.general", "General");
		translateOption(translationBuilder, UnfaircraftFeatures.ENABLE_UNFAIR_MODE);

		for (String category : UnfaircraftFeatures.categories()) {
			translationBuilder.add(PREFIX + ".section." + category, UnfaircraftFeatures.label(category));
		}

		for (UnfairFeature feature : UnfaircraftFeatures.ALL) {
			String key = PREFIX + ".category." + FabricConfig.camelCase(feature.name());
			translationBuilder.add(key, UnfaircraftFeatures.label(feature.name()));
			translationBuilder.add(key + ".tooltip", feature.description());

			for (Option<?> option : feature.options()) {
				translateOption(translationBuilder, option);
			}
		}
	}
}
