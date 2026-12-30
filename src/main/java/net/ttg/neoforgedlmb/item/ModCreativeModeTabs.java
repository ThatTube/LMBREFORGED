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
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.TEST.get()))
                    .title(Component.translatable("item_group.neoforgedlmb.lmb_itens"))
                    .displayItems((itemDiplayParameters, output) -> {
                      output.accept(ModItems.HT_INGOT.get());
                      output.accept(ModItems.SPAGHETTI.get());
                      output.accept(ModItems.OPAL.get());

                    })

                    .build()
    );

    public static final Supplier<CreativeModeTab> LMB_BLOCKS_TAB = CREATIVE_MODE_TAB.register("lmb_blocks_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.TEST.get()))
                    .title(Component.translatable("item_group.neoforgedlmb.lmb_blocks"))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(ReforgedLMod.MOD_ID, "lmb_mobs_tab"))
                    .displayItems((itemDiplayParameters, output) -> {
                        output.accept(ModBlocks.COLOSSEUM_BRICKS.get());
                        output.accept(ModBlocks.COLOSSEUM_BRICKS_LINE.get());
                        output.accept(ModBlocks.DIAMOND_BRICKS.get());
                        output.accept(ModBlocks.OPAL_BLOCK.get());
                        output.accept(ModBlocks.OPAL_ORE.get());

                    })

                    .build()
    );

    public static final Supplier<CreativeModeTab> LMB_MOBS_TAB = CREATIVE_MODE_TAB.register("lmb_mobs_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.TEST.get()))
                    .title(Component.translatable("item_group.neoforgedlmb.lmb_mobs"))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath(ReforgedLMod.MOD_ID, "lmb_items_tab"))
                    .displayItems((itemDiplayParameters, output) -> {
                      //  output.accept(ModItems.MONSTROSITY_EGG.get());

                    })

                    .build()
    );


    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TAB.register(eventBus);
    }
}
