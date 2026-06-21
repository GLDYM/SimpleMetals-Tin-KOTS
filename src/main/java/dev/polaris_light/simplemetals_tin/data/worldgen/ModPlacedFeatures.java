package dev.polaris_light.simplemetals_tin.data.worldgen;

import dev.polaris_light.simplemetals_tin.SimpleMetalsTin;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.HeightRangePlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;

import java.util.List;

public final class ModPlacedFeatures {
    public static final ResourceKey<PlacedFeature> TIN_ORE = key("tin_ore");
    public static final ResourceKey<PlacedFeature> DEEPSLATE_TIN_ORE = key("deepslate_tin_ore");

    private ModPlacedFeatures() {
    }

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        Holder<ConfiguredFeature<?, ?>> tinOre = context.lookup(Registries.CONFIGURED_FEATURE).getOrThrow(ModConfiguredFeatures.TIN_ORE);
        Holder<ConfiguredFeature<?, ?>> deepslateTinOre = context.lookup(Registries.CONFIGURED_FEATURE).getOrThrow(ModConfiguredFeatures.DEEPSLATE_TIN_ORE);

        context.register(TIN_ORE, new PlacedFeature(tinOre, commonOrePlacement(
                20,
                HeightRangePlacement.triangle(VerticalAnchor.absolute(-16), VerticalAnchor.absolute(96))
        )));
        context.register(DEEPSLATE_TIN_ORE, new PlacedFeature(deepslateTinOre, commonOrePlacement(
                12,
                HeightRangePlacement.uniform(VerticalAnchor.absolute(-64), VerticalAnchor.absolute(16))
        )));
    }

    private static List<PlacementModifier> commonOrePlacement(int count, PlacementModifier heightRange) {
        return List.of(
                CountPlacement.of(count),
                InSquarePlacement.spread(),
                heightRange,
                BiomeFilter.biome()
        );
    }

    private static ResourceKey<PlacedFeature> key(String path) {
        return ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(SimpleMetalsTin.MOD_ID, path));
    }
}
