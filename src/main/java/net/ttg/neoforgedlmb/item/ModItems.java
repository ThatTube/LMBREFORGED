package net.ttg.neoforgedlmb.item;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.ttg.neoforgedlmb.ReforgedLMod;
import net.ttg.neoforgedlmb.entity.ModEntities;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ReforgedLMod.MOD_ID);
    /*
    Molde para Registro de Item:
    	public static final DeferredItem<Item> NOME_DO_ITEM = ITEMS.register("nome_do_item",
            () -> new Item(new Item.Properties()));
     */

    public static final DeferredItem<Item> TEST = ITEMS.register("test",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> HT_INGOT = ITEMS.register("ht_ingot",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> SPAGHETTI = ITEMS.register("spaghetti",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> OPAL = ITEMS.register("opal",
            () -> new Item(new Item.Properties()));


    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
