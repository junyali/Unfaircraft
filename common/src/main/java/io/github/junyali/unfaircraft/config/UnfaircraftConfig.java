package io.github.junyali.unfaircraft.config;

import io.github.junyali.unfaircraft.Unfaircraft;

import java.util.List;

public class UnfaircraftConfig {
	private static final OptionBuilder BUILDER = new OptionBuilder();

	public static final Option<Boolean> ENABLE_UNFAIR_MODE;
	public static final Option<Boolean> ENABLE_NIGHTMARE_MODE;

	public static final NightmareEvent NIGHTMARE_EVENT;
	public static final Bed BED;
	public static final Shield SHIELD;
	public static final Player PLAYER;
	public static final ItemDurability ITEM_DURABILITY;
	public static final Bow BOW;
	public static final Chest CHEST;
	public static final Anvil ANVIL;
	public static final Minecart MINECART;
	public static final Food FOOD;
	public static final CaveCarver CAVE_CARVER;
	public static final Ore ORE;
	public static final LootTable LOOT_TABLE;
	public static final Sapling SAPLING;
	public static final Farmland FARMLAND;
	public static final MobDetection MOB_DETECTION;
	public static final BlockInteraction BLOCK_INTERACTION;
	public static final Bucket BUCKET;
	public static final Armour ARMOUR;
	public static final Totem TOTEM;
	public static final Knockback KNOCKBACK;
	public static final DamageReflection DAMAGE_REFLECTION;
	public static final Creeper CREEPER;
	public static final Skeleton SKELETON;
	public static final Enderman ENDERMAN;
	public static final Zombie ZOMBIE;
	public static final Potion POTION;
	public static final MobRegen MOB_REGEN;
	public static final SetFire SET_FIRE;
	public static final FoodData FOOD_DATA;
	public static final DrunkJumping DRUNK_JUMPING;
	public static final MerchantOffer MERCHANT_OFFER;
	public static final IronGolem IRON_GOLEM;
	public static final Mob MOB;
	public static final Weather WEATHER;
	public static final Phantom PHANTOM;
	public static final Block BLOCK;
	public static final Ghast GHAST;
	public static final Blaze BLAZE;
	public static final EnderDragon ENDER_DRAGON;
	public static final EndCrystal END_CRYSTAL;
	public static final Shulker SHULKER;
	public static final Door DOOR;
	public static final Furnace FURNACE;
	public static final Glass GLASS;

	public static boolean isEnabled(Option<Boolean> featureToggle) {
		return ENABLE_UNFAIR_MODE.get() && featureToggle.get();
	}

	private static String getTranslation(String section, String config) {
		return Unfaircraft.MOD_ID + ".config." + section + "." + config;
	}

	public static class NightmareEvent {
		public final Option<Double> chance;

		private NightmareEvent(OptionBuilder builder) {
			builder.push("nightmare_event");
			chance = builder.comment("Chance for a nightmare event to happen every second")
					.translation(getTranslation("nightmare_event", "chance"))
					.defineInRange("chance", 0.05, 0.0, 1.0);
			builder.pop();
		}
	}

	public static class Bed {
		public final Option<Boolean> enabled;
		public final Option<Double> explosionChance;
		public final Option<Double> explosionRadius;
		public final Option<Double> fireChance;
		public final Option<Integer> fireDuration;

		private Bed(OptionBuilder builder) {
			builder.push("bed");
			enabled = builder.comment("Enable Bed mixin")
					.translation(getTranslation("bed", "enabled"))
					.define("enabled", true);
			explosionChance = builder.comment("Chance for beds to explode on interaction")
					.translation(getTranslation("bed", "explosion_chance"))
					.defineInRange("explosion_chance", 0.25, 0.0, 1.0);
			explosionRadius = builder.comment("Radius for bed explosion")
					.translation(getTranslation("bed", "explosion_radius"))
					.define("explosion_radius", 5.0);
			fireChance = builder.comment("Chance for beds to set player on fire after explosion")
					.translation(getTranslation("bed", "fire_chance"))
					.defineInRange("fire_chance", 0.5, 0.0, 1.0);
			fireDuration = builder.comment("Duration of bed fire in ticks")
					.translation(getTranslation("bed", "fire_duration"))
					.define("fire_duration", 200);
			builder.pop();
		}
	}

	public static class Shield {
		public final Option<Boolean> enabled;
		public final Option<Double> failChance;

		private Shield(OptionBuilder builder) {
			builder.push("shield");
			enabled = builder.comment("Enable Shield mixin")
					.translation(getTranslation("shield", "enabled"))
					.define("enabled", true);
			failChance = builder.comment("Chance for shields to fail to block attacks")
					.translation(getTranslation("shield", "fail_chance"))
					.defineInRange("fail_chance", 0.10, 0.0, 1.0);
			builder.pop();
		}
	}

	public static class Player {
		public final Option<Boolean> enabled;
		public final Option<Double> critFailChance;
		public final Option<Double> selfAttackChance;
		public final Option<Double> attackExhaustionChance;
		public final Option<Double> randomDropChance;
		public final Option<Double> fallDamageDistance;
		public final Option<Double> fallDamageMultiplier;
		public final Option<Double> pickupFailChance;
		public final Option<Boolean> enableBiomeHazards;
		public final Option<Double> groundBreakChance;
		public final Option<Double> lowMiningMoraleChance;
		public final Option<Double> ladderSlipChance;

