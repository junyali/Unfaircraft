package io.github.junyali.unfaircraft.feature.food;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class EatFail {
	public static final UnfairFeature FEATURE = UnfairFeature.of("food", "eat_fail", "Eating may restore nothing");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.05, "Chance (0-1) for food to be eaten without restoring hunger");

	@Nullable
	public static ItemStack onFinishUsing(ItemStack stack, Level level, LivingEntity entity) {
		if (!FEATURE.enabled()) {
			return null;
		}

		if (level.isClientSide) {
			return null;
		}

		if (stack.has(DataComponents.FOOD) && entity instanceof Player player) {
			if (level.random.nextFloat() < CHANCE.get()) {
				ItemStack result = stack.copy();
				result.shrink(1);
				return result;
			}
		}

		return null;
	}
}
