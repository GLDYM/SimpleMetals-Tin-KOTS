package dev.polaris_light.simplemetals_tin.data;

import dev.polaris_light.simplemetals_tin.data.model.ModBlockStateProvider;
import dev.polaris_light.simplemetals_tin.data.model.ModItemModelProvider;
import dev.polaris_light.simplemetals_tin.data.loot.ModLootTableProvider;
import dev.polaris_light.simplemetals_tin.data.recipe.ModRecipeProvider;
import dev.polaris_light.simplemetals_tin.data.tag.ModBlockTagsProvider;
import dev.polaris_light.simplemetals_tin.data.tag.ModItemTagsProvider;
import dev.polaris_light.simplemetals_tin.data.worldgen.ModWorldgen;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.concurrent.CompletableFuture;

public final class DataGenerators {
    private DataGenerators() {
    }

    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        event.createDatapackRegistryObjects(ModWorldgen.BUILDER);
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
        var existingFileHelper = event.getExistingFileHelper();
        var blockTags = new ModBlockTagsProvider(output, lookupProvider, existingFileHelper);
        generator.addProvider(event.includeServer(), blockTags);
        generator.addProvider(event.includeServer(), new ModItemTagsProvider(output, lookupProvider, blockTags.contentsGetter(), existingFileHelper));
        generator.addProvider(event.includeServer(), new ModRecipeProvider(output, lookupProvider));
        generator.addProvider(event.includeServer(), new ModLootTableProvider(output, lookupProvider));

        generator.addProvider(event.includeClient(), new ModBlockStateProvider(output, existingFileHelper));
        generator.addProvider(event.includeClient(), new ModItemModelProvider(output, existingFileHelper));
        generator.addProvider(event.includeClient(), new ModLanguageProvider(output, "en_us"));
        generator.addProvider(event.includeClient(), new ModLanguageProvider(output, "zh_cn"));
        generator.addProvider(event.includeClient(), new ModLanguageProvider(output, "zh_tw"));
        generator.addProvider(event.includeClient(), new ModLanguageProvider(output, "zh_hk"));
    }
}
