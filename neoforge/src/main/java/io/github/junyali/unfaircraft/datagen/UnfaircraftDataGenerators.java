package io.github.junyali.unfaircraft.datagen;

import io.github.junyali.unfaircraft.Unfaircraft;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = Unfaircraft.MOD_ID)
public class UnfaircraftDataGenerators {
	@SubscribeEvent
	public static void gatherData(GatherDataEvent event) {
		DataGenerator generator = event.getGenerator();
		PackOutput packOutput = generator.getPackOutput();

		// Client
		generator.addProvider(event.includeClient(), new UnfaircraftLanguageProvider(packOutput, "en_us"));
	}
}