		private Player(OptionBuilder builder) {
			builder.push("player");
			enabled = builder.comment("Enable Player mixin")
					.translation(getTranslation("player", "enabled"))
					.define("enabled", true);
			critFailChance = builder.comment("Chance for player crit attacks to fail")
					.translation(getTranslation("player", "crit_fail_chance"))
					.defineInRange("crit_fail_chance", 0.25, 0.0, 1.0);
			selfAttackChance = builder.comment("Chance for player attacks to inflict upon themself")
					.translation(getTranslation("player", "self_attack_chance"))
					.defineInRange("self_attack_chance", 0.05, 0.0, 1.0);
			attackExhaustionChance = builder.comment("Chance for player attacks to cause exhaustion upon themself")
					.translation(getTranslation("player", "attack_exhaustion_chance"))
					.defineInRange("attack_exhaustion_chance", 0.2, 0.0, 1.0);
			randomDropChance = builder.comment("Chance per tick for a player to randomly drop their held item")
					.translation(getTranslation("player", "random_drop_chance"))
					.defineInRange("random_drop_chance", 0.0000005, 0.0, 1.0);
			fallDamageDistance = builder.comment("Minimum distance for player to fall to take fall damage")
					.translation(getTranslation("player", "fall_damage_distance"))
					.define("fall_damage_distance", 1.5);
			fallDamageMultiplier = builder.comment("Multiplier for increased fall damage")
					.translation(getTranslation("player", "fall_damage_multiplier"))
					.define("fall_damage_multiplier", 3.0);
			pickupFailChance = builder.comment("Chance for items picked up by the player to vanish")
					.translation(getTranslation("player", "pickup_fail_chance"))
					.defineInRange("pickup_fail_chance", 0.01, 0.0, 1.0);
			enableBiomeHazards = builder.comment("Enable Biome Hazards")
					.translation(getTranslation("player", "enable_biome_hazards"))
					.define("enable_biome_hazards", true);
			groundBreakChance = builder.comment("Chance for the ground to break when moving")
					.translation(getTranslation("player", "ground_break_chance"))
					.defineInRange("ground_break_chance", 0.005, 0.0, 1.0);
			lowMiningMoraleChance = builder.comment("Chance for player to be affected with low morale underground per set interval")
					.translation(getTranslation("player", "low_mining_morale_chance"))
					.defineInRange("low_mining_morale_chance", 0.1, 0.0, 1.0);
			ladderSlipChance = builder.comment("Ladder Slip Chance")
					.translation(getTranslation("player", "ladder_slip_chance"))
					.defineInRange("ladder_slip_chance", 0.1, 0.0, 1.0);
			builder.pop();
		}
	}

	public static class ItemDurability {
		public final Option<Boolean> enabled;
		public final Option<Double> lossChance;
		public final Option<Integer> damageMin;
		public final Option<Integer> damageMax;

		private ItemDurability(OptionBuilder builder) {
			builder.push("item_durability");
			enabled = builder.comment("Enable Item Durability mixin")
					.translation(getTranslation("item_durability", "enabled"))
					.define("enabled", true);
			lossChance = builder.comment("Chance for tiered items to lose extra durability")
					.translation(getTranslation("item_durability", "loss_chance"))
					.defineInRange("loss_chance", 0.05, 0.0, 1.0);
			damageMin = builder.comment("Minimum additional durability damage on items")
					.translation(getTranslation("item_durability", "damage_min"))
					.define("damage_min", 2);
			damageMax = builder.comment("Maximum additional durability damage on items")
					.translation(getTranslation("item_durability", "damage_max"))
					.define("damage_max", 20);
			builder.pop();
		}
	}

	public static class Bow {
		public final Option<Boolean> enabled;
		public final Option<Double> wonkyChance;
		public final Option<Double> projectileDeviation;
		public final Option<Double> misfireChance;
		public final Option<Double> backfireChance;
		public final Option<Double> backfireDamageMin;
		public final Option<Double> backfireDamageMax;

		private Bow(OptionBuilder builder) {
			builder.push("bow");
			enabled = builder.comment("Enable Bow mixin")
					.translation(getTranslation("bow", "enabled"))
					.define("enabled", true);
			wonkyChance = builder.comment("Chance for player arrows to deviate in direction")
					.translation(getTranslation("bow", "wonky_chance"))
					.defineInRange("wonky_chance", 0.25, 0.0, 1.0);
			projectileDeviation = builder.comment("How much player-fired arrows can deviate from their intended path")
					.translation(getTranslation("bow", "projectile_deviation"))
					.define("projectile_deviation", 0.8);
			misfireChance = builder.comment("Chance for player-fired bows to not shoot")
					.translation(getTranslation("bow", "misfire_chance"))
					.defineInRange("misfire_chance", 0.5, 0.0, 1.0);
			backfireChance = builder.comment("Chance for player-fired bows to damage themself when misfiring")
					.translation(getTranslation("bow", "backfire_chance"))
					.defineInRange("backfire_chance", 0.4, 0.0, 1.0);
			backfireDamageMin = builder.comment("Minimum damage from bow backfire")
					.translation(getTranslation("bow", "backfire_damage_min"))
					.define("backfire_damage_min", 2.0);
			backfireDamageMax = builder.comment("Maximum damage from bow backfire")
					.translation(getTranslation("bow", "backfire_damage_max"))
					.define("backfire_damage_max", 20.0);
			builder.pop();
		}
	}

	public static class Chest {
		public final Option<Boolean> enabled;
		public final Option<Double> eatChance;
		public final Option<Integer> eatItemMin;
		public final Option<Integer> eatItemMax;

		private Chest(OptionBuilder builder) {
			builder.push("chest");
			enabled = builder.comment("Enable Chest mixin")
					.translation(getTranslation("chest", "enabled"))
					.define("enabled", true);
			eatChance = builder.comment("Chance for a chest to eat items when opened")
					.translation(getTranslation("chest", "eat_chance"))
					.defineInRange("eat_chance", 0.15, 0.0, 1.0);
			eatItemMin = builder.comment("Minimum number of items a chest will eat at once")
					.translation(getTranslation("chest", "eat_item_min"))
					.define("eat_item_min", 1);
			eatItemMax = builder.comment("Maximum number of items a chest will eat at once")
					.translation(getTranslation("chest", "eat_item_max"))
					.define("eat_item_max", 32);
			builder.pop();
		}
	}

	public static class Anvil {
		public final Option<Boolean> enabled;
		public final Option<Double> instantBreakChance;
		public final Option<Double> costIncreaseChance;
		public final Option<Double> costMultiplierMin;
		public final Option<Double> costMultiplierMax;

