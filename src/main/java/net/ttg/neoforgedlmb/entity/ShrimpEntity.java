package net.ttg.neoforgedlmb.entity;

import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomSwimmingGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.PathType;

public class ShrimpEntity extends PathfinderMob {

    // --- ESTADO DE ANIMAÇÃO NATIVO ---
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState swimAnimationState = new AnimationState();

    public ShrimpEntity(EntityType<? extends ShrimpEntity> type, Level world) {
        super(type, world);
        this.xpReward = 2;
        this.setPathfindingMalus(PathType.WATER, 0);
        this.moveControl = new MoveControl(this);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.MAX_HEALTH, 3)
                .add(Attributes.FOLLOW_RANGE, 16);
    }

    // --- CONTROLE DE ANIMAÇÃO ---
    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) {
            if (this.isInWater()) {
                idleAnimationState.stop();
                swimAnimationState.startIfStopped(this.tickCount);
            } else {
                swimAnimationState.stop();
                idleAnimationState.startIfStopped(this.tickCount);
            }
        }
    }

    @Override
    protected PathNavigation createNavigation(Level world) {
        return new WaterBoundPathNavigation(this, world);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(2, new RandomSwimmingGoal(this, 4, 40));
        this.goalSelector.addGoal(3, new PanicGoal(this, 5));
    }
}