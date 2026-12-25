package net.ttg.neoforgedlmb.event;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.ttg.neoforgedlmb.entity.ModEntities;


// Observe que NAO usamos Dist.CLIENT aqui, pois atributos valem para o Servidor tambem!
@EventBusSubscriber(modid = "neoforgedlmb")
public class ModCommonEvents {

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {

       // event.put(ModEntities.MONSTROSITY.get(), CopperMonstrosityEntity.createAttributes().build());

    }
}