		private Anvil(OptionBuilder builder) {
			builder.push("anvil");
			enabled = builder.comment("Enable Anvil mixin")
					.translation(getTranslation("anvil", "enabled"))
					.define("enabled", true);
			instantBreakChance = builder.comment("Chance for anvils to break completely in one use")
					.translation(getTranslation("anvil", "instant_break_chance"))
					.defineInRange("instant_break_chance", 0.1, 0.0, 1.0);
			costIncreaseChance = builder.comment("Chance for anvil repair costs to be multiplied")
					.translation(getTranslation("anvil", "cost_increase_chance"))
					.defineInRange("cost_increase_chance", 0.05, 0.0, 1.0);
			costMultiplierMin = builder.comment("Minimum multiplier for increased anvil repair costs")
					.translation(getTranslation("anvil", "cost_multiplier_min"))
					.define("cost_multiplier_min", 2.0);
			costMultiplierMax = builder.comment("Maximum multiplier for increased anvil repair costs")
					.translation(getTranslation("anvil", "cost_multiplier_max"))
					.define("cost_multiplier_max", 6.0);
			builder.pop();
		}
	}

	public static class Minecart {
		public final Option<Boolean> enabled;
		public final Option<Double> slowdownFactor;
		public final Option<Double> stopChance;
		public final Option<Double> reverseChance;

		private Minecart(OptionBuilder builder) {
			builder.push("minecart");
			enabled = builder.comment("Enable Minecart mixin")
					.translation(getTranslation("minecart", "enabled"))
					.define("enabled", true);
			slowdownFactor = builder.comment("Factor to reduce minecart speed, lower = slower")
					.translation(getTranslation("minecart", "slowdown_factor"))
					.defineInRange("slowdown_factor", 0.5, 0.0, 1.0);
			stopChance = builder.comment("Chance for minecarts to randomly stop each tick")
					.translation(getTranslation("minecart", "stop_chance"))
					.defineInRange("stop_chance", 0.05, 0.0, 1.0);
			reverseChance = builder.comment("Chance for minecarts to randomly reverse direction each tick")
					.translation(getTranslation("minecart", "reverse_chance"))
					.defineInRange("reverse_chance", 0.01, 0.0, 1.0);
			builder.pop();
		}
	}

	public static class Food {
		public final Option<Boolean> enabled;
		public final Option<Double> failChance;
		public final Option<Double> debuffChance;

		private Food(OptionBuilder builder) {
			builder.push("food");
			enabled = builder.comment("Enable Food mixin")
					.translation(getTranslation("food", "enabled"))
					.define("enabled", true);
			failChance = builder.comment("Chance for food to completely fail to restore hunger")
					.translation(getTranslation("food", "fail_chance"))
					.defineInRange("fail_chance", 0.05, 0.0, 1.0);
			debuffChance = builder.comment("Chance for cooked food to give you a harmful effect when consumed")
					.translation(getTranslation("food", "debuff_chance"))
					.defineInRange("debuff_chance", 0.15, 0.0, 1.0);
			builder.pop();
		}
	}

	public static class CaveCarver {
		public final Option<Boolean> enabled;
		public final Option<Double> extraLavaPocketChance;

		private CaveCarver(OptionBuilder builder) {
			builder.push("cave_carver");
			enabled = builder.comment("Enable Cave Carver mixin")
					.translation(getTranslation("cave_carver", "enabled"))
					.define("enabled", true);
			extraLavaPocketChance = builder.comment("Chance for extra lava pockets to generate in caves")
					.translation(getTranslation("cave_carver", "extra_lava_pocket_chance"))
					.defineInRange("extra_lava_pocket_chance", 0.8, 0.0, 1.0);
			builder.pop();
		}
	}

	public static class Ore {
		public final Option<Boolean> enabled;
		public final Option<Double> defaultReplacementChance;
		public final Option<Double> goldReplacementChance;
		public final Option<Double> emeraldReplacementChance;
		public final Option<Double> diamondReplacementChance;
		public final Option<Double> ancientDebrisReplacementChance;

		private Ore(OptionBuilder builder) {
			builder.push("ore");
			enabled = builder.comment("Enable Ore mixin")
					.translation(getTranslation("ore", "enabled"))
					.define("enabled", true);
			defaultReplacementChance = builder.comment("Chance to replace ores in ore veins by default")
					.translation(getTranslation("ore", "default_replacement_chance"))
					.defineInRange("default_replacement_chance", 0.3, 0.0, 1.0);
			goldReplacementChance = builder.comment("Chance to replace ores in gold ore veins")
					.translation(getTranslation("ore", "gold_replacement_chance"))
					.defineInRange("gold_replacement_chance", 0.4, 0.0, 1.0);
			emeraldReplacementChance = builder.comment("Chance to replace ores in emerald ore veins")
					.translation(getTranslation("ore", "emerald_replacement_chance"))
					.defineInRange("emerald_replacement_chance", 0.5, 0.0, 1.0);
			diamondReplacementChance = builder.comment("Chance to replace ores in diamond ore veins")
					.translation(getTranslation("ore", "diamond_replacement_chance"))
					.defineInRange("diamond_replacement_chance", 0.6,  0.0, 1.0);
			ancientDebrisReplacementChance = builder.comment("Chance to replace ores in ancient debris ore veins")
					.translation(getTranslation("ore", "ancient_debris_replacement_chance"))
					.defineInRange("ancient_debris_replacement_chance", 0.5, 0.0, 1.0);
			builder.pop();
		}
	}

	public static class LootTable {
		public final Option<Boolean> enabled;
		public final Option<Double> trollChance;

		private LootTable(OptionBuilder builder) {
			builder.push("loot_table");
			enabled = builder.comment("Enable Loot Table mixin")
					.translation(getTranslation("loot_table", "enabled"))
					.define("enabled", true);
			trollChance = builder.comment("Chance for loot tables to be replaced with troll loot")
					.translation(getTranslation("loot_table", "troll_chance"))
					.defineInRange("troll_chance", 0.05, 0.0, 1.0);
			builder.pop();
		}
	}

	public static class Sapling {
		public final Option<Boolean> enabled;
		public final Option<Double> deathChance;

		private Sapling(OptionBuilder builder) {
			builder.push("sapling");
			enabled = builder.comment("Enable Sapling mixin")
					.translation(getTranslation("sapling", "enabled"))
					.define("enabled", true);
			deathChance = builder.comment("Chance for saplings to 'die' every random tick")
					.translation(getTranslation("sapling", "death_chance"))
					.defineInRange("death_chance", 0.005, 0.0, 1.0);
			builder.pop();
		}
	}

