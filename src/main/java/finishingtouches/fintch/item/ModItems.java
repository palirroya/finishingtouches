package finishingtouches.fintch.item;

import finishingtouches.fintch.Finishingtouches;
//import finishingtouches.fintch.util.RoseBucketItem;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariantAttributes;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {
/*
    public static final Item ROSE_BUCKET = registerItem("rose_bucket", new RoseBucketItem(Fluids.EMPTY, new Item.Settings().maxCount(16)));
    public static final Item WATER_ROSE_BUCKET = registerItem("water_rose_bucket", new RoseBucketItem
            (Fluids.WATER, new Item.Settings().recipeRemainder(ROSE_BUCKET).maxCount(1)));
    public static final Item COD_ROSE_BUCKET = registerItem("cod_rose_bucket", new Item(new FabricItemSettings()));
    public static final Item SALMON_ROSE_BUCKET = registerItem("salmon_rose_bucket", new Item(new FabricItemSettings()));
    public static final Item TROPICAL_FISH_ROSE_BUCKET = registerItem("tropical_fish_rose_bucket", new Item(new FabricItemSettings()));
    public static final Item PUFFERFISH_ROSE_BUCKET = registerItem("pufferfish_rose_bucket", new Item(new FabricItemSettings()));
    public static final Item AXOLOTL_ROSE_BUCKET = registerItem("axolotl_rose_bucket", new Item(new FabricItemSettings()));
    public static final Item TADPOLE_ROSE_BUCKET = registerItem("tadpole_rose_bucket", new Item(new FabricItemSettings()));
    public static final Item LAVA_ROSE_BUCKET = registerItem("lava_rose_bucket", new RoseBucketItem
            (Fluids.LAVA, new Item.Settings().recipeRemainder(ROSE_BUCKET).maxCount(1)));
    public static final Item POWDER_SNOW_ROSE_BUCKET = registerItem("powder_snow_rose_bucket", new Item(new FabricItemSettings()));
    public static final Item MILK_ROSE_BUCKET = registerItem("milk_rose_bucket", new Item(new FabricItemSettings()));
    public static final Item HONEY_OSE_BUCKET = registerItem("honey_rose_bucket", new Item(new FabricItemSettings()));
    public static final Item CHOCOLATE_ROSE_BUCKET = registerItem("chocolate_rose_bucket", new Item(new FabricItemSettings()));
    public static final Item FERTILIZER_ROSE_BUCKET = registerItem("fertilizer_rose_bucket", new Item(new FabricItemSettings()));
    public static final Item CATFISH_ROSE_BUCKET = registerItem("catfish_rose_bucket", new Item(new FabricItemSettings()));
    public static final Item BASS_ROSE_BUCKET = registerItem("bass_rose_bucket", new Item(new FabricItemSettings()));
    public static final Item SNAIL_ROSE_BUCKET = registerItem("snail_rose_bucket", new Item(new FabricItemSettings()));
*/


    public static final Item MELTED_BUCKET = registerItem("melted_bucket", new Item(new FabricItemSettings()));




    private static void addToCreativeInventory(FabricItemGroupEntries entries) {
/*
        entries.add(ROSE_BUCKET);
        entries.add(WATER_ROSE_BUCKET);
        entries.add(COD_ROSE_BUCKET);
        entries.add(SALMON_ROSE_BUCKET);
        entries.add(TROPICAL_FISH_ROSE_BUCKET);
        entries.add(PUFFERFISH_ROSE_BUCKET);
        entries.add(AXOLOTL_ROSE_BUCKET);
        entries.add(TADPOLE_ROSE_BUCKET);
        entries.add(LAVA_ROSE_BUCKET);
        entries.add(POWDER_SNOW_ROSE_BUCKET);
        entries.add(MILK_ROSE_BUCKET);
        entries.add(HONEY_OSE_BUCKET);
        entries.add(CHOCOLATE_ROSE_BUCKET);
        entries.add(FERTILIZER_ROSE_BUCKET);
        entries.add(CATFISH_ROSE_BUCKET);
        entries.add(BASS_ROSE_BUCKET);
        entries.add(SNAIL_ROSE_BUCKET);
*/
        entries.add(MELTED_BUCKET);
    }

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(Finishingtouches.MOD_ID, name), item);
    }

    public static void registerItems() {
        Finishingtouches.LOGGER.info("Registering Items for " + Finishingtouches.MOD_ID);

        //ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(ModItems::addToCreativeInventory);
    }
}
