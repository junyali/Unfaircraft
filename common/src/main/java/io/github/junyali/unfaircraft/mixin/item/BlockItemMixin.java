package io.github.junyali.unfaircraft.mixin.item;

import io.github.junyali.unfaircraft.feature.mining.PlaceFail;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockItem.class)
public abstract class BlockItemMixin {
	@Inject(
			method = "place",
			at = @At("HEAD"),
			cancellable = true
	)
	private void unfaircraft$place(BlockPlaceContext context, CallbackInfoReturnable<InteractionResult> cir) {
		if (PlaceFail.onPlace(context)) {
			cir.setReturnValue(InteractionResult.FAIL);
		}
	}
}
