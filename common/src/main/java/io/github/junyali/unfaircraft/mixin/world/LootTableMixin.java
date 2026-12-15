package io.github.junyali.unfaircraft.mixin.world;

import io.github.junyali.unfaircraft.feature.world.LootTroll;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootTable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Optional;

@Mixin(LootTable.class)
public abstract class LootTableMixin {
	@Final
	@Shadow
	private Optional<ResourceLocation> randomSequence;

	@Inject(
			method = "getRandomItems(Lnet/minecraft/world/level/storage/loot/LootContext;)Lit/unimi/dsi/fastutil/objects/ObjectArrayList;",
			at = @At("RETURN"),
			cancellable = true
	)
	private void unfaircraft$getRandomItems(LootContext context, CallbackInfoReturnable<ObjectArrayList<ItemStack>> cir) {
		ObjectArrayList<ItemStack> trollLoot = LootTroll.modifyLoot(randomSequence, context, cir.getReturnValue());
		if (trollLoot != null) {
			cir.setReturnValue(trollLoot);
		}
	}
}
