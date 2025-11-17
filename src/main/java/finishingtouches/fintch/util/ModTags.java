package finishingtouches.fintch.util;

import finishingtouches.fintch.Finishingtouches;
import net.minecraft.util.Identifier;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;

public class ModTags {
    public static class Blocks {
        //FOR CUSTOMIZABLE MINING LEVELS: Creating an item tag
        private static TagKey<Block> createTag(String name) {
            return TagKey.of(RegistryKeys.BLOCK, new Identifier(Finishingtouches.MOD_ID, name));
        }

        public static final TagKey<Block> NEEDS_MINING_LVL_1 = createTag("needs_mining_lvl_1");
        public static final TagKey<Block> NEEDS_MINING_LVL_2 = createTag("needs_mining_lvl_2");
        public static final TagKey<Block> NEEDS_MINING_LVL_3 = createTag("needs_mining_lvl_3");
        public static final TagKey<Block> NEEDS_MINING_LVL_4 = createTag("needs_mining_lvl_4");
        public static final TagKey<Block> NEEDS_MINING_LVL_5 = createTag("needs_mining_lvl_5");
        public static final TagKey<Block> NEEDS_MINING_LVL_6 = createTag("needs_mining_lvl_6");
        public static final TagKey<Block> NEEDS_MINING_LVL_7 = createTag("needs_mining_lvl_7");

    }

    public static class Items {
        //FOR CUSTOMIZABLE MINING LEVELS: Creating an item tag
        private static TagKey<Item> createTag(String name) {
            return TagKey.of(RegistryKeys.ITEM, new Identifier(Finishingtouches.MOD_ID, name));
        }
    }
}
