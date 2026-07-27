package net.ttg.neoforgedlmb.entity.client;

import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.model.GeoModel;

public class GenericMobModel<T extends GeoEntity> extends GeoModel<T> {
    private final String modId;
    private final String mobName;

    // Recebe os nomes pelo construtor e salva nas variáveis
    public GenericMobModel(String modId, String mobName) {
        this.modId = modId;
        this.mobName = mobName;
    }

    @Override
    public ResourceLocation getModelResource(T animatable) {
        // Usa as variáveis para montar o caminho automaticamente
        return ResourceLocation.fromNamespaceAndPath(this.modId, "geo/entity/" + this.mobName + ".geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(T animatable) {
        // Usa as variáveis para montar o caminho automaticamente
        return ResourceLocation.fromNamespaceAndPath(this.modId, "textures/entity/" + this.mobName + ".png");
    }

    @Override
    public ResourceLocation getAnimationResource(T animatable) {
        // Usa as variáveis para montar o caminho automaticamente
        return ResourceLocation.fromNamespaceAndPath(this.modId, "animations/entity/" + this.mobName + ".animation.json");
    }

}