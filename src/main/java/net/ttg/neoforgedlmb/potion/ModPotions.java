package net.ttg.neoforgedlmb.potion;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.ttg.neoforgedlmb.entity.ModMobEffects;

public class ModPotions {
    public static final DeferredRegister<Potion> REGISTRY = DeferredRegister.create(Registries.POTION, "neoforgedlmb");

    // Passamos o DeferredHolder diretamente, pois ele já implementa a interface Holder
    public static final DeferredHolder<Potion, Potion> GREASE = REGISTRY.register("grease",
            () -> new Potion(new MobEffectInstance(ModMobEffects.ENGINE_BOOST, 3600, 0, false, true)));

    public static final DeferredHolder<Potion, Potion> OIL = REGISTRY.register("oil",
            () -> new Potion(new MobEffectInstance(ModMobEffects.STICKY, 3600, 0, false, true)));


}