	public static class Farmland {
		public final Option<Boolean> enabled;
		public final Option<Double> revertChance;

		private Farmland(OptionBuilder builder) {
			builder.push("farmland");
			enabled = builder.comment("Enable Farmland mixin")
					.translation(getTranslation("farmland", "enabled"))
					.define("enabled", true);
			revertChance = builder.comment("Chance for farmland blocks to revert every random tick")
					.translation(getTranslation("farmland", "revert_chance"))
					.defineInRange("revert_chance", 0.005, 0.0, 1.0);
			builder.pop();
		}
	}

	public static class MobDetection {
		public final Option<Boolean> enabled;
		public final Option<Double> rangeMultiplier;

		private MobDetection(OptionBuilder builder) {
			builder.push("mob_detection");
			enabled = builder.comment("Enable Mob Detection mixin")
					.translation(getTranslation("mob_detection", "enabled"))
					.define("enabled", true);
			rangeMultiplier = builder.comment("Multiplier for increased mob detection range")
					.translation(getTranslation("mob_detection", "range_multiplier"))
					.define("range_multiplier", 4.0);
			builder.pop();
		}
	}

	public static class BlockInteraction {
		public final Option<Boolean> enabled;
		public final Option<Double> placeFailChance;
		public final Option<Double> breakFailChance;

		private BlockInteraction(OptionBuilder builder) {
			builder.push("block_interaction");
			enabled = builder.comment("Enable Block Interaction mixin")
					.translation(getTranslation("block_interaction", "enabled"))
					.define("enabled", true);
			placeFailChance = builder.comment("Chance for block placements to fail")
					.translation(getTranslation("block_interaction", "place_fail_chance"))
					.defineInRange("place_fail_chance", 0.05, 0.0, 1.0);
			breakFailChance = builder.comment("Chance for block breaking to fail")
					.translation(getTranslation("block_interaction", "break_fail_chance"))
					.defineInRange("break_fail_chance", 0.05, 0.0, 1.0);
			builder.pop();
		}
	}

	public static class Bucket {
		public final Option<Boolean> enabled;
		public final Option<Double> waterFailChance;

		private Bucket(OptionBuilder builder) {
			builder.push("bucket");
			enabled = builder.comment("Enable Bucket mixin")
					.translation(getTranslation("bucket", "enabled"))
					.define("enabled", true);
			waterFailChance = builder.comment("Chance for water bucket placement to fail")
					.translation(getTranslation("bucket", "water_fail_chance"))
					.defineInRange("water_fail_chance", 0.3, 0.0, 1.0);
			builder.pop();
		}
	}

	public static class Armour {
		public final Option<Boolean> enabled;
		public final Option<Double> protectionFailChance;
		public final Option<Double> durabilityLossChance;
		public final Option<Integer> durabilityDamageMin;
		public final Option<Integer> durabilityDamageMax;

		private Armour(OptionBuilder builder) {
			builder.push("armour");
			enabled = builder.comment("Enable Armour mixin")
					.translation(getTranslation("armour", "enabled"))
					.define("enabled", true);
			protectionFailChance = builder.comment("Chance for armour to provide no protection when hit")
					.translation(getTranslation("armour", "protection_fail_chance"))
					.defineInRange("protection_fail_chance", 0.15, 0.0, 1.0);
			durabilityLossChance = builder.comment("Chance for armour to take extra durability damage when hit")
					.translation(getTranslation("armour", "durability_loss_chance"))
					.defineInRange("durability_loss_chance", 0.20, 0.0, 1.0);
			durabilityDamageMin = builder.comment("Minimum extra durability damage to armour")
					.translation(getTranslation("armour", "durability_damage_min"))
					.defineInRange("durability_damage_min", 2, 1, 100);
			durabilityDamageMax = builder.comment("Maximum extra durability damage to armour")
					.translation(getTranslation("armour", "durability_damage_max"))
					.defineInRange("durability_damage_max", 5, 1, 100);
			builder.pop();
		}
	}

	public static class Totem {
		public final Option<Boolean> enabled;
		public final Option<Double> failChance;

		private Totem(OptionBuilder builder) {
			builder.push("totem");
			enabled = builder.comment("Enable Totem mixin")
					.translation(getTranslation("totem", "enabled"))
					.define("enabled", true);
			failChance = builder.comment("Chance for totems of undying to fail to save the player")
					.translation(getTranslation("totem", "fail_chance"))
					.defineInRange("fail_chance", 0.15, 0.0, 1.0);
			builder.pop();
		}
	}

	public static class Knockback {
		public final Option<Boolean> enabled;
		public final Option<Double> chance;
		public final Option<Double> multiplier;

		private Knockback(OptionBuilder builder) {
			builder.push("knockback");
			enabled = builder.comment("Enable Knockback mixin")
					.translation(getTranslation("knockback", "enabled"))
					.define("enabled", true);
			chance = builder.comment("Chance for player to be knocked back when hitting a mob")
					.translation(getTranslation("knockback", "chance"))
					.defineInRange("chance", 0.1, 0.0, 1.0);
			multiplier = builder.comment("Multiplier for knockback effect on player")
					.translation(getTranslation("knockback", "multiplier"))
					.defineInRange("multiplier", 1.5, 1.0, 100.0);
			builder.pop();
		}
	}

	public static class DamageReflection {
		public final Option<Boolean> enabled;
		public final Option<Double> chance;
		public final Option<Integer> percentageMin;
		public final Option<Integer> percentageMax;
		public final Option<Boolean> ignoreThorns;

