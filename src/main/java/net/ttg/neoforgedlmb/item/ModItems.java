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
            () -> new Item(new Item.Properties());
     */
    public static final DeferredItem<Item> GREEN_MAGMA_CREAM = ITEMS.register("green_magma_cream",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> GREEN_MAGMA_BUCKET = ITEMS.register("green_magma_bucket",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> RAW_MAGMA_BUCKET = ITEMS.register("raw_magma_bucket",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> STONE_CUIRLASS = ITEMS.register("stone_cuirlass",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> TANK_OF_FURY = ITEMS.register("tank_of_fury",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> EMPTY_TANK = ITEMS.register("empty_tank.json",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> NETHER_BRICKS_STICK = ITEMS.register("nether_bricks_stick",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> GONG_STICK = ITEMS.register("gong_stick",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> WITHERED_BONE = ITEMS.register("withered_bone",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> RAW_MAGMA_CREAM = ITEMS.register("raw_magma_cream",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> BONE_CARVER = ITEMS.register("bone_carver",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> FRIED_CHAYOTE = ITEMS.register("fried_chayote",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> BOLED_EGG = ITEMS.register("boiled_egg",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> FRIED_EGG = ITEMS.register("fried_egg",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> POT = ITEMS.register("pot",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> FLOUR = ITEMS.register("flour",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> POT_WITH_FLOUR = ITEMS.register("pot_with_flour",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> FLESH = ITEMS.register("flesh",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> PIPE_WRENCH = ITEMS.register("pipe_wrench",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> MACABRE_SCYTHE = ITEMS.register("macabre_scythe",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> MONSTROSITY_EYE = ITEMS.register("monstrosity_eye",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> MMA_EYE = ITEMS.register("mma_eye",
            () -> new Item(new Item.Properties()));


    // Dentro da sua classe de Registro de Itens (ex: ModItems.java)
    public static final DeferredHolder<Item, GeradorDeWavesItem> GERADOR_DE_WAVES = ITEMS.register("gerador_de_waves",
            () -> new GeradorDeWavesItem(new Item.Properties().stacksTo(64).rarity(Rarity.EPIC)));

    public static final DeferredItem<Item> MONSTROSITY_EGG = ITEMS.register("monstrosity_egg",
            () -> new DeferredSpawnEggItem(ModEntities.MONSTROSITY,
                    0xFFFFFF, // Cor primária do ovo em Hexadecimal (Vermelho Escuro)
                    0xFFFFFF, // Cor das bolinhas do ovo em Hexadecimal (Preto acinzentado)
                    new Item.Properties()));

    public static final DeferredHolder<Item, HoneyHammerItem> HONEY_HAMMER = ITEMS.register("honey_h",
            () -> new HoneyHammerItem(new Item.Properties().stacksTo(1).durability(191).rarity(Rarity.UNCOMMON)));

    public static final DeferredItem<Item> MONSTROUS_FOOTWEAR_BOOTS =
            ITEMS.registerItem("monstrousfootwear_boots", MONSTROUSFOOTWEARItem.Boots::new);

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
