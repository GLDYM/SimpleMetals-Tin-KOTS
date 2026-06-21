package dev.polaris_light.simplemetals_tin.registry;

import dev.polaris_light.simplemetals_tin.SimpleMetalsTin;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> REGISTER = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SimpleMetalsTin.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> MAIN = REGISTER.register("main", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.simplemetals_tin"))
            .icon(() -> new ItemStack(ModItems.TIN_INGOT.get()))
            .displayItems((parameters, output) -> {
                output.accept(ModBlocks.TIN_ORE.get());
                output.accept(ModBlocks.DEEPSLATE_TIN_ORE.get());
                output.accept(ModBlocks.RAW_TIN_BLOCK.get());
                output.accept(ModBlocks.TIN_BLOCK.get());
                output.accept(ModItems.RAW_TIN.get());
                output.accept(ModItems.TIN_INGOT.get());
                output.accept(ModItems.TIN_NUGGET.get());
                output.accept(ModItems.TIN_SHEET.get());
            })
            .build());

    private ModCreativeTabs() {
    }
}