		private DamageReflection(OptionBuilder builder) {
			builder.push("damage_reflection");
			enabled = builder.comment("Enable Damage Reflection mixin")
					.translation(getTranslation("damage_reflection", "enabled"))
					.define("enabled", true);
			chance = builder.comment("Chance for damage to be reflected back to player")
					.translation(getTranslation("damage_reflection", "chance"))
					.defineInRange("chance", 0.1, 0.0, 1.0);
			percentageMin = builder.comment("Minimum percentage for damage to be reflected back to player")
					.translation(getTranslation("damage_reflection", "percentage_min"))
					.defineInRange("percentage_min", 3, 1, 100);
			percentageMax = builder.comment("Maximum percentage for damage to be reflected back to player")
					.translation(getTranslation("damage_reflection", "percentage_max"))
					.defineInRange("percentage_max", 5, 1, 100);
			ignoreThorns = builder.comment("Ignore thorns when reflecting damage back to player")
					.translation(getTranslation("damage_reflection", "ignore_thorns"))
					.define("ignore_thorns", true);
			builder.pop();
		}
	}

	public static class Creeper {
		public final Option<Boolean> enabled;
		public final Option<Double> fuseSpeedMultiplier;
		public final Option<Double> explosionRadiusMultiplier;

		private Creeper(OptionBuilder builder) {
			builder.push("creeper");
			enabled = builder.comment("Enable Creeper mixin")
					.translation(getTranslation("creeper", "enabled"))
					.define("enabled", true);
			fuseSpeedMultiplier = builder.comment("Multiplier for creeper fuse speed")
					.translation(getTranslation("creeper", "fuse_speed_multiplier"))
					.defineInRange("fuse_speed_multiplier", 5.0, 1.0, 10.0);
			explosionRadiusMultiplier = builder.comment("Multiplier for creeper explosion radius")
					.translation(getTranslation("creeper", "explosion_radius_multiplier"))
					.defineInRange("explosion_radius_multiplier", 1.5, 1.0, 100.0);
			builder.pop();
		}
	}

	public static class Skeleton {
		public final Option<Boolean> enabled;
		public final Option<Double> accuracyMultiplier;
		public final Option<Integer> attackSpeedIncrease;

		private Skeleton(OptionBuilder builder) {
			builder.push("skeleton");
			enabled = builder.comment("Enable Skeleton mixin")
					.translation(getTranslation("skeleton", "enabled"))
					.define("enabled", true);
			accuracyMultiplier = builder.comment("Multiplier for skeleton accuracy")
					.translation(getTranslation("skeleton", "accuracy_multiplier"))
					.defineInRange("accuracy_multiplier", 0.1, 0.0, 1.0);
			attackSpeedIncrease = builder.comment("Number of ticks to reduce from skeleton attack cooldown")
					.translation(getTranslation("skeleton", "attack_speed_increase"))
					.defineInRange("attack_speed_increase", 2, 0, 10);
			builder.pop();
		}
	}

	public static class Enderman {
		public final Option<Boolean> enabled;
		public final Option<Double> proximityAggroRange;
		public final Option<Double> proximityAggroChance;

		private Enderman(OptionBuilder builder) {
			builder.push("enderman");
			enabled = builder.comment("Enable Enderman mixin")
					.translation(getTranslation("enderman", "enabled"))
					.define("enabled", true);
			proximityAggroRange = builder.comment("Range in blocks for enderman to aggro")
					.translation(getTranslation("enderman", "proximity_aggro_range"))
					.defineInRange("proximity_aggro_range", 16.0, 1.0, 64.0);
			proximityAggroChance = builder.comment("Chance per tick for enderman to become aggressive when player is nearby")
					.translation(getTranslation("enderman", "proximity_aggro_chance"))
					.defineInRange("proximity_aggro_chance", 1.0, 0.0, 1.0);
			builder.pop();
		}
	}

	public static class Zombie {
		public final Option<Boolean> enabled;
		public final Option<Double> summonChance;
		public final Option<Integer> summonMin;
		public final Option<Integer> summonMax;

		private Zombie(OptionBuilder builder) {
			builder.push("zombie");
			enabled = builder.comment("Enable Zombie mixin")
					.translation(getTranslation("zombie", "enabled"))
					.define("enabled", true);
			summonChance = builder.comment("Chance for zombie to summon reinforcements when hit")
					.translation(getTranslation("zombie", "summon_chance"))
					.defineInRange("summon_chance", 0.05, 0.0, 1.0);
			summonMin = builder.comment("Minimum number of zombies to summon")
					.translation(getTranslation("zombie", "summon_min"))
					.define("summon_min", 1);
			summonMax = builder.comment("Maximum number of zombies to summon")
					.translation(getTranslation("zombie", "summon_max"))
					.define("summon_max", 3);
			builder.pop();
		}
	}

	public static class Potion {
		public final Option<Boolean> enabled;
		public final Option<Double> backfireChance;

		private Potion(OptionBuilder builder) {
			builder.push("potion");
			enabled = builder.comment("Enable Potion mixin")
					.translation(getTranslation("potion", "enabled"))
					.define("enabled", true);
			backfireChance = builder.comment("Chance for potion effects to backfire on player")
					.translation(getTranslation("potion", "backfire_chance"))
					.defineInRange("backfire_chance", 0.1, 0.0, 1.0);
			builder.pop();
		}
	}

	public static class MobRegen {
		public final Option<Boolean> enabled;
		public final Option<Integer> delay;
		public final Option<Integer> rate;
		public final Option<Double> amount;

		private MobRegen(OptionBuilder builder) {
			builder.push("mob_regen");
			enabled = builder.comment("Enable Mob Regen mixin")
					.translation(getTranslation("mob_regen", "enabled"))
					.define("enabled", true);
			delay = builder.comment("Ticks to wait after damage before mob regen starts")
					.translation(getTranslation("mob_regen", "delay"))
					.defineInRange("delay", 300, 0, 72000);
			rate = builder.comment("How often to regenerate in ticks")
					.translation(getTranslation("mob_regen", "rate"))
					.defineInRange("rate", 20, 0, 1200);
			amount = builder.comment("Health restored per regen tick")
					.translation(getTranslation("mob_regen", "amount"))
					.defineInRange("amount", 0.5, 0.0, 10.0);
			builder.pop();
		}
	}

	public static class SetFire {
		public final Option<Boolean> enabled;
		public final Option<Integer> radius;
		public final Option<Double> chance;
		public final Option<Integer> initialDuration;
		public final Option<Integer> durationIncrease;

