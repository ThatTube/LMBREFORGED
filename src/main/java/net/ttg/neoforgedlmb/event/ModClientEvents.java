package net.ttg.neoforgedlmb.event;

import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.ttg.neoforgedlmb.client.model.ModelCustomArmor;
import net.ttg.neoforgedlmb.entity.ModEntities;
import net.ttg.neoforgedlmb.entity.client.GenericMobRenderer;


@EventBusSubscriber(modid = "neoforgedlmb", value = Dist.CLIENT)
public class ModClientEvents {

    // FIX: sem isso, Minecraft.getInstance().getEntityModels().bakeLayer(LAYER_LOCATION)
    // (chamado dentro de MONSTROUSFOOTWEARItem.Boots#getHumanoidArmorModel) não encontra
    // nenhuma definição para essa chave e crasha assim que a bota é equipada/renderizada.
    // RegisterLayerDefinitions é o evento certo para registrar layers de modelos de
    // entidade/armadura customizados feitos via CubeListBuilder (fora do GeckoLib).
    @SubscribeEvent
    public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ModelCustomArmor.LAYER_LOCATION, ModelCustomArmor::createBodyLayer);
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {

        // Exemplo com Geckolib
      /*  event.registerEntityRenderer(ModEntities.MONSTROSITY.get(),
                context -> new GenericMobRenderer<>(
                        context,
                        "neoforgedlmb",
                        "monstrosity",
                        5f
                )
        ); */

         //Exemplo Projetil
       /* event.registerEntityRenderer(ModEntities.OIL_DROP.get(),
                context -> new ThrownItemRenderer<>(context, 1.0f, false)
        ); */





    }
}