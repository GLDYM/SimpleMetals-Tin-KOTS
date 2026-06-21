package dev.polaris_light.simplemetals_tin;

import dev.polaris_light.simplemetals_tin.data.DataGenerators;
import dev.polaris_light.simplemetals_tin.registry.ModBlocks;
import dev.polaris_light.simplemetals_tin.registry.ModCreativeTabs;
import dev.polaris_light.simplemetals_tin.registry.ModItems;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(SimpleMetalsTin.MOD_ID)
public final class SimpleMetalsTin {
    public static final String MOD_ID = "simplemetals_tin";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public SimpleMetalsTin(IEventBus modEventBus) {
        ModBlocks.REGISTER.register(modEventBus);
        ModItems.REGISTER.register(modEventBus);
        ModCreativeTabs.REGISTER.register(modEventBus);

        modEventBus.addListener(DataGenerators::gatherData);
    }
}
