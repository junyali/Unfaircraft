package io.github.junyali.unfaircraft.mixin.world;

import io.github.junyali.unfaircraft.feature.world.OreSwap;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(OreFeature.class)
public abstract class OreFeatureMixin {
	@Inject(
			method = "place",
			at = @At("RETURN")
	)
	private void unfaircraft$place(FeaturePlaceContext<OreConfiguration> context, CallbackInfoReturnable<Boolean> cir) {
		if (cir.getReturnValue()) {
			OreSwap.onPlace(context);
		}
	}
}
