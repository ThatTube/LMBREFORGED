package net.ttg.neoforgedlmb.block;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.ttg.neoforgedlmb.ReforgedLMod;
import net.ttg.neoforgedlmb.item.ModItems;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(ReforgedLMod.MOD_ID);

    /*
    * Modelo de regsitrar Blocos
    *   public static final DeferredBlock<Block> NOME_DO_BLOCO = registerBlock("nome_do_bloco",
             () ->
                  new Block(BlockBehaviour.Properties.of().strength(1f, 10f)
                          .sound(SoundType.STONE).emissiveRendering((bs, br, bp) -> true)
                          .lightLevel(s->15)));
    *
    */
    public static final DeferredBlock<Block> GREEN_MAGMA_BLOCK = registerBlock("green_magma_block",
            () ->
                    new Block(BlockBehaviour.Properties.of().strength(0.5f, 05f)
                            .sound(SoundType.STONE).emissiveRendering((bs, br, bp) -> true)
                            .lightLevel(s -> 15)));

    public static final DeferredBlock<Block> POLISHED_CRACKED_BLACKSTONE_BLOCK = registerBlock("polished_cracked_blackstone_block",
            () ->
                    new Block(BlockBehaviour.Properties.of().strength(1.5f, 6f)
                            .sound(SoundType.STONE).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> WITHERED_BONE_BLOCK = registerBlock("withered_bone_block",
            () ->
                    new Block(BlockBehaviour.Properties.of().strength(1.5f, 6f)
                            .sound(SoundType.BONE_BLOCK).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> CARVED_BONE_BLOCK = registerBlock("carved_bone_block",
            () ->
                    new Block(BlockBehaviour.Properties.of().strength(1.5f, 6f)
                            .sound(SoundType.BONE_BLOCK).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> RAW_MAGMA_BLOCK = registerBlock("raw_magma_block",
            () ->
                    new Block(BlockBehaviour.Properties.of().strength(1.5f, 6f)
                            .sound(SoundType.SHROOMLIGHT).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> SOUL_LIGHT = registerBlock("soul_light",
            () ->
                    new Block(BlockBehaviour.Properties.of().strength(1.5f, 6f)
                            .sound(SoundType.FROGLIGHT).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> BLUE_SOUL_LIGHT = registerBlock("blue_soul_light",
            () ->
                    new Block(BlockBehaviour.Properties.of().strength(1.5f, 6f)
                            .sound(SoundType.FROGLIGHT).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> COPPER_FALL = registerBlock("copper_fall",
            () ->
                    new Block(BlockBehaviour.Properties.of().strength(1.5f, 6f)
                            .sound(SoundType.COPPER).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> COPPER_LAVA = registerBlock("copper_lava",
            () ->
                    new Block(BlockBehaviour.Properties.of().strength(1.5f, 6f)
                            .sound(SoundType.COPPER).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> COPPER_BOOOM = registerBlock("copper_booom",
            () ->
                    new Block(BlockBehaviour.Properties.of().strength(1.5f, 6f)
                            .sound(SoundType.COPPER).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> INDESTRUCTIBLE_BLOCK = registerBlock("indestructible_block",
            () ->
                    new Block(BlockBehaviour.Properties.of().strength(-1f, 3600000f)
                            .sound(SoundType.STONE).requiresCorrectToolForDrops().strength(-1f)));

    public static final DeferredBlock<Block> CORIUM = registerBlock("corium",
            () ->
                    new Block(BlockBehaviour.Properties.of().strength(1f, 22f)
                            .sound(SoundType.ROOTED_DIRT).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> BLORIUM = registerBlock("blorium",
            () ->
                    new Block(BlockBehaviour.Properties.of().strength(1f, 22f)
                            .sound(SoundType.WET_GRASS).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> OPAL_ORE_IN_DOOM_ROCK = registerBlock("opal_ore_in_doom_rock.json",
            () ->
                    new Block(BlockBehaviour.Properties.of().strength(2f, 22f)
                            .sound(SoundType.BASALT).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> DOOM_ROCK = registerBlock("doom_rock",
            () ->
                    new Block(BlockBehaviour.Properties.of().strength(2f, 22f)
                            .sound(SoundType.BASALT).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> OPAL_ORE_IN_CORIUM = registerBlock("opal_ore_in_corium",
            () ->
                    new Block(BlockBehaviour.Properties.of().strength(2f, 22f)
                            .sound(SoundType.ROOTED_DIRT).requiresCorrectToolForDrops()));

    public static final DeferredBlock<Block> COBBLED_DOOM_ROCK = registerBlock("cobbled_doom_rock",
            () ->
                    new Block(BlockBehaviour.Properties.of().strength(2f, 22f)
                            .sound(SoundType.BASALT).requiresCorrectToolForDrops()));


    public static final DeferredBlock<Block> CARVED_WITHERED_BONE_BLOCK = registerBlock("carved_withered_bone_block.json.json",
            () ->
                    new Block(BlockBehaviour.Properties.of().strength(1.5f, 6f)
                            .sound(SoundType.BONE_BLOCK).requiresCorrectToolForDrops()));


    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block) {
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;

    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }


}
