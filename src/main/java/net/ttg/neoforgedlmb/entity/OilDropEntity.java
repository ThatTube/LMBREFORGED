package net.ttg.neoforgedlmb.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.EntityHitResult;
import net.ttg.neoforgedlmb.actions.OilDropProjectileHitsLivingEntity;

public class OilDropEntity extends ThrowableItemProjectile {

    // APENAS ESTE CONSTRUTOR para o registro (o Builder do EntityType usa este)
    public OilDropEntity(EntityType<? extends ThrowableItemProjectile> type, Level world) {
        super(type, world);
    }

    // CONSTRUTOR PARA DISPARO: aqui usamos o tipo da sua entidade registrada
    public OilDropEntity(Level world, LivingEntity shooter) {
        super(ModEntities.OIL_DROP.get(), shooter, world);
    }

    public static void shoot(OilEngineerEntity shooter, LivingEntity target) {
        // CORREÇÃO: Agora chamamos o construtor correto (Level, Shooter)
        OilDropEntity projectile = new OilDropEntity(shooter.level(), shooter);

        double dx = target.getX() - shooter.getX();
        double dy = target.getY(0.333) - projectile.getY();
        double dz = target.getZ() - shooter.getZ();
        double horizontalDistance = Math.sqrt(dx * dx + dz * dz);

        projectile.shoot(dx, dy + horizontalDistance * 0.15, dz, 1.5F, 1.0F);

        if (!shooter.level().isClientSide) {
            shooter.level().addFreshEntity(projectile);
        }
    }

    @Override
    protected Item getDefaultItem() {
        return Blocks.BLACK_CONCRETE.asItem();
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        if (!this.level().isClientSide) {
            OilDropProjectileHitsLivingEntity.execute(result.getEntity());
            this.discard();
        }
    }
}