package io.github.junyali.unfaircraft.mixin.block;

import io.github.junyali.unfaircraft.feature.world.FurnaceExplosion;
import io.github.junyali.unfaircraft.feature.world.FurnaceTheft;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AbstractFurnaceBlockEntity.class)
public abstract class AbstractFurnaceBlockEntityMixin {
	@Shadow
	int litTime;

	@Unique
	private int unfaircraft$continuousCookTime = 0;

	@Inject(
			method = "serverTick",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/world/level/block/entity/AbstractFurnaceBlockEntity;setRecipeUsed(Lnet/minecraft/world/item/crafting/RecipeHolder;)V",
					shift = At.Shift.AFTER
			)
	)
	private static void unfaircraft$smelt(Level level, BlockPos pos, BlockState state, AbstractFurnaceBlockEntity blockEntity, CallbackInfo ci) {
		FurnaceTheft.onSmelt(level, blockEntity);
	}

	@SuppressWarnings("DataFlowIssue")
	@Inject(
			method = "serverTick",
			at = @At("TAIL")
	)
	private static void unfaircraft$serverTick(Level level, BlockPos pos, BlockState state, AbstractFurnaceBlockEntity blockEntity, CallbackInfo ci) {
		AbstractFurnaceBlockEntityMixin self = (AbstractFurnaceBlockEntityMixin) (Object) blockEntity;
		self.litTime = FurnaceTheft.stealFuel(level, self.litTime);
		self.unfaircraft$continuousCookTime = FurnaceExplosion.tick(level, pos, state, self.unfaircraft$continuousCookTime);
	}
}
