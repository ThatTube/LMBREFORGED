package net.ttg.neoforgedlmb.item.event;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.ttg.neoforgedlmb.ReforgedLMod;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.model.GeoModel;

// O tipo <T> aceita qualquer classe que seja um Item E implemente GeoItem
public class GenericItemModel<T extends Item & GeoItem> extends GeoModel<T> {
    private final String itemName;

    public GenericItemModel(String itemName) {
        this.itemName = itemName;
    }

    @Override
    public ResourceLocation getModelResource(T animatable) {
        return ResourceLocation.fromNamespaceAndPath(ReforgedLMod.MOD_ID, "geo/item/" + this.itemName + ".geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(T animatable) {
        return ResourceLocation.fromNamespaceAndPath(ReforgedLMod.MOD_ID, "textures/item/" + this.itemName + ".png");
    }

    @Override
    public ResourceLocation getAnimationResource(T animatable) {
        return ResourceLocation.fromNamespaceAndPath(ReforgedLMod.MOD_ID, "animations/item/" + this.itemName + ".animation.json");
    }
}