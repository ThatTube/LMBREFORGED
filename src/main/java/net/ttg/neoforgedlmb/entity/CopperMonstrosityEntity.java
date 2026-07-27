package net.ttg.neoforgedlmb.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.windcharge.WindCharge;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;
import net.ttg.neoforgedlmb.actions.AnimaMonstruosidadeGerar;
import net.ttg.neoforgedlmb.actions.MonstruosidadeQuebraBlocos;
import net.ttg.neoforgedlmb.actions.WaveEffect;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.PlayState;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

import javax.annotation.Nullable;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class CopperMonstrosityEntity extends Monster implements GeoEntity {
    public static final EntityDataAccessor<Boolean> SHOOT = SynchedEntityData.defineId(CopperMonstrosityEntity.class, EntityDataSerializers.BOOLEAN);
    public static final EntityDataAccessor<String> ANIMATION = SynchedEntityData.defineId(CopperMonstrosityEntity.class, EntityDataSerializers.STRING);
    public static final EntityDataAccessor<String> TEXTURE = SynchedEntityData.defineId(CopperMonstrosityEntity.class, EntityDataSerializers.STRING);
    public static final EntityDataAccessor<Boolean> DORMANT = SynchedEntityData.defineId(CopperMonstrosityEntity.class, EntityDataSerializers.BOOLEAN);
    public static final EntityDataAccessor<Boolean> WAKING_UP = SynchedEntityData.defineId(CopperMonstrosityEntity.class, EntityDataSerializers.BOOLEAN);
    public static final EntityDataAccessor<Boolean> ATTACKING = SynchedEntityData.defineId(CopperMonstrosityEntity.class, EntityDataSerializers.BOOLEAN);
    private static final int ATTACK_ANIM_DURATION = 10;
    private static final int WAKE_UP_DURATION = 40;
    private static final int STRIKE_COOLDOWN_TIME = 100;
    private static final int RANGED_COOLDOWN_TIME = 80;
    private static final int AREA_COOLDOWN_TIME = 140;
    private static final int SLAP_COOLDOWN_TIME = 60;
    private static final int SUMMON_COOLDOWN_TIME = 400;
    // FIX (Bug 6 - barra de boss some ao sair/entrar no mundo): antes, jogadores só
    // eram adicionados à bossInfo UMA VEZ, no instante exato em que o boss terminava
    // de "acordar". Ao recarregar o mundo, o boss volta já acordado (o estado salvo
    // não passa de novo por essa transição), então esse código nunca roda de novo e
    // a barra (recriada vazia) nunca ganha jogadores. A correção é sincronizar todo
    // tick: adiciona quem está por perto, remove quem se afastou — do jeito que
    // bosses vanilla (ex: Ender Dragon) fazem.
    private static final double BOSS_BAR_RANGE_SQR = 64.0 * 64.0; // ajuste esse raio se quiser
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final ServerBossEvent bossInfo = new ServerBossEvent(this.getDisplayName(), ServerBossEvent.BossBarColor.BLUE, ServerBossEvent.BossBarOverlay.PROGRESS);
    // NOTE: este campo continua existindo só como "flag de controle" no lado do
    // servidor (usado no baseTick para saber qual *EffectTimer disparar). Ele NÃO
    // é mais a fonte de verdade da animação — quem manda agora é o accessor
    // sincronizado ANIMATION (via getSyncedAnimation()/setAnimation()), que é o
    // único valor que realmente chega até o cliente.
    public String animationprocedure = "empty";
    private int strikeInvulnerableTicks = 0;
    private int strikeCooldown = 0;
    private int rangedCooldown = 0;
    private int areaAttackCooldown = 0;
    private int slapCooldown = 0;
    private int summonCooldown = 0;
    private boolean isPerformingStrike = false;
    private boolean isPerformingRanged = false;
    private boolean isPerformingAreaAttack = false;
    private boolean isPerformingSlap = false;
    private boolean isPerformingSummon = false;
    private int strikeEffectTimer = 0;
    private int rangedEffectTimer = 0;
    private int areaAttackEffectTimer = 0;
    private int slapEffectTimer = 0;
    private int summonEffectTimer = 0;
    // FIX (Bug 4 - só toca "attack" e trava): o ataque básico (melee comum) era o
    // ÚNICO dos 6 ataques que não tinha um timer para resetar animationprocedure/
    // ANIMATION de volta para "empty" depois de tocar. Como ele é o ataque mais
    // frequente (acontece sempre que nenhum ataque especial é sorteado), assim que
    // ele disparava uma vez, a animação sincronizada ficava travada em "attack"
    // PARA SEMPRE — inclusive bloqueando idle/walk/sprint, que só tocam quando o
    // valor sincronizado é "empty". Este timer resolve isso.
    private int attackEffectTimer = 0;
    private int wakeUpTimer = 0;
    private String prevAnim = "empty";

    public CopperMonstrosityEntity(EntityType<CopperMonstrosityEntity> type, Level world) {
        super(type, world);
        xpReward = 35;
        setNoAi(false);
        setPersistenceRequired();
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.MAX_HEALTH, 800)
                .add(Attributes.ARMOR, 20)
                .add(Attributes.ATTACK_DAMAGE, 20)
                .add(Attributes.FOLLOW_RANGE, 64)
                .add(Attributes.KNOCKBACK_RESISTANCE, 100)
                .add(Attributes.ATTACK_KNOCKBACK, 1)
                .add(Attributes.STEP_HEIGHT, 1.0)
                .add(Attributes.SCALE, 1.5); // FIX: modelo 1.5x maior (afeta hitbox e render juntos)
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    @Override
    public net.minecraft.world.entity.EntityDimensions getDefaultDimensions(net.minecraft.world.entity.Pose pose) {
        // Substitui o antigo getStandingEyeHeight (removido no 1.21+):
        // agora a altura dos olhos é um campo das próprias dimensões da entidade.
        return super.getDefaultDimensions(pose).withEyeHeight(4.25F);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(SHOOT, false);
        builder.define(ANIMATION, "empty"); // FIX (Bug 1): valor inicial coerente com o resto do código ("empty", não "undefined")
        builder.define(TEXTURE, "copper_monstrosity");
        builder.define(DORMANT, true);
        builder.define(WAKING_UP, false);
        builder.define(ATTACKING, false);
    }

    public String getTexture() {
        return this.entityData.get(TEXTURE);
    }

    public void setTexture(String texture) {
        this.entityData.set(TEXTURE, texture);
    }

    public boolean isDormant() {
        return this.entityData.get(DORMANT);
    }

    public void setDormant(boolean dormant) {
        this.entityData.set(DORMANT, dormant);
    }

    public boolean isWakingUp() {
        return this.entityData.get(WAKING_UP);
    }

    public void setWakingUp(boolean waking) {
        this.entityData.set(WAKING_UP, waking);
    }

    public boolean isAttacking() {
        return this.entityData.get(ATTACKING);
    }

    public void setAttacking(boolean attacking) {
        this.entityData.set(ATTACKING, attacking);
    }

    public boolean isBusy() {
        return isPerformingStrike || isPerformingRanged ||
                isPerformingAreaAttack || isPerformingSlap || isPerformingSummon || isDormant() || isWakingUp();
    }

    @Override
    public boolean canCollideWith(Entity entity) {
        return true;
    }

    @Override
    public boolean canBeCollidedWith() {
        return true;
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.targetSelector.addGoal(0, new HurtByTargetGoal(this).setAlertOthers());
        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));

        this.goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.2, false) {
            // Não coloque nenhum metodo de alcance/reach aqui dentro!

            @Override
            public boolean canUse() {
                return super.canUse() && !isBusy();
            }

            @Override
            public boolean canContinueToUse() {
                return super.canContinueToUse() && !isBusy();
            }
        });

        this.goalSelector.addGoal(4, new RandomStrollGoal(this, 0.8));
        this.targetSelector.addGoal(5, new HurtByTargetGoal(this));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));
        this.goalSelector.addGoal(7, new FloatGoal(this));
    }

    @Override
    public boolean removeWhenFarAway(double distanceToClosestPlayer) {
        return false;
    }

    // FIX (Bug 3 - "gira demais"): fórmula antiga somava target.getBbWidth() sem
    // elevar ao quadrado, misturando unidade linear com unidade ao quadrado.
    // Isso deixava o alcance real menor que o esperado para um boss grande,
    // fazendo o MeleeAttackGoal nunca se considerar "perto o bastante" e ficar
    // reposicionando/girando sem parar em torno do alvo.
    @Override
    public boolean isWithinMeleeAttackRange(LivingEntity target) {
        double reach = this.getBbWidth() * 1.5 + target.getBbWidth() * 0.5;
        return this.distanceToSqr(target) <= reach * reach;
    }

    @Override
    public SoundEvent getHurtSound(DamageSource ds) {
        SoundEvent sound = BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.generic.hurt"));
        return sound != null ? sound : super.getHurtSound(ds);
    }

    @Override
    public SoundEvent getDeathSound() {
        SoundEvent sound = BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.generic.death"));
        return sound != null ? sound : super.getDeathSound();
    }

    @Override
    public boolean isPushable() {
        if (this.isDormant() || this.isWakingUp() || this.isBusy()) {
            return false;
        }
        return super.isPushable();
    }

    @Override
    public void push(Entity entity) {
        if (entity.getTags().contains("shockwave")) {
            return;
        }
        super.push(entity);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (this.isAttacking()) {
            amount *= 0.5f;
        }
        var damageTypeKey = net.minecraft.resources.ResourceKey.create(
                net.minecraft.core.registries.Registries.DAMAGE_TYPE,
                ResourceLocation.parse("neoforgedlmb:shock"));
        if (source.is(damageTypeKey)) {
            return false;
        }
        if (source.is(DamageTypes.LIGHTNING_BOLT)) return false;
        if (strikeInvulnerableTicks > 0) return false;
        if (source.is(DamageTypes.FALL)) return false;
        if (source.is(DamageTypes.EXPLOSION)) return false;
        if (this.isDormant()) {
            triggerWakeUp();
        }
        return super.hurt(source, amount);
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor world, DifficultyInstance difficulty, MobSpawnType reason,
                                        @Nullable SpawnGroupData livingdata) {
        SpawnGroupData retval = super.finalizeSpawn(world, difficulty, reason, livingdata);
        AnimaMonstruosidadeGerar.execute(this);
        this.setDormant(true);
        this.setWakingUp(false);
        return retval;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag compound) {
        super.addAdditionalSaveData(compound);
        compound.putInt("StrikeCooldown", this.strikeCooldown);
        compound.putInt("RangedCooldown", this.rangedCooldown);
        compound.putInt("AreaCooldown", this.areaAttackCooldown);
        compound.putInt("SlapCooldown", this.slapCooldown);
        compound.putInt("SummonCooldown", this.summonCooldown);
        compound.putBoolean("Dormant", this.isDormant());
        compound.putBoolean("WakingUp", this.isWakingUp());
        compound.putInt("WakeUpTimer", this.wakeUpTimer);
        compound.putBoolean("Attacking", this.isAttacking());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag compound) {
        super.readAdditionalSaveData(compound);
        if (compound.contains("StrikeCooldown")) this.strikeCooldown = compound.getInt("StrikeCooldown");
        if (compound.contains("RangedCooldown")) this.rangedCooldown = compound.getInt("RangedCooldown");
        if (compound.contains("AreaCooldown")) this.areaAttackCooldown = compound.getInt("AreaCooldown");
        if (compound.contains("SlapCooldown")) this.slapCooldown = compound.getInt("SlapCooldown");
        if (compound.contains("SummonCooldown")) this.summonCooldown = compound.getInt("SummonCooldown");
        if (compound.contains("Dormant")) this.setDormant(compound.getBoolean("Dormant"));
        if (compound.contains("WakingUp")) this.setWakingUp(compound.getBoolean("WakingUp"));
        if (compound.contains("WakeUpTimer")) this.wakeUpTimer = compound.getInt("WakeUpTimer");
        if (compound.contains("Attacking")) this.setAttacking(compound.getBoolean("Attacking"));
    }

    private void triggerWakeUp() {
        if (this.isDormant()) {
            this.setDormant(false);
            this.setWakingUp(true);
            this.wakeUpTimer = WAKE_UP_DURATION;
            SoundEvent wakeSound = BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.warden.emerge"));
            if (wakeSound != null) this.playSound(wakeSound, 1.0f, 0.5f);
        }
    }

    private void syncBossBar() {
        if (this.level().isClientSide()) return;
        // FIX: a barra só deve aparecer com o boss totalmente acordado — nem
        // dormindo, nem no meio da animação de "acordando".
        boolean isAwake = !this.isDormant() && !this.isWakingUp();
        for (Player player : this.level().players()) {
            if (!(player instanceof ServerPlayer serverPlayer)) continue;
            boolean shouldSee = isAwake && this.distanceToSqr(player) <= BOSS_BAR_RANGE_SQR;
            if (shouldSee) {
                this.bossInfo.addPlayer(serverPlayer);
            } else {
                this.bossInfo.removePlayer(serverPlayer);
            }
        }
    }

    // FIX (Bug 5): esta função sozinha agora decide TODA a pose do corpo — dormindo,
    // acordando, andando, parada, ou qualquer ataque — porque não existe mais um
    // segundo controller para competir por cima dela.

    @Override
    public void baseTick() {
        super.baseTick();
        MonstruosidadeQuebraBlocos.execute(this.level(), this.getX(), this.getY(), this.getZ(), this);

        // Recalcula a hitbox/dimensões da entidade a cada tick.
        this.refreshDimensions();

        this.syncBossBar(); // FIX (Bug 6): mantém a barra de boss sempre sincronizada, todo tick

        if (!this.level().isClientSide()) {
            if (strikeCooldown > 0) strikeCooldown--;
            if (rangedCooldown > 0) rangedCooldown--;
            if (areaAttackCooldown > 0) areaAttackCooldown--;
            if (slapCooldown > 0) slapCooldown--;
            if (summonCooldown > 0) summonCooldown--;
            if (strikeInvulnerableTicks > 0) strikeInvulnerableTicks--;
            if (strikeEffectTimer > 0) {
                strikeEffectTimer--;
                if (strikeEffectTimer == 10 && this.animationprocedure.equals("strike")) executeStrikeEffects();
                if (strikeEffectTimer == 0) {
                    this.animationprocedure = "empty";
                    this.setAnimation("empty"); // FIX (Bug 1): reseta também o valor sincronizado que o cliente enxerga
                    this.isPerformingStrike = false;
                    this.setAttacking(false);
                }
            }
            if (rangedEffectTimer > 0) {
                rangedEffectTimer--;
                if (rangedEffectTimer == 15 && this.animationprocedure.equals("shoot")) executeRangedAttack();
                if (rangedEffectTimer == 0) {
                    this.animationprocedure = "empty";
                    this.setAnimation("empty"); // FIX (Bug 1)
                    this.isPerformingRanged = false;
                }
            }
            if (areaAttackEffectTimer > 0) {
                areaAttackEffectTimer--;
                if (areaAttackEffectTimer == 15 && this.animationprocedure.equals("attackarea")) executeAreaAttack();
                if (areaAttackEffectTimer == 0) {
                    this.animationprocedure = "empty";
                    this.setAnimation("empty"); // FIX (Bug 1)
                    this.isPerformingAreaAttack = false;
                    this.setAttacking(false);
                }
            }
            if (slapEffectTimer > 0) {
                slapEffectTimer--;
                if (slapEffectTimer == 10 && this.animationprocedure.equals("slap")) executeSlapAttack();
                if (slapEffectTimer == 0) {
                    this.animationprocedure = "empty";
                    this.setAnimation("empty"); // FIX (Bug 1)
                    this.isPerformingSlap = false;
                    this.setAttacking(false);
                }
            }
            if (summonEffectTimer > 0) {
                summonEffectTimer--;
                if (summonEffectTimer == 15 && this.animationprocedure.equals("summon")) executeSummon();
                if (summonEffectTimer == 0) {
                    this.animationprocedure = "empty";
                    this.setAnimation("empty"); // FIX (Bug 1)
                    this.isPerformingSummon = false;
                }
            }
            // FIX (Bug 4): timer que faltava para o ataque básico. Sem isso, a
            // animação "attack" nunca era desligada e ficava travada para sempre.
            if (attackEffectTimer > 0) {
                attackEffectTimer--;
                if (attackEffectTimer == 0) {
                    this.animationprocedure = "empty";
                    this.setAnimation("empty");
                }
            }
        }
    }

    @Override
    public void customServerAiStep() {
        if (this.isDormant()) {
            this.setDeltaMovement(0, this.getDeltaMovement().y, 0);
            this.getNavigation().stop();
            this.getLookControl().setLookAt(this.getX(), this.getY(), this.getZ());
            boolean trigger = false;
            LivingEntity sleepTarget = this.getTarget();
            if (sleepTarget != null && this.distanceToSqr(sleepTarget) <= 225.0D) trigger = true;
            else {
                Player nearestPlayer = this.level().getNearestPlayer(this, 15.0D);
                if (nearestPlayer != null && !nearestPlayer.isCreative() && !nearestPlayer.isSpectator())
                    trigger = true;
            }
            if (trigger) triggerWakeUp();
            this.bossInfo.setProgress(this.getHealth() / this.getMaxHealth());
            return;
        }
        if (this.isWakingUp()) {
            this.setDeltaMovement(0, this.getDeltaMovement().y, 0);
            this.getNavigation().stop();
            this.wakeUpTimer--;
            if (this.wakeUpTimer <= 0) {
                this.setWakingUp(false);
                // FIX (Bug 6): não precisa mais adicionar jogadores aqui — syncBossBar()
                // já roda todo tick no baseTick() e cuida disso continuamente.
            }
            this.bossInfo.setProgress(this.getHealth() / this.getMaxHealth());
            return;
        }
        // FIX (giro/parado): enquanto ocupada com um ataque, zera o momentum, trava a
        // navegação e trava o corpo olhando pro alvo (sem o snap incondicional de yBodyRot
        // que existia no fim do método, causador do "spin").
        if (this.isBusy() && !this.isDormant() && !this.isWakingUp()) {
            this.setDeltaMovement(0, this.getDeltaMovement().y, 0);
            this.getNavigation().stop();
            if (this.getTarget() != null) {
                this.getLookControl().setLookAt(this.getTarget(), 100.0F, 100.0F);
                this.setYBodyRot(this.yHeadRot);
                this.yBodyRot = this.yHeadRot;
            }
        }
        super.customServerAiStep();
        this.bossInfo.setProgress(this.getHealth() / this.getMaxHealth());
        if (!this.level().isClientSide() && this.getTarget() != null && rangedCooldown <= 0 && !isBusy()) {
            LivingEntity target = this.getTarget();
            double distance = this.distanceToSqr(target);
            if (distance > 64.0 && distance < 256.0 && this.hasLineOfSight(target)) {
                if (ThreadLocalRandom.current().nextDouble() < 0.4) {
                    performRangedAttack();
                }
            }
        }
        // FIX (giro no lugar): removido o sync incondicional de yBodyRot=yHeadRot que
        // rodava aqui todo tick com maxYRot=100 e "chicoteava" o corpo. A cabeça agora
        // segue o alvo suavemente pelo motor nativo do Mob quando não está ocupada;
        // o corpo só é forçado a acompanhar durante isBusy() (bloco acima).
        LivingEntity target = this.getTarget();
        if (target != null && !this.isBusy()) {
            this.getLookControl().setLookAt(target, 30.0F, 30.0F);
        }
    }

    // FIX (Bug 5 - disputa entre controllers): antes existiam DUAS funções separadas
    // (movementPredicate + attackingPredicate) cada uma com seu próprio controller,
    // e o "attacking" (movido pelo balanço nativo do Minecraft, que dispara em TODO
    // ataque) sempre acabava sobrescrevendo visualmente a animação certa. Agora só
    // existe esta função, dona única da pose do corpo:
    // 1) dormindo/acordando têm prioridade máxima;
    // 2) se há um ataque em andamento (valor sincronizado != "empty"), toca a
    //    animação exata daquele ataque;
    // 3) senão, cai no comportamento de movimento normal (idle/walk/sprint/death).
    private PlayState procedurePredicate(software.bernie.geckolib.animation.AnimationState<CopperMonstrosityEntity> event) {
        if (this.isWakingUp()) return event.setAndContinue(RawAnimation.begin().thenPlay("spawn"));
        if (this.isDormant()) return event.setAndContinue(RawAnimation.begin().thenLoop("sleep"));

        String currentProc = this.getSyncedAnimation();
        if (!currentProc.equals("empty") && !currentProc.equals("undefined")) {
            if (!currentProc.equals(prevAnim)) {
                event.getController().forceAnimationReset();
                event.getController().setAnimation(RawAnimation.begin().thenPlay(currentProc));
            }
            prevAnim = currentProc;
            return PlayState.CONTINUE;
        }
        prevAnim = "empty";

        if (event.isMoving() || !(event.getLimbSwingAmount() > -0.15F && event.getLimbSwingAmount() < 0.15F)) {
            if (this.getTarget() != null) return event.setAndContinue(RawAnimation.begin().thenLoop("sprint"));
            return event.setAndContinue(RawAnimation.begin().thenLoop("walk"));
        }
        if (this.isDeadOrDying()) return event.setAndContinue(RawAnimation.begin().thenPlay("death"));
        return event.setAndContinue(RawAnimation.begin().thenLoop("idle"));
    }

    @Override
    protected void tickDeath() {
        ++this.deathTime;
        if (this.deathTime == 40) {
            this.bossInfo.removeAllPlayers();
            this.remove(CopperMonstrosityEntity.RemovalReason.KILLED);
            this.dropExperience(45);
        }
    }

    private void dropExperience(int i) {
    }

    @Override
    public void remove(RemovalReason reason) {
        this.bossInfo.removeAllPlayers();
        super.remove(reason);
    }

    public String getSyncedAnimation() {
        return this.entityData.get(ANIMATION);
    }

    public void setAnimation(String animation) {
        this.entityData.set(ANIMATION, animation);
    }

    // FIX (Bug 5 - só toca "attack" nos ataques especiais): antes existiam DOIS
    // controllers competindo pelo mesmo corpo. O controller "attacking" reagia ao
    // balanço de braço NATIVO do Minecraft (que o MeleeAttackGoal dispara em TODO
    // ataque, mesmo quando o ataque escolhido era "strike", "slap", etc.) e tocava
    // "attack" por cima da animação certa que o "procedure" já estava tocando.
    // Resultado: toda vez que qualquer ataque acontecia, "attacking" atropelava
    // visualmente a animação específica. A correção é ter um ÚNICO controller no
    // comando da pose do corpo, movido inteiramente pelo valor sincronizado
    // (ANIMATION), sem depender do balanço automático do Minecraft.
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "procedure", 4, this::procedurePredicate));
    }

    // FIX (Bug 2 - "bate de menos"): antes um único ThreadLocalRandom.nextDouble()
    // era reaproveitado em 4 comparações (summon/area/strike/slap), distorcendo as
    // chances reais. Agora cada checagem sorteia seu próprio número, então as
    // probabilidades (10%/40%/30%/50%) realmente valem o que dizem valer.
    @Override
    public boolean doHurtTarget(Entity target) {
        if (isBusy()) return false;
        if (!(target instanceof LivingEntity living)) return super.doHurtTarget(target);
        this.getNavigation().stop();
        double distSqr = this.distanceToSqr(target);

        if (summonCooldown <= 0 && ThreadLocalRandom.current().nextDouble() < 0.1) {
            performSummon();
            return true;
        }
        if (areaAttackCooldown <= 0 && distSqr < 36.0 && ThreadLocalRandom.current().nextDouble() < 0.4) {
            performAreaAttack();
            return true;
        }
        if (strikeCooldown <= 0 && ThreadLocalRandom.current().nextDouble() < 0.3) {
            startStrike();
            return true;
        }
        if (slapCooldown <= 0 && ThreadLocalRandom.current().nextDouble() < 0.5) {
            performSlap();
            return true;
        }

        this.animationprocedure = "attack";
        this.setAnimation("attack");
        this.setAttacking(true);
        this.attackEffectTimer = ATTACK_ANIM_DURATION; // FIX (Bug 4): agora ele desliga sozinho
        float damage = 15.0f;
        boolean hit = living.hurt(this.damageSources().mobAttack(this), damage);
        if (hit) {
            living.knockback(0.6, living.getX() - this.getX(), living.getZ() - this.getZ());
            SoundEvent attackSound = BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.iron_golem.attack"));
            if (attackSound != null) this.playSound(attackSound, 1.0f, 0.7f);
        }
        this.setAttacking(false);
        return hit;
    }

    private void startStrike() {
        this.getNavigation().stop();
        this.animationprocedure = "strike";
        this.setAnimation("strike");
        this.isPerformingStrike = true;
        this.setAttacking(true);
        strikeEffectTimer = 20;
        this.strikeInvulnerableTicks = 30;
        this.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 40, 2, false, false));
        if (BuiltInRegistries.MOB_EFFECT.containsKey(ResourceLocation.parse("neoforgedlmb:heavy"))) {
            this.addEffect(new MobEffectInstance(
                    ModMobEffects.HEAVY, // ATENÇÃO: confirme se "ModMobEffects" está importado no seu projeto real
                    60, 255, false, false
            ));
        }
        SoundEvent preparationSound = BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.iron_golem.attack"));
        if (preparationSound != null) this.playSound(preparationSound, 1.5f, 0.8f);
        strikeCooldown = STRIKE_COOLDOWN_TIME;
    }

    private void performRangedAttack() {
        this.getNavigation().stop();
        this.animationprocedure = "shoot";
        this.setAnimation("shoot");
        this.isPerformingRanged = true;
        rangedEffectTimer = 25;
        this.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 25, 3, false, true));
        SoundEvent windSound = BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("item.trident.throw"));
        if (windSound != null) this.playSound(windSound, 1.0f, 0.5f);
        rangedCooldown = RANGED_COOLDOWN_TIME;
    }

    private void performAreaAttack() {
        this.getNavigation().stop();
        this.animationprocedure = "attackarea";
        this.setAnimation("attackarea");
        this.isPerformingAreaAttack = true;
        this.setAttacking(true);
        areaAttackEffectTimer = 20;
        areaAttackCooldown = AREA_COOLDOWN_TIME;
    }

    private void performSlap() {
        this.getNavigation().stop();
        this.animationprocedure = "slap";
        this.setAnimation("slap");
        this.isPerformingSlap = true;
        this.setAttacking(true);
        slapEffectTimer = 15;
        slapCooldown = SLAP_COOLDOWN_TIME;
    }

    private void performSummon() {
        this.getNavigation().stop();
        this.animationprocedure = "summon";
        this.setAnimation("summon");
        this.isPerformingSummon = true;
        summonEffectTimer = 25;
        summonCooldown = SUMMON_COOLDOWN_TIME;
        SoundEvent summonSound = BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.evoker.prepare_summon"));
        if (summonSound != null) this.playSound(summonSound, 1.0f, 1.0f);
    }

    private void executeStrikeEffects() {
        try {
            BlockPos center = new BlockPos((int) this.getX(), (int) this.getY() - 1, (int) this.getZ());
            WaveEffect.createShockwave(this.level(), center, 8, 12);
            SoundEvent genericExplode = BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.generic.explode"));
            if (genericExplode != null) this.playSound(genericExplode, 1.0f, 1.5f);
        } catch (Exception ignored) {
        }
    }

    private void executeSummon() {
        if (this.level().isClientSide()) return;
        Vec3 look = this.getLookAngle();
        Vec3 right = new Vec3(-look.z, 0, look.x).normalize();
        Vec3 left = right.scale(-1);
        BlockPos rightPos = this.blockPosition().offset((int) right.x, 0, (int) right.z);
        BlockPos leftPos = this.blockPosition().offset((int) left.x, 0, (int) left.z);
        spawnEngineer(rightPos);
        spawnEngineer(leftPos);
    }

    private void spawnEngineer(BlockPos pos) {
        Entity entity = ModEntities.OIL_ENGINER.get().create(this.level());
        if (entity instanceof Mob mob) {
            mob.moveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, this.getYRot(), 0);
            mob.finalizeSpawn((ServerLevelAccessor) this.level(), this.level().getCurrentDifficultyAt(pos), MobSpawnType.MOB_SUMMONED, null);
            if (this.getTarget() != null) {
                mob.setTarget(this.getTarget());
            }
            this.level().addFreshEntity(mob);
            ((ServerLevel) this.level()).sendParticles(ParticleTypes.POOF, mob.getX(), mob.getY() + 1, mob.getZ(), 10, 0.3, 0.3, 0.3, 0.1);
        }
    }

    private void executeSlapAttack() {
        if (this.getTarget() == null) return;
        Entity target = this.getTarget();
        if (this.distanceToSqr(target) < 30.0) {
            float damage = 15.0f;
            if (target.hurt(this.damageSources().mobAttack(this), damage)) {
                if (target instanceof LivingEntity living) {
                    double d0 = living.getX() - this.getX();
                    double d1 = living.getZ() - this.getZ();
                    living.knockback(3.0F, -d0, -d1);
                }
                SoundEvent slapSound = BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.player.attack.knockback"));
                if (slapSound != null) this.playSound(slapSound, 1.0f, 0.5f);
            }
        }
    }

    private void executeAreaAttack() {
        double range = 6.0;
        double coneAngle = 120.0;
        float damage = 22.0f;
        Vec3 lookDir = this.getLookAngle().multiply(1, 0, 1).normalize();
        List<LivingEntity> entities = this.level().getEntitiesOfClass(LivingEntity.class, this.getBoundingBox().inflate(range, 2.0, range));
        for (LivingEntity entity : entities) {
            if (entity == this) continue;
            double yDiff = entity.getY() - this.getY();
            if (yDiff < -1.0 || yDiff > 2.5) continue;
            Vec3 targetDir = entity.position().subtract(this.position()).multiply(1, 0, 1).normalize();
            double dotProduct = lookDir.dot(targetDir);
            double angleThreshold = Math.cos(Math.toRadians(coneAngle / 2.0));
            if (dotProduct > angleThreshold && this.distanceTo(entity) <= range) {
                entity.hurt(this.damageSources().mobAttack(this), damage);
                ((ServerLevel) this.level()).sendParticles(ParticleTypes.EXPLOSION, entity.getX(), entity.getY(), entity.getZ(), 1, 0, 0, 0, 0);
            }
        }
        SoundEvent smashSound = BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.generic.explode"));
        if (smashSound != null) this.playSound(smashSound, 1.0f, 1.2f);
    }

    private void executeRangedAttack() {
        LivingEntity target = this.getTarget();
        if (target == null) return;
        double targetX = target.getX();
        double targetY = target.getY() + target.getEyeHeight() * 0.5;
        double targetZ = target.getZ();
        double spawnX = this.getX() + this.getLookAngle().x * 4.0;
        double spawnY = this.getY() + 4.0;
        double spawnZ = this.getZ() + this.getLookAngle().z * 4.0;
        for (int i = 0; i < 2; i++) {
            WindCharge projectile = new WindCharge(EntityType.WIND_CHARGE, this.level());
            projectile.setOwner(this);
            projectile.setPos(spawnX, spawnY, spawnZ);
            double dx = targetX - spawnX;
            double dy = targetY - spawnY;
            double dz = targetZ - spawnZ;
            double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
            if (distance > 0) {
                dx /= distance;
                dy /= distance;
                dz /= distance;
            }
            double variationX = (ThreadLocalRandom.current().nextDouble() - 0.5) * 0.1;
            double variationY = (ThreadLocalRandom.current().nextDouble() - 0.5) * 0.05;
            double variationZ = (ThreadLocalRandom.current().nextDouble() - 0.5) * 0.1;
            double finalDx = dx * 0.9 + variationX;
            double finalDy = dy * 0.9 + variationY;
            double finalDz = dz * 0.9 + variationZ;
            double finalDistance = Math.sqrt(finalDx * finalDx + finalDy * finalDy + finalDz * finalDz);
            if (finalDistance > 0) {
                finalDx /= finalDistance;
                finalDy /= finalDistance;
                finalDz /= finalDistance;
            }
            projectile.shoot(finalDx, finalDy, finalDz, 2.0F, 0.0F);
            projectile.setNoGravity(true);
            this.level().addFreshEntity(projectile);
        }
    }
}