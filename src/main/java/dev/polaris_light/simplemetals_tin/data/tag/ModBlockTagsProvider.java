package dev.polaris_light.simplemetals_tin.data.tag;

import dev.polaris_light.simplemetals_tin.SimpleMetalsTin;
import dev.polaris_light.simplemetals_tin.registry.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

public final class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, SimpleMetalsTin.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.TIN_ORE.get(), ModBlocks.DEEPSLATE_TIN_ORE.get(), ModBlocks.RAW_TIN_BLOCK.get(), ModBlocks.TIN_BLOCK.get());

        tag(BlockTags.NEEDS_STONE_TOOL)
                .add(ModBlocks.TIN_ORE.get(), ModBlocks.DEEPSLATE_TIN_ORE.get(), ModBlocks.RAW_TIN_BLOCK.get(), ModBlocks.TIN_BLOCK.get());

        tag(BlockTags.OVERWORLD_CARVER_REPLACEABLES)
                .addOptional(ModBlocks.TIN_ORE.getId());

        tag(BlockTags.DEEPSLATE_ORE_REPLACEABLES)
                .addOptional(ModBlocks.DEEPSLATE_TIN_ORE.getId());

        tag(ModTags.Blocks.ORES)
                .add(ModBlocks.TIN_ORE.get(), ModBlocks.DEEPSLATE_TIN_ORE.get());
        tag(ModTags.Blocks.ORES_TIN)
                .add(ModBlocks.TIN_ORE.get(), ModBlocks.DEEPSLATE_TIN_ORE.get());
        tag(ModTags.Blocks.STORAGE_BLOCKS)
                .add(ModBlocks.RAW_TIN_BLOCK.get(), ModBlocks.TIN_BLOCK.get());
        tag(ModTags.Blocks.STORAGE_BLOCKS_TIN)
                .add(ModBlocks.TIN_BLOCK.get());
        tag(ModTags.Blocks.STORAGE_BLOCKS_RAW_TIN)
                .add(ModBlocks.RAW_TIN_BLOCK.get());
    }
}
