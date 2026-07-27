package net.ttg.neoforgedlmb.entity;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.ttg.neoforgedlmb.ModAttributes;
import net.ttg.neoforgedlmb.potion.EngineBoostMobEffect;
import net.ttg.neoforgedlmb.potion.HeavyMobEffect;
import net.ttg.neoforgedlmb.potion.StickyMobEffect;

public class ModMobEffects {
    public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(Registries.MOB_EFFECT, "neoforgedlmb");

    // Trocado HeavyMobEffect::new por lambda com cast explícito
    public static final DeferredHolder<MobEffect, MobEffect> HEAVY = REGISTRY.register("heavy",
            () -> (MobEffect) new HeavyMobEffect());

    // Resolvido o "Local variable 'effect' is redundant" aplicando o cast direto no retorno
    public static final DeferredHolder<MobEffect, MobEffect> STICKY = REGISTRY.register("sticky", () ->
            (MobEffect) new StickyMobEffect()
                    .addAttributeModifier(Attributes.ATTACK_SPEED,
                            ResourceLocation.fromNamespaceAndPath("neoforgedlmb", "sticky_attack_speed"),
                            -0.25,
                            AttributeModifier.Operation.ADD_VALUE)

                    .addAttributeModifier(ModAttributes.SHRIMP_METTER,
                            ResourceLocation.fromNamespaceAndPath("neoforgedlmb", "sticky_shrimp_metter"),
                            -500.0,
                            AttributeModifier.Operation.ADD_VALUE)

                    .addAttributeModifier(Attributes.GRAVITY,
                            ResourceLocation.fromNamespaceAndPath("neoforgedlmb", "sticky_gravity"),
                            0.1,
                            AttributeModifier.Operation.ADD_VALUE)
    );

    // Corrigido o erro do Engine Boost aplicando a mesma lógica de cast
    public static final DeferredHolder<MobEffect, MobEffect> ENGINE_BOOST = REGISTRY.register("engine_boost", () ->
            new EngineBoostMobEffect(MobEffectCategory.NEUTRAL, -9377793)
                    .addAttributeModifier(Attributes.ATTACK_SPEED, ResourceLocation.fromNamespaceAndPath("neoforgedlmb", "engine_attack_speed"), 1.0, AttributeModifier.Operation.ADD_VALUE)
                    .addAttributeModifier(Attributes.ATTACK_KNOCKBACK, ResourceLocation.fromNamespaceAndPath("neoforgedlmb", "engine_knockback"), 1.0, AttributeModifier.Operation.ADD_VALUE)
                    .addAttributeModifier(Attributes.MOVEMENT_SPEED, ResourceLocation.fromNamespaceAndPath("neoforgedlmb", "engine_movement_speed"), 1.5, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)
    );
}