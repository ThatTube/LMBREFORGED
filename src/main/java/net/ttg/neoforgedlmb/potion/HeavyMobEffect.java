package net.ttg.neoforgedlmb.potion;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class HeavyMobEffect extends MobEffect {

    public HeavyMobEffect() {
        super(MobEffectCategory.NEUTRAL, -14342875);

        // Correção: Use o atributo registrado pelo NeoForge diretamente
        this.addAttributeModifier(
                Attributes.GRAVITY,
                ResourceLocation.fromNamespaceAndPath("neoforgedlmb", "heavy_gravity"),
                50.0,
                AttributeModifier.Operation.ADD_VALUE
        );

        this.addAttributeModifier(
                Attributes.FLYING_SPEED,
                ResourceLocation.fromNamespaceAndPath("neoforgedlmb", "heavy_fly_speed"),
                -10.0,
                AttributeModifier.Operation.ADD_VALUE
        );
    }

    @Override
    public boolean isInstantenous() {
        return true;
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return true;
    }
}