package dev.polaris_light.simplemetals_tin.data.model;

import dev.polaris_light.simplemetals_tin.SimpleMetalsTin;
import dev.polaris_light.simplemetals_tin.registry.ModItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public final class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, SimpleMetalsTin.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        handheld(ModItems.RAW_TIN.get(), "item/raw_tin");
        handheld(ModItems.TIN_INGOT.get(), "item/tin_ingot");
        handheld(ModItems.TIN_NUGGET.get(), "item/tin_nugget");
        handheld(ModItems.TIN_SHEET.get(), "item/sheet_tin");
    }

    private void handheld(Item item, String texturePath) {
        withExistingParent(BuiltInRegistries.ITEM.getKey(item).getPath(), mcLoc("item/generated"))
                .texture("layer0", modLoc(texturePath));
    }
}
