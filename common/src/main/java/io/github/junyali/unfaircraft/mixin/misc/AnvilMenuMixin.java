package io.github.junyali.unfaircraft.mixin.misc;

import io.github.junyali.unfaircraft.feature.world.AnvilBreak;
import io.github.junyali.unfaircraft.feature.world.AnvilCost;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AnvilMenu.class)
public abstract class AnvilMenuMixin {
	@ModifyVariable(
			method = "createResult",
			at = @At("STORE"),
			ordinal = 0
	)
	private int unfaircraft$modifyRepairCost(int originalCost) {
		return AnvilCost.modifyCost(originalCost);
	}

	@Inject(
			method = "onTake",
			at = @At("HEAD")
	)
	private void unfaircraft$onTake(Player player, ItemStack stack, CallbackInfo ci) {
		AnvilBreak.onTake(player);
	}
}