		private SetFire(OptionBuilder builder) {
			builder.push("set_fire");
			enabled = builder.comment("Enable Set Fire mixin")
					.translation(getTranslation("set_fire", "enabled"))
					.define("enabled", true);
			radius = builder.comment("Radius to check for fire source blocks around the player")
					.translation(getTranslation("set_fire", "radius"))
					.defineInRange("radius", 3, 1, 16);
			chance = builder.comment("Chance per tick for a player to be set on fire near a heat source")
					.translation(getTranslation("set_fire", "chance"))
					.defineInRange("chance", 0.005, 0.0, 1.0);
			initialDuration = builder.comment("Initial duration for the player to be set on fire")
					.translation(getTranslation("set_fire", "initial_duration"))
					.defineInRange("initial_duration", 40, 20, 6000);
			durationIncrease = builder.comment("Ticks to add to fire duration if player is already on fire")
					.translation(getTranslation("set_fire", "duration_increase"))
					.defineInRange("duration_increase", 20, 1, 6000);
			builder.pop();
		}
	}

	public static class FoodData {
		public final Option<Boolean> enabled;
		public final Option<Double> exhaustionMultiplier;

		private FoodData(OptionBuilder builder) {
			builder.push("food_data");
			enabled = builder.comment("Enable Food Data mixin")
					.translation(getTranslation("food_data", "enabled"))
					.define("enabled", true);
			exhaustionMultiplier = builder.comment("Multiplier for food exhaustion rate")
					.translation(getTranslation("food_data", "exhaustion_multiplier"))
					.defineInRange("exhaustion_multiplier", 3.0, 1.0, 10.0);
			builder.pop();
		}
	}

	public static class DrunkJumping {
		public final Option<Boolean> enabled;

		private DrunkJumping(OptionBuilder builder) {
			builder.push("drunk_jumping");
			enabled = builder.comment("Enable Drunk Jumping mixin")
					.translation(getTranslation("drunk_jumping", "enabled"))
					.define("enabled", false);
			builder.pop();
		}
	}

	public static class MerchantOffer {
		public final Option<Boolean> enabled;
		public final Option<Integer> multiplier;
		public final Option<Boolean> wanderingTraderScamEnabled;
		public final Option<Double> wanderingTraderScamChance;
		public final Option<Boolean> villageRetaliation;

		private MerchantOffer(OptionBuilder builder) {
			builder.push("merchant_offer");
			enabled = builder.comment("Enable Merchant Offer mixin ")
					.translation(getTranslation("merchant_offer", "enabled"))
					.define("enabled", true);
			multiplier = builder.comment("Multiplier for merchant prices")
					.translation(getTranslation("merchant_offer", "multiplier"))
					.define("multiplier", 3);
			wanderingTraderScamEnabled = builder.comment("Enable Wandering Trader Scam Offers")
					.translation(getTranslation("merchant_offer", "wandering_trader_scam_enabled"))
					.define("wandering_trader_scam_enabled", true);
			wanderingTraderScamChance = builder.comment("Chance for Wandering Traders to offer scam trades")
					.translation(getTranslation("merchant_offer", "wandering_trader_scam_chance"))
					.defineInRange("wandering_trader_scam_chance", 0.25, 0.0, 1.0);
			villageRetaliation = builder.comment("Enable Villager Retaliation")
					.translation(getTranslation("merchant_offer", "villager_retaliation"))
					.define("villager_retaliation", true);
			builder.pop();
		}
	}

	public static class IronGolem {
		public final Option<Boolean> enabled;

		private IronGolem(OptionBuilder builder) {
			builder.push("iron_golem");
			enabled = builder.comment("Enable Iron Golem")
					.translation(getTranslation("iron_golem", "enabled"))
					.define("enabled", true);
			builder.pop();
		}
	}

	public static class Mob {
		public final Option<Boolean> hostileRegardlessEnabled;
		public final Option<Boolean> passiveRetaliationEnabled;
		public final Option<Boolean> allowHostileDaylightSpawn;
		public final Option<Double> hostileDaylightSpawnChance;

		private Mob(OptionBuilder builder) {
			builder.push("mob");
			hostileRegardlessEnabled = builder.comment("Make all passive mobs hostile")
					.translation(getTranslation("mob", "hostile_regardless_enabled"))
					.define("hostile_regardless_enabled", true);
			passiveRetaliationEnabled = builder.comment("Allow passive mobs to be able to retaliate")
					.translation(getTranslation("mob", "passive_retaliation_enabled"))
					.define("passive_retaliation_enabled", true);
			allowHostileDaylightSpawn = builder.comment("Allow hostile mobs to spawn in daylight")
					.translation(getTranslation("mob", "allow_hostile_daylight_spawn"))
					.define("allow_hostile_daylight_spawn", true);
			hostileDaylightSpawnChance = builder.comment("Chance for hostile mobs to spawn in daylight")
					.translation(getTranslation("mob", "hostile_daylight_spawn_chance"))
					.defineInRange("hostile_daylight_spawn_chance", 0.02, 0.0, 1.0);
			builder.pop();
		}
	}

	public static class Weather {
		public final Option<Boolean> enabled;
		public final Option<Double> escalateThunderChance;
		public final Option<Double> remainThunderChance;

		private Weather(OptionBuilder builder) {
			builder.push("weather");
			enabled = builder.comment("Enable Weather mixin")
					.translation(getTranslation("weather", "enabled"))
					.define("enabled", true);
			escalateThunderChance = builder.comment("Chance for rain to escalate to thunder each tick")
					.translation(getTranslation("weather", "escalate_thunder_chance"))
					.defineInRange("escalate_thunder_chance", 0.005, 0.0, 1.0);
			remainThunderChance = builder.comment("Chance for thunder to remain as thunder once winding down")
					.translation(getTranslation("weather", "remain_thunder_chance"))
					.defineInRange("remain_thunder_chance", 0.3, 0.0, 1.0);
			builder.pop();
		}
	}

	public static class Phantom {
		public final Option<Boolean> enabled;
		public final Option<Double> summonChance;
		public final Option<Integer> summonMin;
		public final Option<Integer> summonMax;

