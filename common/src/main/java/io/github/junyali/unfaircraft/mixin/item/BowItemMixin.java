package io.github.junyali.unfaircraft.mixin.item;

import io.github.junyali.unfaircraft.feature.combat.BowMisfire;
import io.github.junyali.unfaircraft.feature.combat.BowWobble;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BowItem.class)
public abstract class BowItemMixin {
	@Inject(
			method = "releaseUsing",
			at = @At("TAIL")
	)
	private void unfaircraft$releaseUsingTail(ItemStack stack, Level level, LivingEntity entity, int timeLeft, CallbackInfo ci) {
		BowWobble.onRelease(level, entity);
	}

	@Inject(
			method = "releaseUsing",
			at = @At("HEAD"),
			cancellable = true
	)
	private void unfaircraft$releaseUsingHead(ItemStack stack, Level level, LivingEntity entity, int timeLeft, CallbackInfo ci) {
		if (BowMisfire.onRelease(level, entity)) {
			ci.cancel();
		}
	}
}
