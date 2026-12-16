package io.github.junyali.unfaircraft.feature.item;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

public final class RandomDrop {
	public static final UnfairFeature FEATURE = UnfairFeature.of("item", "random_drop", "Players may fumble what they carry");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.0000005, "Chance (0-1) per tick for a player to drop an item");

	private static void dropItemAndPlaySound(Player player, ItemStack stack) {
		player.drop(stack, true);
		player.level().playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.ITEM_PICKUP, SoundSource.PLAYERS, 0.2f, ((player.level().random.nextFloat() - player.level().random.nextFloat()) * 0.7f + 1.0f) * 2.0f);
	}

	public static void tick(LivingEntity entity) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (!(entity instanceof Player player)) {
			return;
		}

		if (!player.level().isClientSide() && player.level().random.nextFloat() < CHANCE.get().floatValue()) {
			ItemStack mainHandItem = player.getItemInHand(InteractionHand.MAIN_HAND);
			if (!mainHandItem.isEmpty()) {
				dropItemAndPlaySound(player, mainHandItem);
				player.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
				return;
			}

			ItemStack offHandItem = player.getItemInHand(InteractionHand.OFF_HAND);
			if (!offHandItem.isEmpty()) {
				dropItemAndPlaySound(player, offHandItem);
				player.setItemInHand(InteractionHand.OFF_HAND, ItemStack.EMPTY);
				return;
			}

			Inventory inventory = player.getInventory();
			for (int i = 0; i < inventory.getContainerSize(); i++) {
				ItemStack stack = inventory.getItem(i);
				if (!stack.isEmpty()) {
					dropItemAndPlaySound(player, stack.copy());
					inventory.setItem(i, ItemStack.EMPTY);
					return;
				}
			}
		}
	}
}
