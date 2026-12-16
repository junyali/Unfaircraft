package io.github.junyali.unfaircraft.feature.world;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AbstractFurnaceBlock;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public final class FurnaceTheft {
	public static final UnfairFeature FEATURE = UnfairFeature.of("world", "furnace_theft", "Furnaces may lose progress or ruin what they smelt");
	private static final Option<Double> FUEL_THEFT_CHANCE = FEATURE.chance("fuel_theft_chance", 0.02, "Chance (0-1) per tick for a lit furnace to lose 10 ticks of cooking progress");
	private static final Option<Double> SMELT_THEFT_CHANCE = FEATURE.chance("smelt_theft_chance", 0.05, "Chance (0-1) for a finished smelt to turn into charcoal");

	public static int tick(Level level, BlockState state, AbstractFurnaceBlockEntity blockEntity, int cookingProgress, int cookingTotalTime) {
		if (!FEATURE.enabled()) {
			return cookingProgress;
		}

		if (level.isClientSide()) {
			return cookingProgress;
		}

		if (!state.getValue(AbstractFurnaceBlock.LIT)) {
			return cookingProgress;
		}

		if (level.getRandom().nextFloat() < FUEL_THEFT_CHANCE.get().floatValue()) {
			cookingProgress = Math.max(0, cookingProgress - 10);
		}

		if (cookingProgress >= cookingTotalTime) {
			if (level.getRandom().nextFloat() < SMELT_THEFT_CHANCE.get().floatValue()) {
				ItemStack outputSlot = blockEntity.getItem(2);
				if (!outputSlot.isEmpty()) {
					outputSlot.setCount(0);
					blockEntity.setItem(2, new ItemStack(Items.CHARCOAL));
				}
			}
		}

		return cookingProgress;
	}
}
