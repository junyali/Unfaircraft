package io.github.junyali.unfaircraft.config.owo;

import io.wispforest.owo.config.Option;
import io.wispforest.owo.config.annotation.*;

@Modmenu(modId = "unfaircraft")
@Sync(Option.SyncMode.OVERRIDE_CLIENT)
@Config(name = "unfaircraft", wrapperName = "UnfaircraftOwoConfig")
public class UCConfig {
	@SectionHeader("general")
	public boolean enableUnfairMode = true;

	@SectionHeader("combat")
	@Nest
	public DamageReflection damageReflection = new DamageReflection();

	@Nest
	public KnockbackReversal knockbackReversal = new KnockbackReversal();

	@Nest
	public CritFail critFail = new CritFail();

	@Nest
	public SelfHit selfHit = new SelfHit();

	@Nest
	public AttackExhaustion attackExhaustion = new AttackExhaustion();

	@Nest
	public ShieldFail shieldFail = new ShieldFail();

	@Nest
	public BowMisfire bowMisfire = new BowMisfire();

	@Nest
	public BowWobble bowWobble = new BowWobble();

	@Nest
	public TotemFail totemFail = new TotemFail();

	@Nest
	public ArmourFail armourFail = new ArmourFail();

	@Nest
	public ArmourWear armourWear = new ArmourWear();

	@SectionHeader("mob")
	@Nest
	public CreeperBuff creeperBuff = new CreeperBuff();

	@Nest
	public SkeletonBuff skeletonBuff = new SkeletonBuff();

	@Nest
	public ZombieReinforcements zombieReinforcements = new ZombieReinforcements();

	@Nest
	public BabyZombie babyZombie = new BabyZombie();

	@Nest
	public EndermanAggro endermanAggro = new EndermanAggro();

	@Nest
	public PhantomSwarm phantomSwarm = new PhantomSwarm();

	@Nest
	public GhastSwarm ghastSwarm = new GhastSwarm();

	@Nest
	public BlazeSwarm blazeSwarm = new BlazeSwarm();

	@Nest
	public MobRegen mobRegen = new MobRegen();

	@Nest
	public MobDetection mobDetection = new MobDetection();

	@Nest
	public IronGolemBuff ironGolemBuff = new IronGolemBuff();

	@Nest
	public AlwaysAngry alwaysAngry = new AlwaysAngry();

	@Nest
	public PassiveRetaliation passiveRetaliation = new PassiveRetaliation();

	@Nest
	public DaylightSpawns daylightSpawns = new DaylightSpawns();

	@Nest
	public VillagerRetaliation villagerRetaliation = new VillagerRetaliation();

	@Nest
	public PriceGouging priceGouging = new PriceGouging();

	@Nest
	public TraderScam traderScam = new TraderScam();

	@Nest
	public ShulkerBullets shulkerBullets = new ShulkerBullets();

	@Nest
	public EnderDragonBuff enderDragonBuff = new EnderDragonBuff();

	@Nest
	public EndCrystalBuff endCrystalBuff = new EndCrystalBuff();

	@SectionHeader("world")
	@Nest
	public LavaPockets lavaPockets = new LavaPockets();

	@Nest
	public OreSwap oreSwap = new OreSwap();

	@Nest
	public LootTroll lootTroll = new LootTroll();

	@Nest
	public SaplingDeath saplingDeath = new SaplingDeath();

	@Nest
	public FarmlandRevert farmlandRevert = new FarmlandRevert();

	@Nest
	public Weather weather = new Weather();

	@Nest
	public BedExplosion bedExplosion = new BedExplosion();

	@Nest
	public HungryChest hungryChest = new HungryChest();

	@Nest
	public FurnaceTheft furnaceTheft = new FurnaceTheft();

	@Nest
	public FurnaceExplosion furnaceExplosion = new FurnaceExplosion();

	@Nest
	public DoorJam doorJam = new DoorJam();

