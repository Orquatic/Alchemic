package com.orquatic.alchemymod.registry;

import com.orquatic.alchemymod.AlchemyMod;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {

    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, AlchemyMod.MODID);

    public static final RegistryObject<Item> ALCHEMIC_CAULDRON =
            ITEMS.register("alchemic_cauldron",
                    () -> new BlockItem(ModBlocks.ALCHEMIC_CAULDRON.get(),
                            new Item.Properties()));
}