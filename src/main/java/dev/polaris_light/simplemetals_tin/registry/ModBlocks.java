package dev.polaris_light.simplemetals_tin.registry;

import dev.polaris_light.simplemetals_tin.SimpleMetalsTin;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public final class ModBlocks {
    public static final DeferredRegister.Blocks REGISTER = DeferredRegister.createBlocks(SimpleMetalsTin.MOD_ID);

    public static final DeferredBlock<Block> TIN_ORE = registerWithItem("tin_ore",
            properties -> new DropExperienceBlock(UniformInt.of(0, 2), properties),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.STONE)
                    .strength(3.0F, 3.0F)
                    .requiresCorrectToolForDrops());

    public static final DeferredBlock<Block> DEEPSLATE_TIN_ORE = registerWithItem("deepslate_tin_ore",
            properties -> new DropExperienceBlock(UniformInt.of(0, 2), properties),
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.DEEPSLATE)
                    .strength(4.5F, 3.0F)
                    .sound(SoundType.DEEPSLATE)
                    .requiresCorrectToolForDrops());

    public static final DeferredBlock<Block> RAW_TIN_BLOCK = registerWithItem("raw_tin_block",
            Block::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.RAW_IRON)
                    .strength(5.0F, 6.0F)
                    .requiresCorrectToolForDrops());

    public static final DeferredBlock<Block> TIN_BLOCK = registerWithItem("tin_block",
            Block::new,
            BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .strength(5.0F, 6.0F)
                    .sound(SoundType.METAL)
                    .requiresCorrectToolForDrops());

    private ModBlocks() {
    }

    private static <T extends Block> DeferredBlock<T> registerWithItem(String name, Function<BlockBehaviour.Properties, T> factory,
                                                                       BlockBehaviour.Properties properties) {
        DeferredBlock<T> block = REGISTER.register(name, key -> factory.apply(properties));
        ModItems.REGISTER.registerSimpleBlockItem(name, block);
        return block;
    }
}
