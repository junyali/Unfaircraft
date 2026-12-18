package io.github.junyali.unfaircraft.feature.item;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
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
	public static final UnfairFeature FEATURE = UnfairFeature.of("item", "bucket_fail", "Water buckets may fail");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.3, "Chance (0-1) for a water bucket to empty without placing water");

	@Nullable
	public static InteractionResultHolder<ItemStack> onUse(Level level, Player player, InteractionHand hand) {
		if (!FEATURE.enabled()) {
			return null;
		}

		if (level.isClientSide) {
			return null;
		}

		ItemStack stack = player.getItemInHand(hand);

		if (stack.getItem() == Items.WATER_BUCKET) {
			if (level.random.nextFloat() < CHANCE.get().floatValue()) {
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
