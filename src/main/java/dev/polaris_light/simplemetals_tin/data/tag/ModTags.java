package dev.polaris_light.simplemetals_tin.data.tag;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public final class ModTags {
    public static final class Blocks {
        public static final TagKey<Block> ORES = forgeBlockTag("ores");
        public static final TagKey<Block> ORES_TIN = forgeBlockTag("ores/tin");
        public static final TagKey<Block> STORAGE_BLOCKS = forgeBlockTag("storage_blocks");
        public static final TagKey<Block> STORAGE_BLOCKS_TIN = forgeBlockTag("storage_blocks/tin");
        public static final TagKey<Block> STORAGE_BLOCKS_RAW_TIN = forgeBlockTag("storage_blocks/raw_tin");

        private Blocks() {
        }
    }

    public static final class Items {
        public static final TagKey<Item> INGOTS = forgeItemTag("ingots");
        public static final TagKey<Item> INGOTS_TIN = forgeItemTag("ingots/tin");
        public static final TagKey<Item> NUGGETS = forgeItemTag("nuggets");
        public static final TagKey<Item> NUGGETS_TIN = forgeItemTag("nuggets/tin");
        public static final TagKey<Item> PLATES = forgeItemTag("plates");
        public static final TagKey<Item> PLATES_TIN = forgeItemTag("plates/tin");
        public static final TagKey<Item> RAW_MATERIALS = forgeItemTag("raw_materials");
        public static final TagKey<Item> RAW_MATERIALS_TIN = forgeItemTag("raw_materials/tin");
        public static final TagKey<Item> RAW_ORES = forgeItemTag("raw_ores");
        public static final TagKey<Item> RAW_ORES_TIN = forgeItemTag("raw_ores/tin");
        public static final TagKey<Item> STORAGE_BLOCKS = forgeItemTag("storage_blocks");
        public static final TagKey<Item> STORAGE_BLOCKS_TIN = forgeItemTag("storage_blocks/tin");
        public static final TagKey<Item> STORAGE_BLOCKS_RAW_TIN = forgeItemTag("storage_blocks/raw_tin");
        public static final TagKey<Item> ORES = forgeItemTag("ores");
        public static final TagKey<Item> ORES_TIN = forgeItemTag("ores/tin");

        private Items() {
        }
    }

    private ModTags() {
    }

    private static TagKey<Block> forgeBlockTag(String path) {
        return BlockTags.create(ResourceLocation.fromNamespaceAndPath("c", path));
    }

    private static TagKey<Item> forgeItemTag(String path) {
        return ItemTags.create(ResourceLocation.fromNamespaceAndPath("c", path));
    }
}
