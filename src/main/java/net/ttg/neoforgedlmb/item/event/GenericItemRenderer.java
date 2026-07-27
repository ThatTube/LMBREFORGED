package net.ttg.neoforgedlmb.item.event;


import net.minecraft.world.item.Item;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.renderer.GeoItemRenderer;

public class GenericItemRenderer<T extends Item & GeoItem> extends GeoItemRenderer<T> {

    public GenericItemRenderer(String itemName) {
        // Passa o nome do item para o modelo genérico
        super(new GenericItemModel<>(itemName));
    }
}