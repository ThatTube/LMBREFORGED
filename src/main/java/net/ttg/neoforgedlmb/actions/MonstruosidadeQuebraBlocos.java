package net.ttg.neoforgedlmb.actions;


import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LiquidBlock;

public class MonstruosidadeQuebraBlocos {

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) return;

        // O raio define a área de destruição ao redor do Boss
        int radius = 4;

        for (int xi = -radius; xi <= radius; xi++) {
            for (int zi = -radius; zi <= radius; zi++) {
                // Percorre a altura da entidade (de Y a Y+5)
                for (int yi = 0; yi <= 5; yi++) {
                    BlockPos targetPos = BlockPos.containing(x + xi, y + yi, z + zi);

                    // Verifica se o bloco não é líquido e se é quebrável (destructible)
                    if (!(world.getBlockState(targetPos).getBlock() instanceof LiquidBlock)) {
                        float destroySpeed = world.getBlockState(targetPos).getDestroySpeed(world, targetPos);

                        // Quebra apenas blocos com resistência menor que 22 (ex: Bedrock tem -1, Obsidiana tem 50)
                        if (destroySpeed >= 0 && destroySpeed < 22) {
                            // Dropa os itens e remove o bloco sem disparar evento de explosão
                            Block.dropResources(world.getBlockState(targetPos), (net.minecraft.world.level.Level) world, BlockPos.containing(x, y, z), null);
                            world.destroyBlock(targetPos, false);
                        }
                    }
                }
            }
        }
    }
}