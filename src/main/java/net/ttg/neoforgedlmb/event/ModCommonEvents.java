package net.ttg.neoforgedlmb.event;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.ttg.neoforgedlmb.entity.CopperMonstrosityEntity;
import net.ttg.neoforgedlmb.entity.ModEntities;
import net.ttg.neoforgedlmb.entity.OilEngineerEntity;
import net.ttg.neoforgedlmb.entity.ShrimpEntity;

// Observe que NAO usamos Dist.CLIENT aqui, pois atributos valem para o Servidor tambem!
@EventBusSubscriber(modid = "neoforgedlmb")
public class ModCommonEvents {

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        // FIX: cada EntityType agora usa o createAttributes() da sua PROPRIA classe.
        // Antes, OIL_ENGINER e SHRIMP recebiam os atributos de CopperMonstrosityEntity
        // (800 de vida, 20 de armadura, 100% resistencia a knockback etc.), o que nao
        // faz sentido para um engenheiro ou um camarao.
        event.put(ModEntities.MONSTROSITY.get(), CopperMonstrosityEntity.createAttributes().build());
        event.put(ModEntities.OIL_ENGINER.get(), OilEngineerEntity.createAttributes().build());
        event.put(ModEntities.SHRIMP.get(), ShrimpEntity.createAttributes().build());
    }
}