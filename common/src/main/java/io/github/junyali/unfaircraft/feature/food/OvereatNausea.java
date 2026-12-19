package io.github.junyali.unfaircraft.feature.food;

import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;

public final class OvereatNausea {
	public static final UnfairFeature FEATURE = UnfairFeature.of("food", "overeat_nausea", "Overeating causes nausea");

	public static void onEat(Player player, FoodProperties foodProperties) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (player.level().isClientSide()) {
			return;
		}
		int maxHunger = 20;
		int overflow = Math.max(0, (player.getFoodData().getFoodLevel() + foodProperties.nutrition()) - maxHunger);
		if (overflow > 0) {
			int amplifier = Math.min(2, (overflow - 1) / 2);
			player.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 200 + overflow * 20, amplifier));
		}
	}
}
