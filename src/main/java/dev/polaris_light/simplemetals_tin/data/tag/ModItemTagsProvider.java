package dev.polaris_light.simplemetals_tin.data.tag;

import dev.polaris_light.simplemetals_tin.SimpleMetalsTin;
import dev.polaris_light.simplemetals_tin.registry.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

public final class ModItemTagsProvider extends ItemTagsProvider {
    public ModItemTagsProvider(PackOutput output,
                               CompletableFuture<HolderLookup.Provider> lookupProvider,
                               CompletableFuture<TagsProvider.TagLookup<net.minecraft.world.level.block.Block>> blockTagProvider,
                               ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTagProvider, SimpleMetalsTin.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        copy(ModTags.Blocks.ORES, ModTags.Items.ORES);
        copy(ModTags.Blocks.ORES_TIN, ModTags.Items.ORES_TIN);
        copy(ModTags.Blocks.STORAGE_BLOCKS, ModTags.Items.STORAGE_BLOCKS);
        copy(ModTags.Blocks.STORAGE_BLOCKS_TIN, ModTags.Items.STORAGE_BLOCKS_TIN);
        copy(ModTags.Blocks.STORAGE_BLOCKS_RAW_TIN, ModTags.Items.STORAGE_BLOCKS_RAW_TIN);
        tag(ModTags.Items.INGOTS)
                .add(ModItems.TIN_INGOT.get());
        tag(ModTags.Items.INGOTS_TIN)
                .add(ModItems.TIN_INGOT.get());
        tag(ModTags.Items.NUGGETS)
                .add(ModItems.TIN_NUGGET.get());
        tag(ModTags.Items.NUGGETS_TIN)
                .add(ModItems.TIN_NUGGET.get());
        tag(ModTags.Items.PLATES)
                .add(ModItems.TIN_SHEET.get());
        tag(ModTags.Items.PLATES_TIN)
                .add(ModItems.TIN_SHEET.get());
        tag(ModTags.Items.RAW_MATERIALS)
                .add(ModItems.RAW_TIN.get());
        tag(ModTags.Items.RAW_MATERIALS_TIN)
                .add(ModItems.RAW_TIN.get());
        tag(ModTags.Items.RAW_ORES)
                .addOptional(ResourceLocation.fromNamespaceAndPath("create", "crushed_raw_tin"));
        tag(ModTags.Items.RAW_ORES_TIN)
                .addOptional(ResourceLocation.fromNamespaceAndPath("create", "crushed_raw_tin"));
    }
}
