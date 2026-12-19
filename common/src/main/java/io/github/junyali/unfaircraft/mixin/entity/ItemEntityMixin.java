package io.github.junyali.unfaircraft.mixin.entity;

import io.github.junyali.unfaircraft.feature.item.PickupVanish;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ItemEntity.class)
public abstract class ItemEntityMixin {
	@Redirect(
			method = "playerTouch",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/world/entity/player/Inventory;add(Lnet/minecraft/world/item/ItemStack;)Z"
			)
	)
	private boolean unfaircraft$pickUp(Inventory inventory, ItemStack stack) {
		if (PickupVanish.onPickup(inventory, stack)) {
			stack.setCount(0);
			return true;
		}

		return inventory.add(stack);
	}
}
