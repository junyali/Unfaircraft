package io.github.junyali.unfaircraft.feature.nightmare;

import io.github.junyali.unfaircraft.config.Option;
import io.github.junyali.unfaircraft.feature.UnfairFeature;
import io.github.junyali.unfaircraft.util.DelayedTasks;
import net.minecraft.core.BlockPos;
import net.minecraft.server.TickTask;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Skeleton;
import net.minecraft.world.entity.monster.Spider;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.List;

public final class RandomEvents {
	public static final UnfairFeature FEATURE = UnfairFeature.disabledByDefault("nightmare", "random_events", "Random disasters strike players: TNT rain, lightning, armoured mobs, dropped inventories and launches");
	private static final Option<Double> CHANCE = FEATURE.chance("chance", 0.05, "Chance (0-1) every second for an event to hit a random player");

	public static void tick(ServerLevel level) {
		if (!FEATURE.enabled()) {
			return;
		}

		if (level.getGameTime() % 20 != 0) return;

		if (level.random.nextFloat() < CHANCE.get().floatValue()) {
			triggerRandomEvent(level);
		}
	}

	private static void triggerRandomEvent(ServerLevel level) {
		List<ServerPlayer> players = level.players();
		if (players.isEmpty()) return;

		Player randomPlayer = players.get(level.random.nextInt(players.size()));
		int eventType = level.random.nextInt(5);

		switch (eventType) {
			case 0 -> tntRain(level, randomPlayer);
			case 1 -> instantSmite(level, randomPlayer);
			case 2 -> spawnArmouredMobs(level, randomPlayer);
			case 3 -> inventoryDrop(randomPlayer);
			case 4 -> launchPlayer(randomPlayer);
		}
	}

	private static void tntRain(ServerLevel level, Player player) {
		BlockPos playerPos = player.blockPosition();

		for (int i = 0; i < 8 + level.random.nextInt(32); i++) {
			BlockPos tntPos = playerPos.offset(
					level.random.nextInt(16) - 8,
					16 + level.random.nextInt(16),
					level.random.nextInt(16) - 8
			);

			PrimedTnt tnt = new PrimedTnt(level, tntPos.getX(), tntPos.getY(), tntPos.getZ(), null);
			tnt.setFuse(20 + level.random.nextInt(40));
			level.addFreshEntity(tnt);
		}
	}

	private static void instantSmite(ServerLevel level, Player player) {
		for (int i = 0; i < 3 + level.random.nextInt(5); i++) {
			DelayedTasks.schedule(level, (20 * i) + level.random.nextInt(60), () -> {
				LightningBolt lightning = EntityType.LIGHTNING_BOLT.create(level);
				if (lightning != null) {
					BlockPos nearPlayer = player.blockPosition().offset(
							level.random.nextInt(8) - 4,
							0,
							level.random.nextInt(8) - 4
					);
					lightning.moveTo(nearPlayer.getX(), nearPlayer.getY(), nearPlayer.getZ());
					level.addFreshEntity(lightning);
				}
			});
		}
	}

	private static ItemStack createRandomArmourPiece(RandomSource random, String pieceType) {
		Item[] helmets = {Items.LEATHER_HELMET, Items.CHAINMAIL_HELMET, Items.IRON_HELMET, Items.GOLDEN_HELMET, Items.DIAMOND_HELMET};
		Item[] chestplates = {Items.LEATHER_CHESTPLATE, Items.CHAINMAIL_CHESTPLATE, Items.IRON_CHESTPLATE, Items.GOLDEN_CHESTPLATE, Items.DIAMOND_CHESTPLATE};
		Item[] leggings = {Items.LEATHER_LEGGINGS, Items.CHAINMAIL_LEGGINGS, Items.IRON_LEGGINGS, Items.GOLDEN_LEGGINGS, Items.DIAMOND_LEGGINGS};
		Item[] boots = {Items.LEATHER_BOOTS, Items.CHAINMAIL_BOOTS, Items.IRON_BOOTS, Items.GOLDEN_BOOTS, Items.DIAMOND_BOOTS};

		Item selectedItem = switch (pieceType) {
			case "helmet" -> helmets[random.nextInt(helmets.length)];
			case "chestplate" -> chestplates[random.nextInt(chestplates.length)];
			case "leggings" -> leggings[random.nextInt(leggings.length)];
			case "boots" -> boots[random.nextInt(boots.length)];
			default -> throw new IllegalStateException("Unexpected value: " + pieceType);
		};

		return new ItemStack(selectedItem);
	}

	private static ItemStack createRandomWeapon(RandomSource random) {
		Item[] weapons = {Items.WOODEN_SWORD, Items.STONE_SWORD, Items.IRON_SWORD, Items.GOLDEN_SWORD, Items.DIAMOND_SWORD};

		return new ItemStack(weapons[random.nextInt(weapons.length)]);
	}

	private static void spawnArmouredMobs(ServerLevel level, Player player) {
		BlockPos playerPos = player.blockPosition();

		for (int i = 0; i < 8 + level.random.nextInt(8); i++) {
			BlockPos spawnPos = playerPos.offset(
					level.random.nextInt(12) - 6,
					0,
					level.random.nextInt(12) - 6
			);

			while (spawnPos.getY() > level.getMinBuildHeight() && level.getBlockState(spawnPos).isAir()) {
				spawnPos = spawnPos.below();
			}
			spawnPos = spawnPos.above();

			int mobType = level.random.nextInt(4);
			switch (mobType) {
				case 0 -> spawnArmouredZombie(level, spawnPos);
				case 1 -> spawnArmouredSkeleton(level, spawnPos);
				case 2 -> spawnArmouredCreeper(level, spawnPos);
				case 3 -> spawnArmouredSpider(level, spawnPos);
			}
		}
	}

