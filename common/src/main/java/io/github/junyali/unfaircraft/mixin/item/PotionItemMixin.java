package io.github.junyali.unfaircraft.mixin.item;

import io.github.junyali.unfaircraft.feature.item.PotionBackfire;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PotionItem;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PotionItem.class)
public abstract class PotionItemMixin {
	@Unique
	private PotionContents unfaircraft$savedPotionContents;

	@Inject(
			method = "finishUsingItem",
			at = @At("HEAD")
	)
	private void unfaircraft$finishUsingItemHead(ItemStack stack, Level level, LivingEntity entity, CallbackInfoReturnable<ItemStack> cir) {
		unfaircraft$savedPotionContents = stack.get(DataComponents.POTION_CONTENTS);
	}

	@Inject(
			method = "finishUsingItem",
			at = @At("RETURN")
	)
	private void unfaircraft$finishUsingItemReturn(ItemStack stack, Level level, LivingEntity entity, CallbackInfoReturnable<ItemStack> cir) {
		PotionBackfire.onDrink(level, entity, unfaircraft$savedPotionContents);
	}
}