		private Phantom(OptionBuilder builder) {
			builder.push("phantom");
			enabled = builder.comment("Enable Phantom mixin")
					.translation(getTranslation("phantom", "enabled"))
					.define("enabled", true);
			summonChance = builder.comment("Chance for phantoms to summon additional swarms when spawned")
					.translation(getTranslation("phantom", "summon_chance"))
					.defineInRange("summon_chance", 0.8, 0.0, 1.0);
			summonMin = builder.comment("Minimum number of phantoms to summon")
					.translation(getTranslation("phantom", "summon_min"))
					.define("summon_min", 3);
			summonMax = builder.comment("Maximum number of phantoms to summon")
					.translation(getTranslation("phantom", "summon_max"))
					.define("summon_max", 6);
			builder.pop();
		}
	}

	public static class Block {
		public final Option<Boolean> enabled;
		public final Option<Double> mimicSpawnChance;
		public final Option<Double> caveInChance;
		public final Option<Double> silkTouchFailChance;
		public final Option<Double> fortuneReversalChance;
		public final Option<Double> veinCollapseChance;

		private Block(OptionBuilder builder) {
			builder.push("block");
			enabled = builder.comment("Enable Block mixin")
					.translation(getTranslation("block", "enabled"))
					.define("enabled", true);
			mimicSpawnChance = builder.comment("Chance to spawn mimic entities when mining ores")
					.translation(getTranslation("block", "mimic_spawn_chance"))
					.defineInRange("mimic_spawn_chance", 0.15, 0.0, 1.0);
			caveInChance = builder.comment("Chance for blocks to cave in when mining underground")
					.translation(getTranslation("block", "cave_in_chance"))
					.defineInRange("cave_in_chance", 0.05, 0.0, 1.0);
			silkTouchFailChance = builder.comment("Chance for Silk Touch to fail")
					.translation(getTranslation("block", "silk_touch_fail_chance"))
					.defineInRange("silk_touch_fail_chance", 0.2, 0.0, 1.0);
			fortuneReversalChance = builder.comment("Chance for fortune to reverse effect")
					.translation(getTranslation("block", "fortune_reversal_chance"))
					.defineInRange("fortune_reversal_chance", 0.2, 0.0, 1.0);
			veinCollapseChance = builder.comment("Chance for ore veins to collapse")
					.translation(getTranslation("block", "vein_collapse_chance"))
					.defineInRange("vein_collapse_chance", 0.05, 0.0, 1.0);
			builder.pop();
		}
	}

	public static class Ghast {
		public final Option<Boolean> enabled;
		public final Option<Double> summonChance;
		public final Option<Integer> summonMin;
		public final Option<Integer> summonMax;

		private Ghast(OptionBuilder builder) {
			builder.push("ghast");
			enabled = builder.comment("Enable Ghast mixin")
					.translation(getTranslation("ghast", "enabled"))
					.define("enabled", true);
			summonChance = builder.comment("Chance for ghasts to summon additional swarms when spawned")
					.translation(getTranslation("ghast", "summon_chance"))
					.defineInRange("summon_chance", 0.5, 0.0, 1.0);
			summonMin = builder.comment("Minimum number of ghasts to summon")
					.translation(getTranslation("ghast", "summon_min"))
					.define("summon_min", 2);
			summonMax = builder.comment("Maximum number of ghasts to summon")
					.translation(getTranslation("ghast", "summon_max"))
					.define("summon_max", 4);
			builder.pop();
		}
	}

	public static class Blaze {
		public final Option<Boolean> enabled;
		public final Option<Double> summonChance;
		public final Option<Integer> summonMin;
		public final Option<Integer> summonMax;

		private Blaze(OptionBuilder builder) {
			builder.push("blaze");
			enabled = builder.comment("Enable Blaze mixin")
					.translation(getTranslation("blaze", "enabled"))
					.define("enabled", true);
			summonChance = builder.comment("Chance for blazes to summon additional swarms when spawned")
					.translation(getTranslation("blaze", "summon_chance"))
					.defineInRange("summon_chance", 0.5, 0.0, 1.0);
			summonMin = builder.comment("Minimum number of blazes to summon")
					.translation(getTranslation("blaze", "summon_min"))
					.define("summon_min", 2);
			summonMax = builder.comment("Maximum number of blazes to summon")
					.translation(getTranslation("blaze", "summon_max"))
					.define("summon_max", 4);
			builder.pop();
		}
	}

	public static class EnderDragon {
		public final Option<Boolean> enabled;
		public final Option<Double> healthMultiplier;
		public final Option<Double> speedMultiplier;
		public final Option<Double> aggressionChance;

		private EnderDragon(OptionBuilder builder) {
			builder.push("ender_dragon");
			enabled = builder.comment("Enable Ender Dragon mixin")
					.translation(getTranslation("ender_dragon", "enabled"))
					.define("enabled", true);
			healthMultiplier = builder.comment("Health Multiplier")
					.translation(getTranslation("ender_dragon", "health_multiplier"))
					.define("health_multiplier", 2.0);
			speedMultiplier = builder.comment("Speed Multiplier")
					.translation(getTranslation("ender_dragon", "speed_multiplier"))
					.define("speed_multiplier", 2.5);
			aggressionChance = builder.comment("Chance for Ender Dragon to be more aggressive per tick")
					.translation(getTranslation("ender_dragon", "aggression_chance"))
					.defineInRange("aggression_chance", 0.02, 0.0, 1.0);
			builder.pop();
		}
	}

	public static class EndCrystal {
		public final Option<Boolean> enabled;
		public final Option<Double> healingMultiplier;
		public final Option<Double> explosionRadius;

		private EndCrystal(OptionBuilder builder) {
			builder.push("end_crystal");
			enabled = builder.comment("Enable End Crystal mixin")
					.translation(getTranslation("end_crystal", "enabled"))
					.define("enabled", true);
			healingMultiplier = builder.comment("Healing Multiplier")
					.translation(getTranslation("end_crystal", "healing_multiplier"))
					.define("healing_multiplier", 3.0);
			explosionRadius = builder.comment("Explosion Radius")
					.translation(getTranslation("end_crystal", "explosion_radius"))
					.define("explosion_radius", 12.0);
			builder.pop();
		}
	}

