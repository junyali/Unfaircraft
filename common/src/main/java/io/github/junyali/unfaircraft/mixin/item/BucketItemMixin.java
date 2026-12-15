package io.github.junyali.unfaircraft.mixin.item;

import io.github.junyali.unfaircraft.feature.item.BucketFail;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BucketItem.class)
public abstract class BucketItemMixin {
	@Inject(
			method = "use",
			at = @At("HEAD"),
			cancellable = true
	)
	private void unfaircraft$use(Level level, Player player, InteractionHand hand, CallbackInfoReturnable<InteractionResultHolder<ItemStack>> cir) {
		InteractionResultHolder<ItemStack> result = BucketFail.onUse(level, player, hand);
		if (result != null) {
			cir.setReturnValue(result);
		}
	}
}
