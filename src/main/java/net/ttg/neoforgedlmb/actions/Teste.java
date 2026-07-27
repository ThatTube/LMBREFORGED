package net.ttg.neoforgedlmb.actions;


import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;

public class Teste {
    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null)
            return;

        // Reprodução de som de forma simplificada e eficiente
        if (world instanceof Level level) {
            level.playSound(
                    null,
                    BlockPos.containing(x, y, z),
                    BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.generic.explode")),
                    SoundSource.NEUTRAL,
                    1.0f,
                    1.6f
            );
        }

        // Execução do efeito de onda de choque
        BlockPos center = BlockPos.containing(x, y + 1, z);
        if (world instanceof Level level) {
            WaveEffect.createShockwave(level, center, 8, 20);
        }
    }
}