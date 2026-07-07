package net.sweets.mod.block;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.sweets.mod.SweetsMod;
import net.sweets.mod.block.custom.*;

public class ModBlocks {

    public static final Block FROG_PLUSHIE = registerBlock("frog_plushie",
            new PlushieBlock(AbstractBlock.Settings.create()
                    .sounds(BlockSoundGroup.WOOL).nonOpaque().noCollision()));

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(SweetsMod.MOD_ID, name), block);
    }
    private static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(SweetsMod.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
    }



    public static void registerModBlocks() {
        SweetsMod.LOGGER.info("Registering Mod Blocks for" + SweetsMod.MOD_ID);
    }


}
