package io.github.junyali.unfaircraft.feature.food;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;

public final class CookedFoodDebuff {
	public static final UnfairFeature FEATURE = UnfairFeature.of("food", "cooked_food_debuff", "Cooked food may make players ill");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.15, "Chance (0-1) for cooked food to give poison or hunger");

	public static void onEat(Level level, LivingEntity entity, ItemStack stack) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (level.isClientSide()) {
			return;
		}

		if (!isCooked(stack)) {
			return;
		}

		if (!(entity instanceof Player)) {
			return;
		}

		if (entity.level().random.nextFloat() < CHANCE.get().floatValue()) {
			boolean givePoison = entity.level().random.nextBoolean();
			if (givePoison) {
				entity.addEffect(new MobEffectInstance(MobEffects.POISON, 100, 0));
			} else {
				entity.addEffect(new MobEffectInstance(MobEffects.HUNGER, 200, 1));
			}
		}
	}

	public static boolean isCooked(ItemStack stack) {
		Item item = stack.getItem();

		return  item == Items.COOKED_BEEF       ||
				item == Items.COOKED_CHICKEN    ||
				item == Items.COOKED_COD        ||
				item == Items.COOKED_MUTTON     ||
				item == Items.COOKED_RABBIT     ||
				item == Items.COOKED_PORKCHOP   ||
				item == Items.COOKED_SALMON     ||
				item == Items.BAKED_POTATO      ||
				item == Items.BREAD             ||
				item == Items.CAKE              ||
				item == Items.COOKIE            ||
				item == Items.PUMPKIN_PIE;
	}
}
