package net.ttg.neoforgedlmb.item;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.EnumMap;
import java.util.List;

/**
 * FIX (conversão 1.20.1 -> 1.21.1): a partir do 1.20.5, ArmorMaterial deixou de ser uma
 * interface que você implementa com métodos (getDurabilityForType, getDefenseForType, etc.)
 * e virou um "record" com campos fixos. Por isso NÃO existe mais "new ArmorMaterial() { ... }"
 * com overrides — o material agora precisa ser REGISTRADO como Holder<ArmorMaterial> no
 * registro Registries.ARMOR_MATERIAL, e o ArmorItem passa a receber esse Holder no construtor.
 */
public class ModArmorMaterials {

    public static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS =
            DeferredRegister.create(Registries.ARMOR_MATERIAL, "neoforgedlmb");
    public static final Holder<ArmorMaterial> MONSTROUS_FOOTWEAR = ARMOR_MATERIALS.register(
            "monstrousfootwear",
            () -> new ArmorMaterial(
                    defenseMap(),          // defense (Map<ArmorItem.Type, Integer>) - só as botas dão defesa (40)
                    9,                     // enchantmentValue
                    SoundEvents.ARMOR_EQUIP_IRON,     // equipSound (Holder<SoundEvent>)
                    () -> Ingredient.of(), // repairIngredient (Supplier<Ingredient>) - sem reparo, igual ao original
                    List.of(new ArmorMaterial.Layer(
                            ResourceLocation.fromNamespaceAndPath("neoforgedlmb", "monstrousfootwear")
                    )),                    // layers - fallback vanilla; este item usa render 100% customizado
                    // via initializeClient/getArmorTexture, então na prática não é usado
                    0f,                    // toughness
                    0f                     // knockbackResistance
            )
    );

    // FIX (causa real do erro "Multiple non-overriding abstract methods found in List"):
    // conferido no fonte decompilado da build neoforge-21.1.228, o record ArmorMaterial
    // NÃO tem campo "durability" — são só 7 componentes: defense, enchantmentValue,
    // equipSound, repairIngredient, layers, toughness, knockbackResistance. Eu estava
    // passando um argumento a mais (o multiplicador de durabilidade), o que deslocava a
    // posição de TODOS os argumentos seguintes em uma casa — e foi isso que fez o
    // compilador tentar casar o lambda do repairIngredient contra o parâmetro "layers"
    // (List), gerando o erro. A durabilidade agora é definida em Item.Properties().durability(...)
    // no próprio item (ver MONSTROUSFOOTWEARItem.Boots), não mais aqui.
    private static EnumMap<ArmorItem.Type, Integer> defenseMap() {
        EnumMap<ArmorItem.Type, Integer> map = new EnumMap<ArmorItem.Type, Integer>(ArmorItem.Type.class);
        map.put(ArmorItem.Type.BOOTS, 4);
        map.put(ArmorItem.Type.LEGGINGS, 0);
        map.put(ArmorItem.Type.CHESTPLATE, 0);
        map.put(ArmorItem.Type.HELMET, 0);
        map.put(ArmorItem.Type.BODY, 0);
        return map;
    }

    public static void register(IEventBus eventBus) {
        ARMOR_MATERIALS.register(eventBus);
    }
}