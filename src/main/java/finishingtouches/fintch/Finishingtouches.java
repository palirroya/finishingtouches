package finishingtouches.fintch;

import finishingtouches.fintch.item.ModItems;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.loot.v2.LootTableEvents;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariantAttributes;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.condition.RandomChanceLootCondition;
import net.minecraft.loot.entry.EmptyEntry;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.entry.LootPoolEntry;
import net.minecraft.loot.function.*;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.loot.provider.number.UniformLootNumberProvider;
import net.minecraft.potion.Potions;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;

public class Finishingtouches implements ModInitializer {
	public static final String MOD_ID = "fintch";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);


    //item identifiers
    Item brassIngot = Registries.ITEM.get(new Identifier("create", "brass_ingot"));
    Item bronzeIngot = Registries.ITEM.get(new Identifier("create_ironworks", "bronze_ingot"));
    Item roseIngot = Registries.ITEM.get(new Identifier("progression_reborn", "rose_ingot"));
    Item steelIngot = Registries.ITEM.get(new Identifier("create_ironworks", "steel_ingot"));
    Item roseQuartz = Registries.ITEM.get(new Identifier("create", "rose_quartz"));
    Item tinIngot =  Registries.ITEM.get(new Identifier("create_ironworks", "tin_ingot"));
    Item coalDust = Registries.ITEM.get(new Identifier("create_ironworks", "coal_dust"));
    Item roseShovel =  Registries.ITEM.get(new Identifier("progression_reborn", "rose_shovel"));
    Item roseNugget = Registries.ITEM.get(new Identifier("progression_reborn", "rose_nugget"));
    Item steelHoe = Registries.ITEM.get(new Identifier("create_ironworks", "steel_hoe"));
    Item roseQuartzLeggings = Registries.ITEM.get(new Identifier("create_ironworks", "rose_quartz_leggings"));
    Item roseUpgradeTemplate = Registries.ITEM.get(new Identifier("progression_reborn", "gold_upgrade_smithing_template"));
    Item copperPickaxe =  Registries.ITEM.get(new Identifier("create_ironworks", "copper_pickaxe"));
    Item bronzeShovel = Registries.ITEM.get(new Identifier("create_ironworks", "bronze_shovel"));


    //loot identifiers
    private static final Identifier DESERT_PYRAMID_LOOT = new Identifier("minecraft", "chests/desert_pyramid");
    private static final Identifier ANCIENT_CITY_LOOT = new Identifier("minecraft", "chests/ancient_city");
    private static final Identifier BASTION_BRIDGE_LOOT = new Identifier("minecraft", "chests/bastion_bridge");
    private static final Identifier BASTION_HOGLIN_LOOT = new Identifier("minecraft", "chests/bastion_hoglin_stable");
    private static final Identifier VILLAGE_TOOL_LOOT = new  Identifier("minecraft", "chests/village_toolsmith");
    private static final Identifier VILLAGE_WEAPON_LOOT = new  Identifier("minecraft", "chests/village_weaponsmith");
    private static final Identifier MINESHAFT_LOOT = new  Identifier("minecraft", "chests/abandoned_mineshaft");
    private static final Identifier JUNGLE_LOOT = new Identifier("minecraft", "chests/jungle_temple");


    @Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.
        //ModItems.registerItems();

		LOGGER.info("Finishingtouches: Hewwo!!! :3");

        //LOOT EDITING:

        LootTableEvents.REPLACE.register(((resourceManager, lootManager, id, original, source) -> {

            if(source.isBuiltin() && id.equals(DESERT_PYRAMID_LOOT)) {

                LootPool.Builder mainPool = LootPool.builder()
                        .rolls(UniformLootNumberProvider.create(2.0f, 4.0f))
                        .with(ItemEntry.builder(Items.COPPER_INGOT).weight(15)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2.0f, 4.0f))))
                        .with(ItemEntry.builder(Items.IRON_INGOT).weight(7)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 3.0f))))
                        .with(ItemEntry.builder(Items.GOLD_INGOT).weight(10)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 5.0f))))
                        .with(ItemEntry.builder(Items.EMERALD).weight(5)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 2.0f))))
                        .with(ItemEntry.builder(brassIngot).weight(7)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 3.0f))))
                        .with(ItemEntry.builder(bronzeIngot).weight(7)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 3.0f))))
                        .with(ItemEntry.builder(tinIngot).weight(15)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 3.0f))))
                        .with(ItemEntry.builder(Items.SPIDER_EYE).weight(20)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 3.0f))))
                        .with(ItemEntry.builder(Items.BONE).weight(20)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 3.0f))))
                        .with(ItemEntry.builder(Items.ROTTEN_FLESH).weight(20)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 3.0f))))
                        .with(ItemEntry.builder(Items.SADDLE).weight(20))
                        .with(ItemEntry.builder(Items.IRON_HORSE_ARMOR).weight(20))
                        .with(ItemEntry.builder(Items.GOLDEN_CARROT).weight(5))
                        .with(EmptyEntry.builder().weight(15));

                LootPool.Builder junkPool = LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(4.0f))
                        .with(ItemEntry.builder(Items.BONE).weight(10)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 8.0f))))
                        .with(ItemEntry.builder(Items.GUNPOWDER).weight(20)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 8.0f))))
                        .with(ItemEntry.builder(Items.ROTTEN_FLESH).weight(10)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 8.0f))))
                        .with(ItemEntry.builder(Items.STRING).weight(10)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 8.0f))))
                        .with(ItemEntry.builder(Items.SAND).weight(10)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 8.0f))));

                LootPool.Builder templatePool = LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0f))
                        .with(EmptyEntry.builder().weight(6))
                        .with(ItemEntry.builder(Items.DUNE_ARMOR_TRIM_SMITHING_TEMPLATE)
                                .apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(2.0f))));

                return LootTable.builder()
                        .pool(mainPool)
                        .pool(junkPool)
                        .pool(templatePool)
                        .build();
            } else if(source.isBuiltin() && id.equals(ANCIENT_CITY_LOOT)) {
                LootPool.Builder mainPool = LootPool.builder()
                        .rolls(UniformLootNumberProvider.create(5.0f, 10.0f))
                        .bonusRolls(ConstantLootNumberProvider.create(0.0f))
                        .with(ItemEntry.builder(Items.ENCHANTED_GOLDEN_APPLE)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 2.0f))))
                        .with(ItemEntry.builder(Items.MUSIC_DISC_OTHERSIDE))
                        .with(ItemEntry.builder(Items.COMPASS).weight(2)
                                .apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(1.0f))))
                        .with(ItemEntry.builder(Items.SCULK_CATALYST).weight(2)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 2.0f))))
                        .with(ItemEntry.builder(Items.NAME_TAG).weight(2))
                        .with(ItemEntry.builder(steelHoe).weight(2)
                                .apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(1.0f)))
                                .apply(SetDamageLootFunction.builder(UniformLootNumberProvider.create(0.8f, 1.0f)))
                                .apply(EnchantWithLevelsLootFunction.builder(UniformLootNumberProvider.create(30.0f, 50.0f)).allowTreasureEnchantments()))
                        .with(ItemEntry.builder(Items.LEAD).weight(2)
                                .apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(1.0f))))
                        .with(ItemEntry.builder(Items.DIAMOND_HORSE_ARMOR).weight(2)
                                .apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(1.0f))))
                        .with(ItemEntry.builder(Items.SADDLE).weight(2)
                                .apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(1.0f))))
                        .with(ItemEntry.builder(Items.MUSIC_DISC_13).weight(2))
                        .with(ItemEntry.builder(Items.MUSIC_DISC_CAT).weight(2))
                        .with(ItemEntry.builder(roseQuartzLeggings).weight(2)
                                .apply(EnchantWithLevelsLootFunction.builder(UniformLootNumberProvider.create(30.0f, 50.0f)).allowTreasureEnchantments()))
                        .with(ItemEntry.builder(Items.BOOK).weight(3)
                                .apply(new SetEnchantmentsLootFunction.Builder().enchantment(Enchantments.SWIFT_SNEAK, ConstantLootNumberProvider.create(1))))
                        .with(ItemEntry.builder(Items.SCULK).weight(3)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(4.0f, 10.0f))))
                        .with(ItemEntry.builder(Items.SCULK_SENSOR).weight(3)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 3.0f))))
                        .with(ItemEntry.builder(Items.CANDLE).weight(3)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 4.0f))))
                        .with(ItemEntry.builder(Items.AMETHYST_SHARD).weight(3)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 15.0f))))
                        .with(ItemEntry.builder(Items.EXPERIENCE_BOTTLE).weight(3)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 3.0f))))
                        .with(ItemEntry.builder(Items.GLOW_BERRIES).weight(3)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 15.0f))))
                        .with(ItemEntry.builder(Items.ECHO_SHARD).weight(4)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 3.0f))))
                        .with(ItemEntry.builder(Items.DISC_FRAGMENT_5).weight(4)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 3.0f))))
                        .with(ItemEntry.builder(Items.POTION).weight(5)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 3.0f)))
                                .apply(SetPotionLootFunction.builder(Potions.STRONG_REGENERATION)))
                        .with(ItemEntry.builder(Items.BOOK).weight(5)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(3.0f, 10.0f))))
                        .with(ItemEntry.builder(Items.BONE)
                                .weight(5)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 15.0f))))
                        .with(ItemEntry.builder(Items.SOUL_TORCH)
                                .weight(5)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 15.0f))))
                        .with(ItemEntry.builder(Items.COAL)
                                .weight(7)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(6.0f, 15.0f))))
                        .with(ItemEntry.builder(brassIngot).weight(10)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 5.0f))))
                        .with(ItemEntry.builder(bronzeIngot).weight(10)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 5.0f))))
                        .with(ItemEntry.builder(Items.IRON_INGOT).weight(10)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 5.0f))));

                LootPool.Builder templatePool = LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0f))
                        .with(EmptyEntry.builder().weight(75))
                        .with(ItemEntry.builder(Items.WARD_ARMOR_TRIM_SMITHING_TEMPLATE).weight(4))
                        .with(ItemEntry.builder(Items.SILENCE_ARMOR_TRIM_SMITHING_TEMPLATE));

                return LootTable.builder()
                        .pool(mainPool)
                        .pool(templatePool)
                        .build();
            } else if (source.isBuiltin() && id == BASTION_BRIDGE_LOOT) {
                LootPool.Builder pool1 = LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0f))
                        .with(ItemEntry.builder(Items.LODESTONE)
                                .apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(1.0f)))
                        );

                // === POOL 2 === Weapons, Armor, and Resources ===
                LootPool.Builder pool2 = LootPool.builder()
                        .rolls(UniformLootNumberProvider.create(1.0f, 2.0f))
                        .with(ItemEntry.builder(Items.CROSSBOW)
                                .apply(SetDamageLootFunction.builder(UniformLootNumberProvider.create(0.1f, 0.5f)))
                                .apply(EnchantRandomlyLootFunction.builder()))
                        .with(ItemEntry.builder(Items.SPECTRAL_ARROW)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(10.0f, 28.0f))))
                        .with(ItemEntry.builder(Items.GILDED_BLACKSTONE)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(8.0f, 12.0f))))
                        .with(ItemEntry.builder(Items.CRYING_OBSIDIAN)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(3.0f, 8.0f))))
                        .with(ItemEntry.builder(Items.GOLD_INGOT)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 3f))))
                        .with(ItemEntry.builder(Items.GOLD_NUGGET)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(4.0f, 9.0f))))
                        .with(ItemEntry.builder(roseNugget)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(4.0f, 9.0f))))
                        .with(ItemEntry.builder(Items.GOLDEN_SWORD)
                                .apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(1.0f))))
                        .with(ItemEntry.builder(Items.GOLDEN_CHESTPLATE)
                                .apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(1.0f)))
                                .apply(EnchantRandomlyLootFunction.builder()))
                        .with(ItemEntry.builder(Items.GOLDEN_HELMET)
                                .apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(1.0f)))
                                .apply(EnchantRandomlyLootFunction.builder()))
                        .with(ItemEntry.builder(Items.GOLDEN_LEGGINGS)
                                .apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(1.0f)))
                                .apply(EnchantRandomlyLootFunction.builder()))
                        .with(ItemEntry.builder(Items.GOLDEN_BOOTS)
                                .apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(1.0f)))
                                .apply(EnchantRandomlyLootFunction.builder()))
                        .with(ItemEntry.builder(Items.GOLDEN_AXE)
                                .apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(1.0f)))
                                .apply(EnchantRandomlyLootFunction.builder()));

                // === POOL 3 === Basic materials ===
                LootPool.Builder pool3 = LootPool.builder()
                        .rolls(UniformLootNumberProvider.create(2.0f, 4.0f))
                        .with(ItemEntry.builder(Items.STRING)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 6.0f))))
                        .with(ItemEntry.builder(Items.LEATHER)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 3.0f))))
                        .with(ItemEntry.builder(Items.ARROW)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(5.0f, 17.0f))))
                        .with(ItemEntry.builder(roseNugget)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2.0f, 6.0f))))
                        .with(ItemEntry.builder(Items.GOLD_NUGGET)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2.0f, 6.0f))))
                        .with(ItemEntry.builder(Items.QUARTZ)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2f, 4f))));

                // === POOL 4 === Snout Armor Trim ===
                LootPool.Builder pool4 = LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0f))
                        .with(EmptyEntry.builder().weight(11))
                        .with(ItemEntry.builder(Items.SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE));

                // === POOL 5 === Netherite Upgrade ===
                LootPool.Builder pool5 = LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0f))
                        .with(EmptyEntry.builder().weight(9))
                        .with(ItemEntry.builder(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE).weight(2))
                        .with(ItemEntry.builder(roseUpgradeTemplate).weight(4));

                return LootTable.builder()
                        .pool(pool1)
                        .pool(pool2)
                        .pool(pool3)
                        .pool(pool4)
                        .pool(pool5)
                        .build();
            } else if (source.isBuiltin() && id == BASTION_HOGLIN_LOOT) {
                LootPool.Builder pool1 = LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1))
                        .with(ItemEntry.builder(roseShovel).weight(15)
                                .apply(SetDamageLootFunction.builder(UniformLootNumberProvider.create(0.15f, 0.8f)))
                                .apply(EnchantRandomlyLootFunction.builder()))
                        .with(ItemEntry.builder(roseUpgradeTemplate).weight(12)
                                .apply(SetDamageLootFunction.builder(UniformLootNumberProvider.create(0.15f, 0.95f)))
                                .apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(1)))
                                .apply(EnchantRandomlyLootFunction.builder()))
                        .with(ItemEntry.builder(Items.NETHERITE_SCRAP).weight(8)
                                .apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(1))))
                        .with(ItemEntry.builder(Items.ANCIENT_DEBRIS).weight(12)
                                .apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(1))))
                        .with(ItemEntry.builder(Items.ANCIENT_DEBRIS).weight(5)
                                .apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(2))))
                        .with(ItemEntry.builder(Items.SADDLE).weight(12)
                                .apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(1))))
                        .with(ItemEntry.builder(Items.GOLD_BLOCK).weight(16)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2, 4))))
                        .with(ItemEntry.builder(Items.GOLDEN_CARROT).weight(10)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(8, 17))))
                        .with(ItemEntry.builder(Items.GOLDEN_APPLE).weight(10)
                                .apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(1))));

                // --- Pool 2 ---
                LootPool.Builder pool2 = LootPool.builder()
                        .rolls(UniformLootNumberProvider.create(3, 4))
                        .with(ItemEntry.builder(Items.GOLDEN_AXE)
                                .apply(SetCountLootFunction.builder(ConstantLootNumberProvider.create(1)))
                                .apply(EnchantRandomlyLootFunction.builder()))
                        .with(ItemEntry.builder(Items.CRYING_OBSIDIAN)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1, 5))))
                        .with(ItemEntry.builder(Items.GLOWSTONE)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(3, 6))))
                        .with(ItemEntry.builder(Items.GILDED_BLACKSTONE)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2, 5))))
                        .with(ItemEntry.builder(Items.SOUL_SAND)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2, 7))))
                        .with(ItemEntry.builder(Items.CRIMSON_NYLIUM)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2, 7))))
                        .with(ItemEntry.builder(Items.GOLD_NUGGET)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2, 8))))
                        .with(ItemEntry.builder(Items.LEATHER)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1, 3))))
                        .with(ItemEntry.builder(Items.ARROW)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(5, 17))))
                        .with(ItemEntry.builder(Items.STRING)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(3, 8))))
                        .with(ItemEntry.builder(Items.PORKCHOP)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2, 5))))
                        .with(ItemEntry.builder(Items.COOKED_PORKCHOP)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2, 5))))
                        .with(ItemEntry.builder(Items.CRIMSON_FUNGUS)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2, 7))))
                        .with(ItemEntry.builder(Items.CRIMSON_ROOTS)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2, 7))));

                // --- Pool 3: Snout Trim ---
                LootPool.Builder pool3 = LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1))
                        .with(EmptyEntry.builder().weight(11))
                        .with(ItemEntry.builder(Items.SNOUT_ARMOR_TRIM_SMITHING_TEMPLATE));

                // --- Pool 4: Netherite Upgrade ---
                LootPool.Builder pool4 = LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1))
                        .with(EmptyEntry.builder().weight(9))
                        .with(ItemEntry.builder(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE));

                // Combine all pools into the loot table
                return LootTable.builder()
                        .pool(pool1)
                        .pool(pool2)
                        .pool(pool3)
                        .pool(pool4)
                        .build();
            } else if (source.isBuiltin() && id == VILLAGE_TOOL_LOOT) {
                return LootTable.builder().pool(LootPool.builder()
                        .rolls(UniformLootNumberProvider.create(3.0f, 8.0f))
                        .bonusRolls(ConstantLootNumberProvider.create(0.0f))

                        // Diamonds
                        .with(ItemEntry.builder(Items.COPPER_INGOT)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 5.0f)))
                        )

                        // Iron Ingots
                        .with(ItemEntry.builder(Items.IRON_INGOT)
                                .weight(5)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 5.0f)))
                        )

                        // Gold Ingots
                        .with(ItemEntry.builder(bronzeIngot)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 3.0f)))
                        )

                        // Bread
                        .with(ItemEntry.builder(Items.BREAD)
                                .weight(15)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 3.0f)))
                        )

                        // Iron Pickaxe
                        .with(ItemEntry.builder(copperPickaxe)
                                .weight(5)
                        )

                        // Coal
                        .with(ItemEntry.builder(Items.COAL)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 3.0f)))
                        )

                        // Sticks
                        .with(ItemEntry.builder(Items.STICK)
                                .weight(20)
                                .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 3.0f)))
                        )

                        // Iron Shovel
                        .with(ItemEntry.builder(bronzeShovel)
                                .weight(5)
                        )
                ).build();
            } else if (source.isBuiltin() && id == VILLAGE_WEAPON_LOOT) {
                return LootTable.builder()
                        .pool(LootPool.builder()
                                .rolls(UniformLootNumberProvider.create(3.0f, 8.0f))
                                .bonusRolls(ConstantLootNumberProvider.create(0.0f))

                                // Diamonds
                                .with(ItemEntry.builder(Items.COPPER_INGOT)
                                        .weight(10)
                                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 5.0f)))
                                )

                                // Iron Ingots
                                .with(ItemEntry.builder(Items.IRON_INGOT)
                                        .weight(7)
                                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 3.0f)))
                                )

                                // Gold Ingots
                                .with(ItemEntry.builder(brassIngot)
                                        .weight(5)
                                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 3.0f)))
                                )

                                // Bread
                                .with(ItemEntry.builder(Items.BREAD)
                                        .weight(15)
                                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 3.0f)))
                                )

                                // Apple
                                .with(ItemEntry.builder(Items.APPLE)
                                        .weight(15)
                                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 3.0f)))
                                )

                                // Iron Tools & Armor
                                .with(ItemEntry.builder(copperPickaxe).weight(5))
                                .with(ItemEntry.builder(Items.STONE_SWORD).weight(5))
                                .with(ItemEntry.builder(Items.LEATHER_CHESTPLATE).weight(5))
                                .with(ItemEntry.builder(Items.LEATHER_HELMET).weight(5))
                                .with(ItemEntry.builder(Items.LEATHER_LEGGINGS).weight(5))
                                .with(ItemEntry.builder(Items.LEATHER_BOOTS).weight(5))

                                // Obsidian
                                .with(ItemEntry.builder(Items.OBSIDIAN)
                                        .weight(15)
                                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(3.0f, 7.0f)))
                                )

                                // Oak Sapling
                                .with(ItemEntry.builder(Items.OAK_SAPLING)
                                        .weight(5)
                                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(3.0f, 7.0f)))
                                )

                                // Saddle and Horse Armor
                                .with(ItemEntry.builder(Items.SADDLE).weight(3))
                                .with(ItemEntry.builder(Items.IRON_HORSE_ARMOR))
                        ).build();
            } else if (source.isBuiltin() && id == MINESHAFT_LOOT) {
                return LootTable.builder()
                        // ----------- Pool 1 -----------
                        .pool(LootPool.builder()
                                .rolls(ConstantLootNumberProvider.create(1.0f))
                                .with(ItemEntry.builder(Items.GOLDEN_APPLE).weight(20))
                                .with(ItemEntry.builder(Items.NAME_TAG).weight(30))
                                .with(ItemEntry.builder(copperPickaxe).weight(5))
                                .with(EmptyEntry.builder().weight(5))
                        )

                        // ----------- Pool 2 -----------
                        .pool(LootPool.builder()
                                .rolls(UniformLootNumberProvider.create(2.0f, 4.0f))
                                .with(ItemEntry.builder(Items.COPPER_INGOT)
                                        .weight(10)
                                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 5.0f))))
                                .with(ItemEntry.builder(tinIngot)
                                        .weight(5)
                                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 3.0f))))
                                .with(ItemEntry.builder(Items.REDSTONE)
                                        .weight(5)
                                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(4.0f, 9.0f))))
                                .with(ItemEntry.builder(Items.LAPIS_LAZULI)
                                        .weight(5)
                                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(4.0f, 9.0f))))
                                .with(ItemEntry.builder(brassIngot)
                                        .weight(3)
                                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 2.0f))))
                                .with(ItemEntry.builder(Items.COAL)
                                        .weight(10)
                                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(3.0f, 8.0f))))
                                .with(ItemEntry.builder(Items.BREAD)
                                        .weight(15)
                                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 3.0f))))
                                .with(ItemEntry.builder(Items.GLOW_BERRIES)
                                        .weight(15)
                                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(3.0f, 6.0f))))
                                .with(ItemEntry.builder(Items.MELON_SEEDS)
                                        .weight(10)
                                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2.0f, 4.0f))))
                                .with(ItemEntry.builder(Items.PUMPKIN_SEEDS)
                                        .weight(10)
                                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2.0f, 4.0f))))
                                .with(ItemEntry.builder(Items.BEETROOT_SEEDS)
                                        .weight(10)
                                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(2.0f, 4.0f))))
                        )

                        // ----------- Pool 3 -----------
                        .pool(LootPool.builder()
                                .rolls(ConstantLootNumberProvider.create(3.0f))
                                .with(ItemEntry.builder(Items.RAIL)
                                        .weight(20)
                                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(4.0f, 10.0f))))
                                .with(ItemEntry.builder(Items.POWERED_RAIL)
                                        .weight(5)
                                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 6.0f))))
                                .with(ItemEntry.builder(Items.DETECTOR_RAIL)
                                        .weight(5)
                                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 6.0f))))
                                .with(ItemEntry.builder(Items.ACTIVATOR_RAIL)
                                        .weight(5)
                                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 6.0f))))
                                .with(ItemEntry.builder(Items.TORCH)
                                        .weight(15)
                                        .apply(SetCountLootFunction.builder(UniformLootNumberProvider.create(1.0f, 16.0f))))
                        )
                        .build();
            }


            else return null;
        }));

        /*
        LootTableEvents.MODIFY.register((resourceManager, lootManager, id, supplier, setter) -> {
            //only modifies built in tables?
            if (setter.isBuiltin() && id.equals(DESERT_PYRAMID_LOOT)) {

                LootPool.Builder newPool = LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1))
                        .conditionally(RandomChanceLootCondition.builder(1f))
                        .with(ItemEntry.builder(Items.NETHERITE_AXE));

                supplier.pool(newPool.build());
            }
        });
        */
	}
}