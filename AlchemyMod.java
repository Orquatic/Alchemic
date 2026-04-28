package com.orquatic.alchemymod;

import com.orquatic.alchemymod.registry.ModBlocks;
import com.orquatic.alchemymod.registry.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(AlchemyMod.MODID)
public class AlchemyMod {

    public static final String MODID = "alchemymod";

    public AlchemyMod() {
        IEventBus eventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModBlocks.BLOCKS.register(eventBus);
        ModItems.ITEMS.register(eventBus);
    }
}