	@Nest
	public AnvilBreak anvilBreak = new AnvilBreak();

	@Nest
	public AnvilCost anvilCost = new AnvilCost();

	@Nest
	public MinecartTrouble minecartTrouble = new MinecartTrouble();

	@SectionHeader("mining")
	@Nest
	public CaveIn caveIn = new CaveIn();

	@Nest
	public MimicOre mimicOre = new MimicOre();

	@Nest
	public VeinCollapse veinCollapse = new VeinCollapse();

	@Nest
	public BreakFail breakFail = new BreakFail();

	@Nest
	public PlaceFail placeFail = new PlaceFail();

	@Nest
	public SilkTouchFail silkTouchFail = new SilkTouchFail();

	@Nest
	public FortuneReversal fortuneReversal = new FortuneReversal();

	@Nest
	public GlassBreak glassBreak = new GlassBreak();

	@Nest
	public UnstableGround unstableGround = new UnstableGround();

	@Nest
	public MiningMorale miningMorale = new MiningMorale();

	@SectionHeader("item")
	@Nest
	public ToolWear toolWear = new ToolWear();

	@Nest
	public BucketFail bucketFail = new BucketFail();

	@Nest
	public PotionBackfire potionBackfire = new PotionBackfire();

	@Nest
	public PickupVanish pickupVanish = new PickupVanish();

	@Nest
	public RandomDrop randomDrop = new RandomDrop();

	@SectionHeader("food")
	@Nest
	public EatFail eatFail = new EatFail();

	@Nest
	public CookedFoodDebuff cookedFoodDebuff = new CookedFoodDebuff();

	@Nest
	public OvereatNausea overeatNausea = new OvereatNausea();

	@Nest
	public SaturationDecay saturationDecay = new SaturationDecay();

	@Nest
	public FoodRot foodRot = new FoodRot();

	@Nest
	public HungerDrain hungerDrain = new HungerDrain();

	@SectionHeader("player")
	@Nest
	public FallDamage fallDamage = new FallDamage();

	@Nest
	public LadderSlip ladderSlip = new LadderSlip();

	@Nest
	public DrunkJumping drunkJumping = new DrunkJumping();

	@Nest
	public BiomeHazards biomeHazards = new BiomeHazards();

	@Nest
	public SetFire setFire = new SetFire();

	@SectionHeader("nightmare")
	@Nest
	public RandomEvents randomEvents = new RandomEvents();

	public static class DamageReflection {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.1;

		@RangeConstraint(min = 1, max = 100)
		public int percentageMin = 3;

		@RangeConstraint(min = 1, max = 100)
		public int percentageMax = 5;

		public boolean ignoreThorns = true;
	}

	public static class KnockbackReversal {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.1;

		@RangeConstraint(min = 1.0, max = 100.0)
		public double multiplier = 1.5;
	}

	public static class CritFail {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.25;
	}

	public static class SelfHit {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.05;
	}

	public static class AttackExhaustion {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.2;
	}

	public static class ShieldFail {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.1;
	}

	public static class BowMisfire {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.5;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double backfireChance = 0.4;

		@RangeConstraint(min = 0.0, max = 1000.0)
		public double backfireDamageMin = 2.0;

		@RangeConstraint(min = 0.0, max = 1000.0)
		public double backfireDamageMax = 20.0;
	}

	public static class BowWobble {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.25;

		@RangeConstraint(min = 0.0, max = 10.0)
		public double deviation = 0.8;
	}

	public static class TotemFail {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.15;
	}

	public static class ArmourFail {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.15;
	}

	public static class ArmourWear {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.2;

		@RangeConstraint(min = 1, max = 100)
		public int damageMin = 2;

		@RangeConstraint(min = 1, max = 100)
		public int damageMax = 5;
	}

	public static class CreeperBuff {
		public boolean enabled = true;

