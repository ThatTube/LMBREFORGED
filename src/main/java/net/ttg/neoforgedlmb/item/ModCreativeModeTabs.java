package net.ttg.neoforgedlmb.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.ttg.neoforgedlmb.ReforgedLMod;
import net.ttg.neoforgedlmb.block.ModBlocks;

import java.util.function.Supplier;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ReforgedLMod.MOD_ID);

    public static final Supplier<CreativeModeTab> LMB_ITEMS_TAB = CREATIVE_MODE_TAB.register("lmb_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.GREEN_MAGMA_CREAM.get()))
                    .title(Component.translatable("item_group.neoforgedlmb.lmb_itens"))
                    .displayItems((itemDiplayParameters, output) -> {
                        output.accept(ModItems.GREEN_MAGMA_CREAM.get());
                        output.accept(ModItems.GREEN_MAGMA_BUCKET.get());
                        output.accept(ModItems.RAW_MAGMA_BUCKET.get());
                        output.accept(ModItems.STONE_CUIRLASS.get());
                        output.accept(ModItems.GERADOR_DE_WAVES.get());
                        output.accept(ModItems.FLESH.get());
                        output.accept(ModItems.FLOUR.get());
                        output.accept(ModItems.POT.get());
                        output.accept(ModItems.POT_WITH_FLOUR.get());
                        output.accept(ModItems.MMA_EYE.get());
                        output.accept(ModItems.MONSTROSITY_EYE.get());
                        output.accept(ModItems.RAW_MAGMA_CREAM.get());
                        output.accept(ModItems.TANK_OF_FURY.get());
                        output.accept(ModItems.EMPTY_TANK.get());
                        output.accept(ModItems.BOLED_EGG.get());
                        output.accept(ModItems.FRIED_EGG.get());
                        output.accept(ModItems.FRIED_CHAYOTE.get());
                        output.accept(ModItems.WITHERED_BONE.get());
                        output.accept(ModItems.GERADOR_DE_WAVES.get());
                        output.accept(ModItems.HONEY_HAMMER.get());
                        output.accept(ModItems.MONSTROUS_FOOTWEAR_BOOTS.get());
                    })

                    .build()
    );

    public static final Supplier<CreativeModeTab> LMB_BLOCKS_TAB = CREATIVE_MODE_TAB.register("lmb_blocks_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.GREEN_MAGMA_BLOCK.get()))
                    .title(Component.translatable("item_group.neoforgedlmb.lmb_blocks"))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(ReforgedLMod.MOD_ID, "lmb_mobs_tab"))
                    .displayItems((itemDiplayParameters, output) -> {
                        output.accept(ModBlocks.GREEN_MAGMA_BLOCK.get());
                        output.accept(ModBlocks.POLISHED_CRACKED_BLACKSTONE_BLOCK.get());
                        output.accept(ModBlocks.WITHERED_BONE_BLOCK.get());
                        output.accept(ModBlocks.CARVED_BONE_BLOCK.get());
                        output.accept(ModBlocks.RAW_MAGMA_BLOCK.get());
                        output.accept(ModBlocks.COPPER_FALL.get());
                        output.accept(ModBlocks.COPPER_LAVA.get());
                        output.accept(ModBlocks.COPPER_BOOOM.get());
                        output.accept(ModBlocks.SOUL_LIGHT.get());
                        output.accept(ModBlocks.BLUE_SOUL_LIGHT.get());
                        output.accept(ModBlocks.INDESTRUCTIBLE_BLOCK.get());
                        output.accept(ModBlocks.CORIUM.get());
                        output.accept(ModBlocks.BLORIUM.get());
                        output.accept(ModBlocks.OPAL_ORE_IN_CORIUM.get());
                        output.accept(ModBlocks.OPAL_ORE_IN_DOOM_ROCK.get());
                        output.accept(ModBlocks.DOOM_ROCK.get());
                        output.accept(ModBlocks.COBBLED_DOOM_ROCK.get());

                    })

                    .build()
    );

    public static final Supplier<CreativeModeTab> LMB_MOBS_TAB = CREATIVE_MODE_TAB.register("lmb_mobs_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.GREEN_MAGMA_BLOCK.get()))
                    .title(Component.translatable("item_group.neoforgedlmb.lmb_mobs"))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(ReforgedLMod.MOD_ID, "lmb_items_tab"))
                    .displayItems((itemDiplayParameters, output) -> {
                        output.accept(ModItems.MONSTROSITY_EGG.get());

                    })

                    .build()
    );


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
