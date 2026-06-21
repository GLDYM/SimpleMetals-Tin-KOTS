package dev.polaris_light.simplemetals_tin.data.model;

import dev.polaris_light.simplemetals_tin.SimpleMetalsTin;
import dev.polaris_light.simplemetals_tin.registry.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public final class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, SimpleMetalsTin.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        cubeAllWithItem(ModBlocks.TIN_ORE.get(), modLoc("block/tin_ore"));
        cubeAllWithItem(ModBlocks.DEEPSLATE_TIN_ORE.get(), modLoc("block/deepslate_tin_ore"));
        cubeAllWithItem(ModBlocks.RAW_TIN_BLOCK.get(), modLoc("block/raw_tin_block"));
        cubeAllWithItem(ModBlocks.TIN_BLOCK.get(), modLoc("block/tin_block"));
    }

    private void cubeAllWithItem(net.minecraft.world.level.block.Block block, ResourceLocation texture) {
        simpleBlockWithItem(block, models().cubeAll(BuiltInRegistries.BLOCK.getKey(block).getPath(), texture));
    }
}