		@RangeConstraint(min = 1.0, max = 10.0)
		public double fuseSpeedMultiplier = 5.0;

		@RangeConstraint(min = 1.0, max = 100.0)
		public double explosionRadiusMultiplier = 1.5;
	}

	public static class SkeletonBuff {
		public boolean enabled = true;

		@RangeConstraint(min = 0.01, max = 1.0)
		public double accuracyMultiplier = 0.1;

		@RangeConstraint(min = 0, max = 10)
		public int attackSpeedIncrease = 2;
	}

	public static class ZombieReinforcements {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.05;

		@RangeConstraint(min = 0, max = 16)
		public int min = 1;

		@RangeConstraint(min = 0, max = 16)
		public int max = 3;
	}

	public static class BabyZombie {
		public boolean enabled = true;
	}

	public static class EndermanAggro {
		public boolean enabled = true;

		@RangeConstraint(min = 1.0, max = 64.0)
		public double range = 16.0;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 1.0;
	}

	public static class PhantomSwarm {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.8;

		@RangeConstraint(min = 0, max = 16)
		public int min = 3;

		@RangeConstraint(min = 0, max = 16)
		public int max = 6;
	}

	public static class GhastSwarm {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.5;

		@RangeConstraint(min = 0, max = 16)
		public int min = 2;

		@RangeConstraint(min = 0, max = 16)
		public int max = 4;
	}

	public static class BlazeSwarm {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.5;

		@RangeConstraint(min = 0, max = 16)
		public int min = 2;

		@RangeConstraint(min = 0, max = 16)
		public int max = 4;
	}

	public static class MobRegen {
		public boolean enabled = true;

		@RangeConstraint(min = 0, max = 72000)
		public int delay = 300;

		@RangeConstraint(min = 1, max = 1200)
		public int interval = 20;

		@RangeConstraint(min = 0.0, max = 10.0)
		public double amount = 0.5;
	}

	public static class MobDetection {
		public boolean enabled = true;

		@RangeConstraint(min = 1.0, max = 64.0)
		public double rangeMultiplier = 4.0;
	}

	public static class IronGolemBuff {
		public boolean enabled = true;
	}

	public static class AlwaysAngry {
		public boolean enabled = true;
	}

	public static class PassiveRetaliation {
		public boolean enabled = true;
	}

	public static class DaylightSpawns {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.02;
	}

	public static class VillagerRetaliation {
		public boolean enabled = true;
	}

	public static class PriceGouging {
		public boolean enabled = true;

		@RangeConstraint(min = 1, max = 64)
		public int multiplier = 3;
	}

	public static class TraderScam {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.25;
	}

	public static class ShulkerBullets {
		public boolean enabled = true;

		@RangeConstraint(min = 0.1, max = 10.0)
		public double speedMultiplier = 2.2;

		@RangeConstraint(min = 0, max = 256)
		public int trackingRange = 128;
	}

	public static class EnderDragonBuff {
		public boolean enabled = true;

		@RangeConstraint(min = 1.0, max = 100.0)
		public double healthMultiplier = 2.0;

		@RangeConstraint(min = 1.0, max = 10.0)
		public double speedMultiplier = 2.5;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double aggressionChance = 0.02;
	}

	public static class EndCrystalBuff {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 100.0)
		public double healingMultiplier = 3.0;

