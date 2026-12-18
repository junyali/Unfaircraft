package io.github.junyali.unfaircraft.mixin.misc;

import io.github.junyali.unfaircraft.feature.world.AnvilBreak;
import io.github.junyali.unfaircraft.feature.world.AnvilCost;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.ItemCombinerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AnvilMenu.class)
public abstract class AnvilMenuMixin extends ItemCombinerMenu {
	private AnvilMenuMixin(@Nullable MenuType<?> type, int containerId, Inventory playerInventory, ContainerLevelAccess access) {
		super(type, containerId, playerInventory, access);
	}

	@ModifyArg(
			method = "createResult",
			slice = @Slice(
					from = @At(
							value = "INVOKE",
							target = "Lnet/minecraft/util/Mth;clamp(JJJ)J"
					)
			),
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/world/inventory/DataSlot;set(I)V",
					ordinal = 0
			)
	)
	private int unfaircraft$modifyRepairCost(int originalCost) {
		return AnvilCost.modifyCost(this.player, originalCost);
	}

	@Inject(
			method = "onTake",
			at = @At("HEAD")
	)
	private void unfaircraft$onTake(Player player, ItemStack stack, CallbackInfo ci) {
		AnvilBreak.onTake(player, this.access);
	}
}
