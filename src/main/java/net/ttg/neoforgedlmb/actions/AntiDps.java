package net.ttg.neoforgedlmb.actions;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

@EventBusSubscriber
public class AntiDps {
    // tempo ideal entre hits (20 ticks = 1 segundo)
    private static final int DAMAGE_TIME = 20;

    @SubscribeEvent
    public static void onLivingDamage(LivingDamageEvent.Pre event) {
        DamageSource source = event.getSource();
        // Na 1.21.1, usamos getNewDamage() para ler o valor atual do evento
        float currentDamage = event.getNewDamage();

        // Verifica se a fonte do dano é o tipo de dano do Vazio (Void) ou se é um dano crítico absoluto
        if (source.is(DamageTypes.FELL_OUT_OF_WORLD) || currentDamage > 1000.0f) {
            return;
        }

        LivingEntity target = event.getEntity();

        // Só funciona em entidades com a "tag" (etiqueta) "antidps"
        if (!target.getTags().contains("neoforgedlmb:antidps")) {
            return;
        }

        // Entidade que causou o dano (pode ser nula: fogo, queda, etc)
        Entity sourceEntity = source.getEntity();

        // SE quem causou o dano tiver a "tag" (etiqueta) liberada, NÃO reduz
        if (sourceEntity != null && sourceEntity.getTags().contains("neoforgedlmb:vaidardpssim")) {
            return;
        }

        // Extraímos a referência do mundo para uma variável local, limpando o aviso do editor
        Level world = target.level();
        long gameTime = world.getGameTime();

        long lastHit = target.getPersistentData().getLong("mb_last_hit");
        long delta = gameTime - lastHit;

        double reductionFactor;
        if (delta >= DAMAGE_TIME) {
            reductionFactor = 1.0;
        } else {
            reductionFactor = (double) delta / DAMAGE_TIME;
        }

        // Nunca deixa virar zero
        reductionFactor = Math.max(reductionFactor, 0.1);

        // Na 1.21.1, usamos setNewDamage(float) para aplicar o novo valor modificado
        event.setNewDamage((float) (currentDamage * reductionFactor));

        target.getPersistentData().putLong("mb_last_hit", gameTime);
    }
}