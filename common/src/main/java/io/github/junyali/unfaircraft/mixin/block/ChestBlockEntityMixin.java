package io.github.junyali.unfaircraft.mixin.block;

import io.github.junyali.unfaircraft.feature.world.HungryChest;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ChestBlockEntity.class)
public abstract class ChestBlockEntityMixin {
	@Inject(
			method = "startOpen",
			at = @At("TAIL")
	)
	private void unfaircraft$startOpen(Player player, CallbackInfo ci) {
		HungryChest.onOpen((ChestBlockEntity) (Object) this);
	}
}