	private static void spawnArmouredZombie(ServerLevel level, BlockPos blockPos) {
		Zombie zombie = EntityType.ZOMBIE.create(level);
		if (zombie != null) {
			zombie.setPos(blockPos.getX() + 0.5, blockPos.getY(), blockPos.getZ() + 0.5);

			zombie.setItemSlot(EquipmentSlot.HEAD, createRandomArmourPiece(level.random, "helmet"));
			zombie.setItemSlot(EquipmentSlot.CHEST, createRandomArmourPiece(level.random, "chestplate"));
			zombie.setItemSlot(EquipmentSlot.LEGS, createRandomArmourPiece(level.random, "leggings"));
			zombie.setItemSlot(EquipmentSlot.FEET, createRandomArmourPiece(level.random, "boots"));
			zombie.setItemSlot(EquipmentSlot.MAINHAND, createRandomWeapon(level.random));

			zombie.setDropChance(EquipmentSlot.HEAD, 0.0f);
			zombie.setDropChance(EquipmentSlot.CHEST, 0.0f);
			zombie.setDropChance(EquipmentSlot.LEGS, 0.0f);
			zombie.setDropChance(EquipmentSlot.FEET, 0.0f);

			if (level.random.nextFloat() < 0.3f) {
				zombie.setBaby(true);
			}

			level.addFreshEntity(zombie);
		}
	}

	private static void spawnArmouredSkeleton(ServerLevel level, BlockPos blockPos) {
		Skeleton skeleton = EntityType.SKELETON.create(level);
		if (skeleton != null) {
			skeleton.setPos(blockPos.getX() + 0.5, blockPos.getY(), blockPos.getZ() + 0.5);

			skeleton.setItemSlot(EquipmentSlot.HEAD, createRandomArmourPiece(level.random, "helmet"));
			skeleton.setItemSlot(EquipmentSlot.CHEST, createRandomArmourPiece(level.random, "chestplate"));
			skeleton.setItemSlot(EquipmentSlot.LEGS, createRandomArmourPiece(level.random, "leggings"));
			skeleton.setItemSlot(EquipmentSlot.FEET, createRandomArmourPiece(level.random, "boots"));

			if (level.random.nextBoolean()) {
				ItemStack bow = new ItemStack(Items.BOW);
				skeleton.setItemSlot(EquipmentSlot.MAINHAND, bow);
			} else {
				skeleton.setItemSlot(EquipmentSlot.MAINHAND, createRandomWeapon(level.random));
			}

			skeleton.setDropChance(EquipmentSlot.HEAD, 0.0f);
			skeleton.setDropChance(EquipmentSlot.CHEST, 0.0f);
			skeleton.setDropChance(EquipmentSlot.LEGS, 0.0f);
			skeleton.setDropChance(EquipmentSlot.FEET, 0.0f);

			if (level.random.nextFloat() < 0.3f) {
				skeleton.setBaby(true);
			}

			level.addFreshEntity(skeleton);
		}
	}

	private static void spawnArmouredCreeper(ServerLevel level, BlockPos blockPos) {
		Creeper creeper = EntityType.CREEPER.create(level);
		if (creeper != null) {
			creeper.setPos(blockPos.getX() + 0.5, blockPos.getY(), blockPos.getZ() + 0.5);

			if (level.random.nextFloat() < 0.3f) {
				LightningBolt lightning = EntityType.LIGHTNING_BOLT.create(level);
				if (lightning != null) {
					creeper.thunderHit(level, lightning);
				}
			}

			level.addFreshEntity(creeper);
		}
	}

	private static void spawnArmouredSpider(ServerLevel level, BlockPos blockPos) {
		boolean isCaveSpider = level.random.nextFloat() < 0.3f;

		Spider spider;
		if (isCaveSpider) {
			spider = EntityType.CAVE_SPIDER.create(level);
		} else {
			spider = EntityType.SPIDER.create(level);
		}

		if (spider != null) {
			spider.setPos(blockPos.getX() + 0.5, blockPos.getY(), blockPos.getZ() + 0.5);
			if (level.random.nextFloat() < 0.3f) {
				Skeleton rider = EntityType.SKELETON.create(level);
				if (rider != null) {
					rider.setPos(blockPos.getX() + 0.5, blockPos.getY(), blockPos.getZ() + 0.5);
					rider.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(Items.BOW));
					rider.startRiding(spider);
				}
			}

			level.addFreshEntityWithPassengers(spider);
		}
	}

	private static void inventoryDrop(Player player) {
		for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
			ItemStack stack = player.getInventory().getItem(i);
			if (!stack.isEmpty()) {
				player.drop(stack, true);
				player.getInventory().setItem(i, ItemStack.EMPTY);
			}
		}
	}

	private static void launchPlayer(Player player) {
		player.setDeltaMovement(player.getDeltaMovement().add(0, 5.0, 0));
		player.hasImpulse = true;
		player.hurtMarked = true;
	}
}
