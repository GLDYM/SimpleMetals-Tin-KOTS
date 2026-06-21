package dev.polaris_light.simplemetals_tin.data;

import dev.polaris_light.simplemetals_tin.SimpleMetalsTin;
import dev.polaris_light.simplemetals_tin.registry.ModBlocks;
import dev.polaris_light.simplemetals_tin.registry.ModItems;
import net.neoforged.neoforge.common.data.LanguageProvider;

public final class ModLanguageProvider extends LanguageProvider {
    private final String locale;

    public ModLanguageProvider(net.minecraft.data.PackOutput output, String locale) {
        super(output, SimpleMetalsTin.MOD_ID, locale);
        this.locale = locale;
    }

    @Override
    protected void addTranslations() {
        switch (locale) {
            case "zh_cn" -> addChineseSimplified();
            case "zh_tw" -> addChineseTraditionalTaiwan();
            case "zh_hk" -> addChineseTraditionalHongKong();
            default -> addEnglish();
        }
    }

    private void addEnglish() {
        add("itemGroup.simplemetals_tin", "Simple Metals: Tin");
        addBlock(ModBlocks.TIN_ORE, "Tin Ore");
        addBlock(ModBlocks.DEEPSLATE_TIN_ORE, "Deepslate Tin Ore");
        addBlock(ModBlocks.RAW_TIN_BLOCK, "Block of Raw Tin");
        addBlock(ModBlocks.TIN_BLOCK, "Block of Tin");
        addItem(ModItems.RAW_TIN, "Raw Tin");
        addItem(ModItems.TIN_INGOT, "Tin Ingot");
        addItem(ModItems.TIN_NUGGET, "Tin Nugget");
        addItem(ModItems.TIN_SHEET, "Tin Sheet");
    }

    private void addChineseSimplified() {
        add("itemGroup.simplemetals_tin", "简单金属：锡");
        addBlock(ModBlocks.TIN_ORE, "锡矿石");
        addBlock(ModBlocks.DEEPSLATE_TIN_ORE, "深层锡矿石");
        addBlock(ModBlocks.RAW_TIN_BLOCK, "粗锡块");
        addBlock(ModBlocks.TIN_BLOCK, "锡块");
        addItem(ModItems.RAW_TIN, "粗锡");
        addItem(ModItems.TIN_INGOT, "锡锭");
        addItem(ModItems.TIN_NUGGET, "锡粒");
        addItem(ModItems.TIN_SHEET, "锡板");
    }

    private void addChineseTraditionalTaiwan() {
        add("itemGroup.simplemetals_tin", "簡單金屬：錫");
        addBlock(ModBlocks.TIN_ORE, "錫礦石");
        addBlock(ModBlocks.DEEPSLATE_TIN_ORE, "深板岩錫礦石");
        addBlock(ModBlocks.RAW_TIN_BLOCK, "粗錫方塊");
        addBlock(ModBlocks.TIN_BLOCK, "錫方塊");
        addItem(ModItems.RAW_TIN, "粗錫");
        addItem(ModItems.TIN_INGOT, "錫錠");
        addItem(ModItems.TIN_NUGGET, "錫粒");
        addItem(ModItems.TIN_SHEET, "錫板");
    }

    private void addChineseTraditionalHongKong() {
        add("itemGroup.simplemetals_tin", "簡單金屬：錫");
        addBlock(ModBlocks.TIN_ORE, "錫礦石");
        addBlock(ModBlocks.DEEPSLATE_TIN_ORE, "深板岩錫礦石");
        addBlock(ModBlocks.RAW_TIN_BLOCK, "粗錫方塊");
        addBlock(ModBlocks.TIN_BLOCK, "錫方塊");
        addItem(ModItems.RAW_TIN, "粗錫");
        addItem(ModItems.TIN_INGOT, "錫錠");
        addItem(ModItems.TIN_NUGGET, "錫粒");
        addItem(ModItems.TIN_SHEET, "錫片");
    }
}
