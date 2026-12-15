package io.github.junyali.unfaircraft.feature.food;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class EatFail {
	@Nullable
	public static ItemStack onFinishUsing(ItemStack stack, Level level, LivingEntity entity) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.FOOD.enabled)) {
			return null;
		}

		if (stack.has(DataComponents.FOOD) && entity instanceof Player player) {
			if (level.random.nextFloat() < UnfaircraftConfig.FOOD.failChance.get()) {
				if (!level.isClientSide) {
					ItemStack result = stack.copy();
					result.shrink(1);
					return result;
				}
			}
		}

		return null;
	}
}
