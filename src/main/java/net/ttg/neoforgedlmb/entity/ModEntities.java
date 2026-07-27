package net.ttg.neoforgedlmb.entity;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;


public class ModEntities {
    // 1. Cria a "lista de convidados" exclusiva para Entidades usando o ID do seu mod
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, "neoforgedlmb");

    // 2. Adiciona o seu mob na lista
    public static final Supplier<EntityType<CopperMonstrosityEntity>> MONSTROSITY =
            ENTITY_TYPES.register("monstrosity", () -> EntityType.Builder.of(CopperMonstrosityEntity::new, MobCategory.MONSTER)
                    .sized(4.5f, 5.5f) // Aqui você define a Largura e Altura da "caixa de colisão" (hitbox)
                    .build("monstrosity"));

    public static final DeferredHolder<EntityType<?>, EntityType<OilDropEntity>> OIL_DROP =
            ENTITY_TYPES.register("oil_drop", () ->
                    EntityType.Builder.<OilDropEntity>of(OilDropEntity::new, MobCategory.MISC)
                            .sized(0.5f, 0.5f)
                            .build("oil_drop")
            );

    public static final Supplier<EntityType<ShrimpEntity>> SHRIMP =
            ENTITY_TYPES.register("shrimp", () -> EntityType.Builder.of(ShrimpEntity::new, MobCategory.WATER_CREATURE)
                    .sized(1.0f, 1.8f) // Aqui você define a Largura e Altura da "caixa de colisão" (hitbox)
                    .build("shrimp"));

    public static final Supplier<EntityType<OilEngineerEntity>> OIL_ENGINER =
            ENTITY_TYPES.register("oil_enginer", () -> EntityType.Builder.of(OilEngineerEntity::new, MobCategory.MONSTER)
                    .sized(1.0f, 1.8f) // Aqui você define a Largura e Altura da "caixa de colisão" (hitbox)
                    .build("oil_enginer"));


    // 3. Metodo que usaremos para entregar essa lista ao jogo
    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}