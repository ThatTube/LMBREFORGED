package net.ttg.neoforgedlmb;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeModificationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.ttg.neoforgedlmb.entity.ModEntities;

// Remova o 'bus = ...'
@EventBusSubscriber(modid = ReforgedLMod.MOD_ID, value = net.neoforged.api.distmarker.Dist.DEDICATED_SERVER)
public class ModAttributes {

    public static final DeferredRegister<Attribute> REGISTRY = DeferredRegister.create(Registries.ATTRIBUTE, ReforgedLMod.MOD_ID);

    public static final DeferredHolder<Attribute, Attribute> SHRIMP_METTER = REGISTRY.register("shrimp_metter",
            () -> new RangedAttribute("attribute.name.shrimp_metter", 0.0, 0.0, 64.0).setSyncable(true));

    @SubscribeEvent
    public static void addAttributes(EntityAttributeModificationEvent event) {
        // A correção aqui: passamos o Holder (SHRIMP_METTER) e o valor padrão (0.0)
        event.add(ModEntities.SHRIMP.get(), SHRIMP_METTER, 0.0);
    }
}