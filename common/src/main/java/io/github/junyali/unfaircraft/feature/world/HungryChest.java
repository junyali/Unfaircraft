package io.github.junyali.unfaircraft.feature.world;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.ChestBlockEntity;

import java.util.ArrayList;
import java.util.List;

public final class HungryChest {
	public static final UnfairFeature FEATURE = UnfairFeature.of("world", "hungry_chest", "Chests may eat their contents");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.15, "Chance (0-1) for a chest to eat items when opened");
	private static final Option<Integer> ITEMS_MIN = FEATURE.range("items_min", 1, 1, 64, "Fewest items eaten at once");
	private static final Option<Integer> ITEMS_MAX = FEATURE.range("items_max", 32, 1, 64, "Most items eaten at once");

	public static void onOpen(ChestBlockEntity chest) {
		if (!FEATURE.enabled()) {
			return;
		}

		Level level = chest.getLevel();

		if (level != null && !level.isClientSide() && level.random.nextFloat() < CHANCE.get().floatValue()) {
			List<Integer> nonEmptySlots = new ArrayList<>();
			for (int i = 0; i < chest.getContainerSize(); i++) {
				if (!chest.getItem(i).isEmpty()) {
					nonEmptySlots.add(i);
				}
			}

			if (!nonEmptySlots.isEmpty()) {
				int slotIndex = nonEmptySlots.get(level.random.nextInt(nonEmptySlots.size()));
				ItemStack stack = chest.getItem(slotIndex);

				int minEat = ITEMS_MIN.get();
				int maxEat = Math.min(ITEMS_MAX.get(), stack.getCount());
				int toEat = minEat;

				if (maxEat > minEat) {
					toEat = minEat + level.random.nextInt(maxEat - minEat + 1);
				}

				stack.shrink(toEat);
				chest.setItem(slotIndex, stack);

				BlockPos pos = chest.getBlockPos();
				level.playSound(null, pos.getX(), pos.getY(), pos.getZ(), SoundEvents.PLAYER_BURP, SoundSource.BLOCKS, 0.5f, 0.7f + level.random.nextFloat() * 0.6f);
			}
		}
	}
}
