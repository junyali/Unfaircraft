package io.github.junyali.unfaircraft.mixin.item;

import io.github.junyali.unfaircraft.feature.food.EatFail;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public abstract class ItemMixin {
	@Inject(
			method = "finishUsingItem",
			at = @At("HEAD"),
			cancellable = true
	)
	private void unfaircraft$finishUsingItem(ItemStack stack, Level level, LivingEntity entity, CallbackInfoReturnable<ItemStack> cir) {
		ItemStack result = EatFail.onFinishUsing(stack, level, entity);
		if (result != null) {
			cir.setReturnValue(result);
		}
	}
}
