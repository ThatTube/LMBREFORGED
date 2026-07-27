package net.ttg.neoforgedlmb.entity.client;

import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.world.entity.PathfinderMob;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

// Aceita qualquer mob que ande (PathfinderMob) e use GeckoLib
public class GenericMobRenderer<T extends PathfinderMob & GeoEntity> extends GeoEntityRenderer<T> {

    public GenericMobRenderer(EntityRendererProvider.Context renderManager, String modId, String mobName, float shadowSize) {
        // Passa o nome para o nosso Modelo Universal
        super(renderManager, new GenericMobModel<>(modId, mobName));
        this.shadowRadius = shadowSize;
    }

    @Override
    protected float getDeathMaxRotation(T animatable) {
        return 0.0F;
    }
}