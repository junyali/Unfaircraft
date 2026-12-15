package io.github.junyali.unfaircraft.feature.food;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;

import java.util.Map;

public final class SaturationDecay {
	public static FoodProperties modify(LivingEntity entity, FoodProperties foodProperties, Map<ResourceLocation, Integer> eatCounts) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.FOOD.enabled)) {
			return foodProperties;
		}

		if (entity.level().isClientSide()) return foodProperties;
		if (!(entity instanceof Player player)) return foodProperties;

		ItemStack stack = player.getUseItem();
		if (stack.isEmpty()) return foodProperties;

		ResourceLocation key = BuiltInRegistries.ITEM.getKey(stack.getItem());
		eatCounts.merge(key, 1, Integer::sum);
		int count = eatCounts.get(key);
		float scale = Math.max(0.1f, 1.0f - count * 0.2f);

		return new FoodProperties(
				foodProperties.nutrition(),
				foodProperties.saturation() * scale,
				foodProperties.canAlwaysEat(),
				foodProperties.eatDurationTicks(),
				foodProperties.usingConvertsTo(),
				foodProperties.effects()
		);
	}
}
