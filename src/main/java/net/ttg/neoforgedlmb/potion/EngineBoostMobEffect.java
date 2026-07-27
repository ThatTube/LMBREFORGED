package net.ttg.neoforgedlmb.potion;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class EngineBoostMobEffect extends MobEffect {
    // O construtor recebe a categoria e a cor definidas lá no registro
    public EngineBoostMobEffect(MobEffectCategory category, int color) {
        super(category, color);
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