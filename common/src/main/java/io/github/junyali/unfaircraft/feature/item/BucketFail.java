package io.github.junyali.unfaircraft.feature.item;

import io.github.junyali.unfaircraft.config.UnfaircraftConfig;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;

public final class BucketFail {
	@Nullable
	public static InteractionResultHolder<ItemStack> onUse(Level level, Player player, InteractionHand hand) {
		if (!UnfaircraftConfig.isEnabled(UnfaircraftConfig.BUCKET.enabled)) {
			return null;
		}

		ItemStack stack = player.getItemInHand(hand);

		if (stack.getItem() == Items.WATER_BUCKET) {
			if (level.random.nextFloat() < UnfaircraftConfig.BUCKET.waterFailChance.get().floatValue()) {
				if (!player.getAbilities().instabuild) {
					player.setItemInHand(hand, new ItemStack(Items.BUCKET));
				}
				level.playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.BUCKET_FILL,  SoundSource.BLOCKS, 1.0f, 1.0f);
				return InteractionResultHolder.sidedSuccess(player.getItemInHand(hand), level.isClientSide());
			}
		}

		return null;
	}
}
