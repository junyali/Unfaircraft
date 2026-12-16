package io.github.junyali.unfaircraft.feature;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.combat.*;
import io.github.junyali.unfaircraft.feature.food.*;
import io.github.junyali.unfaircraft.feature.item.*;
import io.github.junyali.unfaircraft.feature.mining.*;
import io.github.junyali.unfaircraft.feature.mob.*;
import io.github.junyali.unfaircraft.feature.nightmare.RandomEvents;
import io.github.junyali.unfaircraft.feature.player.*;
import io.github.junyali.unfaircraft.feature.world.*;

import java.util.ArrayList;
import java.util.List;

public final class UnfaircraftFeatures {
	public static final Option<Boolean> ENABLE_UNFAIR_MODE = new Option<>(List.of("general", "enable_unfair_mode"), "Master toggle for Unfaircraft", true, null, null);

	public static final List<UnfairFeature> ALL = List.of(
			DamageReflection.FEATURE,
			KnockbackReversal.FEATURE,
			CritFail.FEATURE,
			SelfHit.FEATURE,
			AttackExhaustion.FEATURE,
			ShieldFail.FEATURE,
			BowMisfire.FEATURE,
			BowWobble.FEATURE,
			TotemFail.FEATURE,
			ArmourFail.FEATURE,
			ArmourWear.FEATURE,

			CreeperBuff.FEATURE,
			SkeletonBuff.FEATURE,
			ZombieReinforcements.FEATURE,
			BabyZombie.FEATURE,
			EndermanAggro.FEATURE,
			MobSwarm.PHANTOM,
			MobSwarm.GHAST,
			MobSwarm.BLAZE,
			MobRegen.FEATURE,
			MobDetection.FEATURE,
			IronGolemBuff.FEATURE,
			AlwaysAngry.FEATURE,
			PassiveRetaliation.FEATURE,
			DaylightSpawns.FEATURE,
			VillagerRetaliation.FEATURE,
			PriceGouging.FEATURE,
			TraderScam.FEATURE,
			ShulkerBullets.FEATURE,
			EnderDragonBuff.FEATURE,
			EndCrystalBuff.FEATURE,

			LavaPockets.FEATURE,
			OreSwap.FEATURE,
			LootTroll.FEATURE,
			SaplingDeath.FEATURE,
			FarmlandRevert.FEATURE,
			Weather.FEATURE,
			BedExplosion.FEATURE,
			HungryChest.FEATURE,
			FurnaceTheft.FEATURE,
			FurnaceExplosion.FEATURE,
			DoorJam.FEATURE,
			AnvilBreak.FEATURE,
			AnvilCost.FEATURE,
			MinecartTrouble.FEATURE,

			CaveIn.FEATURE,
			MimicOre.FEATURE,
			VeinCollapse.FEATURE,
			BreakFail.FEATURE,
			PlaceFail.FEATURE,
			SilkTouchFail.FEATURE,
			FortuneReversal.FEATURE,
			GlassBreak.FEATURE,
			UnstableGround.FEATURE,
			MiningMorale.FEATURE,

			ToolWear.FEATURE,
			BucketFail.FEATURE,
			PotionBackfire.FEATURE,
			PickupVanish.FEATURE,
			RandomDrop.FEATURE,

			EatFail.FEATURE,
			CookedFoodDebuff.FEATURE,
			OvereatNausea.FEATURE,
			SaturationDecay.FEATURE,
			FoodRot.FEATURE,
			HungerDrain.FEATURE,

			FallDamage.FEATURE,
			LadderSlip.FEATURE,
			DrunkJumping.FEATURE,
			BiomeHazards.FEATURE,
			SetFire.FEATURE,

			RandomEvents.FEATURE
	);

	public static List<Option<?>> options() {
		List<Option<?>> options = new ArrayList<>();
		options.add(ENABLE_UNFAIR_MODE);
		for (UnfairFeature feature : ALL) {
			options.addAll(feature.options());
		}
		return options;
	}

	public static List<String> categories() {
		List<String> categories = new ArrayList<>();
		for (UnfairFeature feature : ALL) {
			if (!categories.contains(feature.category())) {
				categories.add(feature.category());
			}
		}
		return categories;
	}

	public static String label(String key) {
		StringBuilder builder = new StringBuilder();
		for (String word : key.split("_")) {
			if (!builder.isEmpty()) {
				builder.append(' ');
			}
			builder.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1));
		}
		return builder.toString();
	}
}
