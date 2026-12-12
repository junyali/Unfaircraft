package io.github.junyali.unfaircraft.mixin.block;

import io.github.junyali.unfaircraft.feature.mining.FortuneReversal;
import io.github.junyali.unfaircraft.feature.mining.GlassBreak;
import io.github.junyali.unfaircraft.feature.mining.SilkTouchFail;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(Block.class)
public abstract class BlockMixin {
	@Inject(
			method = "getDrops(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/entity/BlockEntity;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/item/ItemStack;)Ljava/util/List;",
			at = @At("RETURN"),
			cancellable = true
	)
	private static void unfaircraft$getDropsReturn(BlockState state, ServerLevel level, BlockPos pos, BlockEntity blockEntity, Entity entity, ItemStack tool, CallbackInfoReturnable<List<ItemStack>> cir) {
		List<ItemStack> reduced = FortuneReversal.reduceDrops(level, tool, cir.getReturnValue());
		if (reduced != null) {
			cir.setReturnValue(reduced);
		}
	}

	@Inject(
			method = "getDrops(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/entity/BlockEntity;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/item/ItemStack;)Ljava/util/List;",
			at = @At("HEAD"),
			cancellable = true
	)
	private static void unfaircraft$getDropsHead(BlockState state, ServerLevel level, BlockPos pos, BlockEntity blockEntity, Entity entity, ItemStack tool, CallbackInfoReturnable<List<ItemStack>> cir) {
		List<ItemStack> drops = SilkTouchFail.dropsWithoutSilkTouch(state, level, pos, blockEntity, entity, tool);
		if (drops != null) {
			cir.setReturnValue(drops);
		}
	}

	@Inject(
			method = "stepOn",
			at = @At("HEAD")
	)
	private void unfaircraft$stepOn(Level level, BlockPos pos, BlockState state, Entity entity, CallbackInfo ci) {
		GlassBreak.onStepOn(level, pos, state, entity);
	}
}
