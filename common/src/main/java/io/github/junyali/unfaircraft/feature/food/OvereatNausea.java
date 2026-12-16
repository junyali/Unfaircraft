package io.github.junyali.unfaircraft.feature.food;

import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public final class OvereatNausea {
	public static final UnfairFeature FEATURE = UnfairFeature.of("food", "overeat_nausea", "Overeating causes nausea");

	public static int hungerBeforeEat(Level level, LivingEntity entity, int hungerBeforeEat) {
		if (!FEATURE.enabled()) {
			return hungerBeforeEat;
		}

		if (level.isClientSide()) {
			return hungerBeforeEat;
		}

		if (entity instanceof Player player) {
			return player.getFoodData().getFoodLevel();
		}

		return hungerBeforeEat;
	}

	public static int onEat(Level level, LivingEntity entity, ItemStack stack, FoodProperties foodProperties, int hungerBeforeEat) {
		if (!FEATURE.enabled()) {
			return hungerBeforeEat;
		}

		if (level.isClientSide()) {
			return hungerBeforeEat;
		}

		if (!CookedFoodDebuff.isCooked(stack)) {
			return hungerBeforeEat;
		}

		if (!(entity instanceof Player)) {
			return hungerBeforeEat;
		}

		if (hungerBeforeEat < 0) {
			return hungerBeforeEat;
		}

		int nutrition = foodProperties.nutrition();
		int maxHunger = 20;
		int overflow = Math.max(0, (hungerBeforeEat + nutrition) - maxHunger);
		if (overflow > 0) {
			int amplifier = Math.min(2, (overflow - 1) / 2);
			entity.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 200 + overflow * 20, amplifier));
		}

		return -1;
	}
}