		@RangeConstraint(min = 0.0, max = 64.0)
		public double explosionRadius = 12.0;
	}

	public static class LavaPockets {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.8;
	}

	public static class OreSwap {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double defaultChance = 0.3;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double goldChance = 0.4;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double emeraldChance = 0.5;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double diamondChance = 0.6;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double ancientDebrisChance = 0.5;
	}

	public static class LootTroll {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.05;
	}

	public static class SaplingDeath {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0, decimalPlaces = 3)
		public double chance = 0.005;
	}

	public static class FarmlandRevert {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0, decimalPlaces = 3)
		public double chance = 0.005;
	}

	public static class Weather {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0, decimalPlaces = 3)
		public double escalateThunderChance = 0.005;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double remainThunderChance = 0.3;
	}

	public static class BedExplosion {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.25;

		@RangeConstraint(min = 0.0, max = 32.0)
		public double radius = 5.0;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double fireChance = 0.5;

		@RangeConstraint(min = 0, max = 6000)
		public int fireDuration = 200;
	}

	public static class HungryChest {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.15;

		@RangeConstraint(min = 1, max = 64)
		public int itemsMin = 1;

		@RangeConstraint(min = 1, max = 64)
		public int itemsMax = 32;
	}

	public static class FurnaceTheft {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double fuelTheftChance = 0.02;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double smeltTheftChance = 0.05;
	}

	public static class FurnaceExplosion {
		public boolean enabled = true;

		@RangeConstraint(min = 0, max = 72000)
		public int threshold = 1200;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.01;
	}

	public static class DoorJam {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.2;
	}

	public static class AnvilBreak {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.1;
	}

	public static class AnvilCost {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.05;

		@RangeConstraint(min = 1.0, max = 100.0)
		public double multiplierMin = 2.0;

		@RangeConstraint(min = 1.0, max = 100.0)
		public double multiplierMax = 6.0;
	}

	public static class MinecartTrouble {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double slowdownFactor = 0.5;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double stopChance = 0.05;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double reverseChance = 0.01;
	}

	public static class CaveIn {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.05;
	}

	public static class MimicOre {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.15;
	}

	public static class VeinCollapse {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.05;
	}

	public static class BreakFail {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.05;
	}

	public static class PlaceFail {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.05;
	}

	public static class SilkTouchFail {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.2;
	}

	public static class FortuneReversal {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.2;
	}

	public static class GlassBreak {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.1;
	}

	public static class UnstableGround {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0, decimalPlaces = 3)
		public double chance = 0.005;
	}

	public static class MiningMorale {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.1;
	}

	public static class ToolWear {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.05;

		@RangeConstraint(min = 1, max = 1000)
		public int damageMin = 2;

		@RangeConstraint(min = 1, max = 1000)
		public int damageMax = 20;
	}

	public static class BucketFail {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.3;
	}

	public static class PotionBackfire {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.1;
	}

	public static class PickupVanish {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.01;
	}

	public static class RandomDrop {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0, decimalPlaces = 7)
		public double chance = 0.0000005;
	}

	public static class EatFail {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.05;
	}

	public static class CookedFoodDebuff {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.15;
	}

	public static class OvereatNausea {
		public boolean enabled = true;
	}

	public static class SaturationDecay {
		public boolean enabled = true;
	}

	public static class FoodRot {
		public boolean enabled = true;
	}

	public static class HungerDrain {
		public boolean enabled = true;

		@RangeConstraint(min = 1.0, max = 10.0)
		public double multiplier = 3.0;
	}

	public static class FallDamage {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 256.0)
		public double minDistance = 1.5;

		@RangeConstraint(min = 1.0, max = 100.0)
		public double multiplier = 3.0;
	}

	public static class LadderSlip {
		public boolean enabled = true;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.1;
	}

	public static class DrunkJumping {
		public boolean enabled = false;
	}

	public static class BiomeHazards {
		public boolean enabled = true;
	}

	public static class SetFire {
		public boolean enabled = true;

		@RangeConstraint(min = 1, max = 16)
		public int radius = 3;

		@RangeConstraint(min = 0.0, max = 1.0, decimalPlaces = 3)
		public double chance = 0.005;

		@RangeConstraint(min = 20, max = 6000)
		public int initialDuration = 40;

		@RangeConstraint(min = 1, max = 6000)
		public int durationIncrease = 20;
	}

	public static class RandomEvents {
		public boolean enabled = false;

		@RangeConstraint(min = 0.0, max = 1.0)
		public double chance = 0.05;
	}
}
