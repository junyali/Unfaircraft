package io.github.junyali.unfaircraft.feature.world;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import io.github.junyali.unfaircraft.mixin.block.AbstractFurnaceBlockEntityMixin;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AbstractFurnaceBlock;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public final class FurnaceTheft {
	public static int tick(Level level, BlockState state, AbstractFurnaceBlockEntity blockEntity, int cookingProgress, int cookingTotalTime) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.FURNACE.enabled)) {
			return cookingProgress;
		}

		if (level.isClientSide()) {
			return cookingProgress;
		}

		if (!state.getValue(AbstractFurnaceBlock.LIT)) {
			return cookingProgress;
		}

		if (level.getRandom().nextFloat() < UnfaircraftConfig.FURNACE.fuelTheftChance.get().floatValue()) {
			cookingProgress = Math.max(0, cookingProgress - 10);
		}

		if (cookingProgress >= cookingTotalTime) {
			if (level.getRandom().nextFloat() < UnfaircraftConfig.FURNACE.smeltTheftChance.get().floatValue()) {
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
