package net.ttg.neoforgedlmb.item;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Bee;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.Level;
import net.ttg.neoforgedlmb.item.event.GenericItemRenderer;
import software.bernie.geckolib.animatable.GeoItem;
import software.bernie.geckolib.animatable.SingletonGeoAnimatable;
import software.bernie.geckolib.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.animation.AnimatableManager;
import software.bernie.geckolib.animation.AnimationController;
import software.bernie.geckolib.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

public class HoneyHammerItem extends Item implements GeoItem {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public HoneyHammerItem(Properties properties) {
        // Define a durabilidade do item (200 usos) e seus atributos de combate (7.0 de Dano, -3.0 de Velocidade)
        super(properties

                .attributes(createCustomAttributes(9.0, -2.8)));

        // Registra o item no sistema do GeckoLib para sincronizar as animações
        SingletonGeoAnimatable.registerSyncedAnimatable(this);
    }

    // --- CONFIGURAÇÃO DE ATRIBUTOS (Dano e Velocidade) ---
    private static ItemAttributeModifiers createCustomAttributes(double damage, double speed) {
        return ItemAttributeModifiers.builder()
                .add(Attributes.ATTACK_DAMAGE,
                        new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, damage, AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND)
                .add(Attributes.ATTACK_SPEED,
                        new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, speed, AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND)
                .build();
    }

    @Override
    public void initializeClient(java.util.function.Consumer<net.neoforged.neoforge.client.extensions.common.IClientItemExtensions> consumer) {
        consumer.accept(new net.neoforged.neoforge.client.extensions.common.IClientItemExtensions() {
            private GenericItemRenderer<HoneyHammerItem> renderer;

            @Override
            public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer() {
                if (this.renderer == null) {
                    this.renderer = new GenericItemRenderer<>("honey_h");
                }
                return this.renderer;
            }
        });
    }

    // --- CONFIGURAÇÃO DE ANIMAÇÕES (GECKOLIB) ---
    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "controller", 0, state -> {
            // Animação IDLE padrão ("0")
            return state.setAndContinue(RawAnimation.begin().thenLoop("0"));
        })
                // Aciona a animação de ataque ("1") quando chamado manualmente
                .triggerableAnim("attack", RawAnimation.begin().thenPlay("1")));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    // --- LÓGICA DE COMBATE, EFEITOS E QUEBRA ---
    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        // 1. Aplica Veneno por 5 segundos (100 ticks) no alvo
        target.addEffect(new MobEffectInstance(MobEffects.POISON, 100, 0));

        Level level = attacker.level();
        if (level instanceof ServerLevel serverLevel) {
            // 2. Dispara a animação "1" do GeckoLib
            long instanceId = GeoItem.getId(stack);
            triggerAnim(attacker, instanceId, "controller", "attack");

            // 3. Lógica de quebra (Spawnar a Abelha e tocar o som)
            if (stack.getDamageValue() >= stack.getMaxDamage() - 1) {
                // Spawna a abelha
                Bee bee = EntityType.BEE.create(serverLevel);
                if (bee != null) {
                    bee.setPos(attacker.getX(), attacker.getY() + 1.0, attacker.getZ());
                    serverLevel.addFreshEntity(bee);
                }

                // Toca o som de saída da colmeia
                serverLevel.playSound(
                        null,
                        attacker.getX(),
                        attacker.getY(),
                        attacker.getZ(),
                        SoundEvents.BEEHIVE_EXIT,
                        SoundSource.PLAYERS,
                        1.0F,
                        1.0F
                );
            }
        }

        // 4. Aplica o desgaste de 1 de durabilidade no item
        stack.hurtAndBreak(1, attacker, EquipmentSlot.MAINHAND);
        return true;
    }
}