	public static class Shulker {
		public final Option<Boolean> enabled;
		public final Option<Double> bulletMovementVector;
		public final Option<Integer> bulletDistanceTarget;


		private Shulker(OptionBuilder builder) {
			builder.push("shulker");
			enabled = builder.comment("Enable Shulker mixin")
					.translation(getTranslation("shulker", "enabled"))
					.define("enabled", true);
			bulletMovementVector = builder.comment("Shulker Bullet Movement Vector per tick")
					.translation(getTranslation("shulker", "bullet_movement_vector"))
					.define("bullet_movement_vector", 2.2);
			bulletDistanceTarget = builder.comment("Shulker Bullet maximum targetting distance")
					.translation(getTranslation("shulker", "bullet_distance_target"))
					.define("bullet_distance_target", 128);
			builder.pop();
		}
	}

	public static class Door {
		public final Option<Boolean> enabled;
		public final Option<Double> jamChance;

		private Door(OptionBuilder builder) {
			builder.push("door");
			enabled = builder.comment("Enable Door mixin")
					.translation(getTranslation("door", "enabled"))
					.define("enabled", true);
			jamChance = builder.comment("Chance for the door to jam")
					.translation(getTranslation("door", "jam_chance"))
					.defineInRange("jam_chance", 0.2, 0.0, 1.0);
			builder.pop();
		}
	}

	public static class Furnace {
		public final Option<Boolean> enabled;
		public final Option<Double> fuelTheftChance;
		public final Option<Double> smeltTheftChance;
		public final Option<Integer> explosionThreshold;
		public final Option<Double> explosionChance;

		private Furnace(OptionBuilder builder) {
			builder.push("furnace");
			enabled = builder.comment("Enable Furnace mixin")
					.translation(getTranslation("furnace", "enabled"))
					.define("enabled", true);
			fuelTheftChance = builder.comment("Fuel Theft Chance")
					.translation(getTranslation("furnace", "fuel_theft_chance"))
					.defineInRange("fuel_theft_chance", 0.02, 0.0, 1.0);
			smeltTheftChance = builder.comment("Smelt Theft Chance")
					.translation(getTranslation("furnace", "smelt_theft_chance"))
					.defineInRange("smelt_theft_chance", 0.05, 0.0, 1.0);
			explosionThreshold = builder.comment("Explosion Threshold")
					.translation(getTranslation("furnace", "explosion_threshold"))
					.define("explosion_threshold", 1200);
			explosionChance = builder.comment("Explosion Chance per tick")
					.translation(getTranslation("furnace", "explosion_chance"))
					.defineInRange("explosion_chance", 0.01, 0.0, 1.0);
			builder.pop();
		}
	}

	public static class Glass {
		public final Option<Boolean> enabled;
		public final Option<Double> breakChance;

		private Glass(OptionBuilder builder) {
			builder.push("glass");
			enabled = builder.comment("Enable Glass mixin")
					.translation(getTranslation("glass", "enabled"))
					.define("enabled", true);
			breakChance = builder.comment("Break Chance")
					.translation(getTranslation("glass", "break_chance"))
					.defineInRange("break_chance", 0.10, 0.0, 1.0);
			builder.pop();
		}
	}

	static {
		BUILDER.push("general");
		ENABLE_UNFAIR_MODE = BUILDER.comment("Master toggle for Unfaircraft")
				.translation(getTranslation("general", "enable_unfair_mode"))
				.define("enable_unfair_mode", true);
		ENABLE_NIGHTMARE_MODE = BUILDER.comment("Master toggle for Nightmare Mode")
				.translation(getTranslation("general", "enable_nightmare_mode"))
				.define("enable_nightmare_mode", false);
		BUILDER.pop();

		NIGHTMARE_EVENT = new NightmareEvent(BUILDER);
		BED = new Bed(BUILDER);
		SHIELD = new Shield(BUILDER);
		PLAYER = new Player(BUILDER);
		ITEM_DURABILITY = new ItemDurability(BUILDER);
		BOW = new Bow(BUILDER);
		CHEST = new Chest(BUILDER);
		ANVIL = new Anvil(BUILDER);
		MINECART = new Minecart(BUILDER);
		FOOD = new Food(BUILDER);
		CAVE_CARVER = new CaveCarver(BUILDER);
		ORE = new Ore(BUILDER);
		LOOT_TABLE = new LootTable(BUILDER);
		SAPLING = new Sapling(BUILDER);
		FARMLAND = new Farmland(BUILDER);
		MOB_DETECTION = new MobDetection(BUILDER);
		BLOCK_INTERACTION = new BlockInteraction(BUILDER);
		BUCKET = new Bucket(BUILDER);
		ARMOUR = new Armour(BUILDER);
		TOTEM = new Totem(BUILDER);
		KNOCKBACK = new Knockback(BUILDER);
		DAMAGE_REFLECTION = new DamageReflection(BUILDER);
		CREEPER = new Creeper(BUILDER);
		SKELETON = new Skeleton(BUILDER);
		ENDERMAN = new Enderman(BUILDER);
		ZOMBIE = new Zombie(BUILDER);
		POTION = new Potion(BUILDER);
		MOB_REGEN = new MobRegen(BUILDER);
		SET_FIRE = new SetFire(BUILDER);
		FOOD_DATA = new FoodData(BUILDER);
		DRUNK_JUMPING = new DrunkJumping(BUILDER);
		MERCHANT_OFFER = new MerchantOffer(BUILDER);
		IRON_GOLEM = new IronGolem(BUILDER);
		MOB = new Mob(BUILDER);
		WEATHER = new Weather(BUILDER);
		PHANTOM = new Phantom(BUILDER);
		BLOCK = new Block(BUILDER);
		GHAST = new Ghast(BUILDER);
		BLAZE = new Blaze(BUILDER);
		ENDER_DRAGON = new EnderDragon(BUILDER);
		END_CRYSTAL = new EndCrystal(BUILDER);
		SHULKER = new Shulker(BUILDER);
		DOOR = new Door(BUILDER);
		FURNACE = new Furnace(BUILDER);
		GLASS = new Glass(BUILDER);
	}

	public static final List<Option<?>> OPTIONS = BUILDER.build();
}
