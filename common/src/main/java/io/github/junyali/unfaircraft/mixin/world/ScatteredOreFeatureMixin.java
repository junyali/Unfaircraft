package io.github.junyali.unfaircraft.mixin.world;

import io.github.junyali.unfaircraft.feature.world.OreSwap;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.ScatteredOreFeature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ScatteredOreFeature.class)
public abstract class ScatteredOreFeatureMixin {
	@Redirect(
			method = "place",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/world/level/WorldGenLevel;setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;I)Z"
			)
	)
	private boolean unfaircraft$placeOre(WorldGenLevel level, BlockPos pos, BlockState state, int flags, FeaturePlaceContext<OreConfiguration> context) {
		return level.setBlock(pos, OreSwap.swap(state, context.random()), flags);
	}
}
