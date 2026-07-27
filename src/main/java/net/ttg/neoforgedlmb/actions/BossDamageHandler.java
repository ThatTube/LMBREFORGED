package net.ttg.neoforgedlmb.actions;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

@EventBusSubscriber(modid = "neoforgedlmb")
public class BossDamageHandler {
    private static final TagKey<EntityType<?>> BOSS_TAG = TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("neoforgedlmb", "boss"));
    private static final TagKey<EntityType<?>> MINIBOSS_TAG = TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("neoforgedlmb", "miniboss"));

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onLivingHurt(LivingIncomingDamageEvent event) {
        LivingEntity entity = event.getEntity();
        if (entity == null) return;

        // Verificação do Void
        if (event.getSource().is(DamageTypes.FELL_OUT_OF_WORLD) || event.getAmount() > 1000.0f) {
            return;
        }

        // Agora o compilador reconhece 'entity' porque ele foi declarado acima
        if (entity.getType().is(BOSS_TAG)) {
            if (event.getAmount() > 22.0f) {
                event.setAmount(22.0f);
            }
        } else if (entity.getType().is(MINIBOSS_TAG)) {
            if (event.getAmount() > 12.0f) {
                event.setAmount(12.0f);
            }
        }
    }
}