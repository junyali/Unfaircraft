package io.github.junyali.unfaircraft.mixin.misc;

import io.github.junyali.unfaircraft.feature.food.HungerDrain;
import net.minecraft.world.food.FoodData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(FoodData.class)
public abstract class FoodDataMixin {
	@Redirect(
			method = "tick",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/world/food/FoodData;addExhaustion(F)V"
			)
	)
	private void unfaircraft$modifyExhaustion(FoodData instance, float exhaustion) {
		instance.addExhaustion(HungerDrain.modifyExhaustion(exhaustion));
	}
}
