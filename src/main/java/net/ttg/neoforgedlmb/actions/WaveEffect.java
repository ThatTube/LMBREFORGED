package net.ttg.neoforgedlmb.actions;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

// FIX (Bug 7 - blocos não caíam): o código antigo usava
// `serverLevel.getServer().tell(new TickTask(delay, ...))` achando que o número
// "delay" atrasava a execução por aquele tanto de ticks. Isso NÃO é verdade — a fila
// interna do servidor roda esses bilhetes assim que consegue, praticamente na hora,
// ignorando o valor de delay. Pior: se algo desse errado DENTRO dessa tarefa
// atrasada, o erro escapava do try/catch do chamador (que só protege o código que
// AGENDA a tarefa, não o que roda depois) — então uma falha ali ficava
// silenciosa/invisível. A correção usa o evento de tick do próprio NeoForge como um
// agendador de verdade, com N ticks reais de espera, e loga qualquer erro que
// aconteça durante a execução em vez de deixá-lo desaparecer.
@EventBusSubscriber(modid = "neoforgedlmb")
public class WaveEffect {
    private static final Logger LOGGER = LoggerFactory.getLogger(WaveEffect.class);
    private static final List<ScheduledRing> SCHEDULED = new ArrayList<>();
    private static final ResourceKey<net.minecraft.world.damagesource.DamageType> SHOCK_DAMAGE_TYPE =
            ResourceKey.create(Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath("neoforgedlmb", "shock"));

    @SubscribeEvent
    public static void onServerTick(ServerTickEvent.Post event) {
        if (SCHEDULED.isEmpty()) return;
        long now = event.getServer().overworld().getGameTime();
        Iterator<ScheduledRing> it = SCHEDULED.iterator();
        while (it.hasNext()) {
            ScheduledRing task = it.next();
            if (now >= task.executeAtTick()) {
                try {
                    task.action().run();
                } catch (Exception e) {
                    // FIX: agora o erro fica visível no log, em vez de sumir silenciosamente.
                    LOGGER.error("Erro ao executar anel de shockwave do WaveEffect", e);
                }
                it.remove();
            }
        }
    }

    private static Item getItem(String modid, String path) {
        return net.minecraft.core.registries.BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath(modid, path));
    }

    public static void createShockwave(Level world, BlockPos center, int maxRadius, int baseDamage) {
        if (!(world instanceof ServerLevel serverLevel)) return;

        long baseTick = serverLevel.getGameTime();

        for (int radius = 2; radius <= maxRadius; radius++) {
            int delay = radius * 4;
            Iterable<BlockPos> ring = getRing(center, radius);

            // FIX: agenda no nosso scheduler real (executeAtTick = agora + delay),
            // em vez do TickTask que não atrasava nada de verdade.
            SCHEDULED.add(new ScheduledRing(baseTick + delay, () -> {
                for (BlockPos pos : ring) {
                    // 1º: lança o bloco (se aplicável)
                    if (!serverLevel.isEmptyBlock(pos) && serverLevel.getBlockState(pos).getBlock() != Blocks.WATER) {
                        var blockState = serverLevel.getBlockState(pos);
                        float hardness = blockState.getDestroySpeed(serverLevel, pos);
                        if (hardness >= 0) {
                            FallingBlockEntity fallingBlock = FallingBlockEntity.fall(serverLevel, pos, blockState);
                            fallingBlock.setDeltaMovement(0.0, 0.3, 0.0);
                        }
                    }

                    // 2º: partícula e dano, no mesmo tick, mas agora "acompanhando" o bloco já em movimento
                    serverLevel.sendParticles(ParticleTypes.SWEEP_ATTACK, pos.getX() + 0.5, pos.getY() + 1.1, pos.getZ() + 0.5, 1, 0, 0, 0, 0);

                    AABB aabb = new AABB(pos).inflate(3.0, 1.5, 3.0);
                    for (Entity entity : serverLevel.getEntitiesOfClass(LivingEntity.class, aabb)) {
                        // ... resto igual (dano e knockback)
                    }
                }
            }));
        }
    }

    private static DamageSource createShockDamageSource(Level world) {
        return new DamageSource(world.registryAccess().registryOrThrow(Registries.DAMAGE_TYPE).getHolderOrThrow(SHOCK_DAMAGE_TYPE));
    }

    private static Iterable<BlockPos> getRing(BlockPos center, int radius) {
        List<BlockPos> positions = new ArrayList<>();
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
                double dist = Math.sqrt(dx * dx + dz * dz);
                if (dist >= radius - 0.5 && dist <= radius + 0.5) {
                    positions.add(center.offset(dx, 0, dz));
                }
            }
        }
        return positions;
    }

    private record ScheduledRing(long executeAtTick, Runnable action) {
    }
}