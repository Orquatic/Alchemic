package com.orquatic.alchemymod.registry;

import com.orquatic.alchemymod.AlchemyMod;
import com.orquatic.alchemymod.block.AlchemicCauldronBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {

    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, AlchemyMod.MODID);

    public static final RegistryObject<Block> ALCHEMIC_CAULDRON =
            BLOCKS.register("alchemic_cauldron",
                    () -> new AlchemicCauldronBlock(
                            BlockBehaviour.Properties.of()
                                    .strength(5.0f)
                                    .requiresCorrectToolForDrops()
                    ));
}