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

        // Configurando a Monstruosidade usando o Renderer Genérico (GeckoLib)
        event.registerEntityRenderer(ModEntities.MONSTROSITY.get(),
                context -> new GenericMobRenderer<>(
                        context,
                        "neoforgedlmb",
                        "monstrosity",
                        5f
                )
        );

        event.registerEntityRenderer(ModEntities.OIL_ENGINER.get(),
                context -> new GenericMobRenderer<>(
                        context,
                        "neoforgedlmb",
                        "oil_enginer",
                        0.5f
                )
        );

        // TEMPORARIAMENTE DESATIVADO: ShrimpEntity nao implementa GeoEntity
        // ("no instance(s) of type variable(s) exist so that ShrimpEntity conforms to
        // GeoEntity"), entao GenericMobRenderer nao serve para ela. Enquanto isso nao
        // e resolvido, SPAWNAR UM SHRIMP VAI CRASHAR (renderer null) igual ao bug do
        // oil_enginer/oil_drop. Assim que eu vir o codigo de ShrimpEntity eu registro
        // o renderer correto aqui (provavelmente um MobRenderer vanilla, se ela nao usa
        // GeckoLib).
        // event.registerEntityRenderer(ModEntities.SHRIMP.get(), ...);

        // FIX (causa real do crash ao surgir o oil_enginer): OIL_DROP e um
        // ThrowableItemProjectile (bola de oleo arremessada), NAO um PathfinderMob+GeoEntity.
        // GenericMobRenderer nao serve para ele (nem compilaria com esse bound generico).
        // O renderer nativo correto para ThrowableItemProjectile e o ThrownItemRenderer do
        // proprio Minecraft (o mesmo usado por bola de neve, ovo, pocao arremessada): ele
        // apenas desenha o item retornado por getDefaultItem() (BLACK_CONCRETE) girando no ar.
        event.registerEntityRenderer(ModEntities.OIL_DROP.get(),
                context -> new ThrownItemRenderer<>(context, 1.0f, false)
        );
    }
}