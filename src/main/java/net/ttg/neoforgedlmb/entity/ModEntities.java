package net.ttg.neoforgedlmb.entity;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;


public class ModEntities {
    // EXEMPLO
    /* public static final Supplier<EntityType<CopperMonstrosityEntity>> MONSTROSITY =
            ENTITY_TYPES.register("monstrosity", () -> EntityType.Builder.of(CopperMonstrosityEntity::new, MobCategory.MONSTER)
                    .sized(4.5f, 5.5f) // Aqui você define a Largura e Altura da "caixa de colisão" (hitbox)
                    .build("monstrosity")); */

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, "neoforgedlmb");





    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}