package net.ttg.neoforgedlmb.actions;


import net.minecraft.world.entity.Entity;
import net.ttg.neoforgedlmb.entity.CopperMonstrosityEntity;

public class AnimaMonstruosidadeGerar {
    public static void execute(Entity entity) {
        if (entity == null)
            return;

        // Verifica se a entidade é o seu Boss
        if (entity instanceof CopperMonstrosityEntity monstrosity) {
            // Define a animação "spawn" para o GeckoLib
            monstrosity.setAnimation("spawn");
        }
    }
}