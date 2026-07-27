package net.ttg.neoforgedlmb.item;


import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.ttg.neoforgedlmb.actions.Teste;

public class GeradorDeWavesItem extends Item {
    public GeradorDeWavesItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        // Executa a lógica ao clicar com o item
        Teste.execute(
                context.getLevel(),
                context.getClickedPos().getX(),
                context.getClickedPos().getY(),
                context.getClickedPos().getZ(),
                context.getPlayer()
        );
        return InteractionResult.SUCCESS;
    }
}