package io.github.junyali.unfaircraft.feature.world;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;

public final class FurnaceTheft {
	public static final UnfairFeature FEATURE = UnfairFeature.of("world", "furnace_theft", "Furnaces may waste fuel or ruin what they smelt");
	private static final Option<Double> FUEL_THEFT_CHANCE = FEATURE.chance("fuel_theft_chance", 0.02, "Chance (0-1) per tick for a lit furnace to lose 10 ticks of burn time");
	private static final Option<Double> SMELT_THEFT_CHANCE = FEATURE.chance("smelt_theft_chance", 0.01, "Chance (0-1) per smelted item for the furnace output to turn into one charcoal");

	public static int stealFuel(Level level, int litTime) {
		if (!FEATURE.enabled()) {
			return litTime;
		}

		if (litTime > 0 && level.getRandom().nextFloat() < FUEL_THEFT_CHANCE.get().floatValue()) {
			return Math.max(1, litTime - 10);
		}

		return litTime;
	}

	public static void onSmelt(Level level, AbstractFurnaceBlockEntity blockEntity) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (level.getRandom().nextFloat() < SMELT_THEFT_CHANCE.get().floatValue()) {
			blockEntity.setItem(2, new ItemStack(Items.CHARCOAL));
		}
	}
}
