package net.ttg.neoforgedlmb.actions;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.ttg.neoforgedlmb.entity.ModMobEffects;

public class OilDropProjectileHitsLivingEntity {

    // Define a etiqueta de mechas.
    private static final TagKey<EntityType<?>> MECHAS_TAG = TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("c", "mechas"));

    public static void execute(Entity entity) {
        if (entity == null)
            return;

        if (entity.getType().is(MECHAS_TAG)) {
            if (entity instanceof LivingEntity livingEntity && !livingEntity.level().isClientSide()) {
                // Forçamos o cast para Holder<MobEffect> para satisfazer o construtor
                livingEntity.addEffect(new MobEffectInstance(
                        (Holder<MobEffect>) ModMobEffects.ENGINE_BOOST,
                        120, 0, false, false
                ));
            }
        } else {
            if (entity instanceof LivingEntity livingEntity && !livingEntity.level().isClientSide()) {
                livingEntity.addEffect(new MobEffectInstance(
                        (Holder<MobEffect>) ModMobEffects.STICKY,
                        120, 0, false, false
                ));
                livingEntity.addEffect(new MobEffectInstance(
                        MobEffects.MOVEMENT_SLOWDOWN,
                        120, 0, false, false
                ));
            }
        }
    }
}