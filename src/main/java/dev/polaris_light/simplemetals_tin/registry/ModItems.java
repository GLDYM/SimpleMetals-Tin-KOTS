package dev.polaris_light.simplemetals_tin.registry;

import dev.polaris_light.simplemetals_tin.SimpleMetalsTin;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    public static final DeferredRegister.Items REGISTER = DeferredRegister.createItems(SimpleMetalsTin.MOD_ID);

    public static final DeferredItem<Item> RAW_TIN = REGISTER.registerSimpleItem("raw_tin");
    public static final DeferredItem<Item> TIN_INGOT = REGISTER.registerSimpleItem("tin_ingot");
    public static final DeferredItem<Item> TIN_NUGGET = REGISTER.registerSimpleItem("tin_nugget");
    public static final DeferredItem<Item> TIN_SHEET = REGISTER.registerSimpleItem("tin_sheet");

    private ModItems() {
    }

    static DeferredItem<BlockItem> registerSimpleBlockItem(String name, DeferredBlock<? extends Block> block) {
        return REGISTER.registerSimpleBlockItem(name, block, new Item.Properties());
    }
}
