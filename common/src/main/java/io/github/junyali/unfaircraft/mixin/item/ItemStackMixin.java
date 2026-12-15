package io.github.junyali.unfaircraft.mixin.item;

import io.github.junyali.unfaircraft.feature.item.ToolWear;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {
	@ModifyVariable(
			method = "hurtAndBreak(ILnet/minecraft/server/level/ServerLevel;Lnet/minecraft/server/level/ServerPlayer;Ljava/util/function/Consumer;)V",
			at = @At("HEAD"),
			argsOnly = true,
			ordinal = 0
	)
	private int unfaircraft$modifyDurabilityDamage(int amount) {
		return ToolWear.modifyDamage((ItemStack) (Object) this, amount);
	}
}
