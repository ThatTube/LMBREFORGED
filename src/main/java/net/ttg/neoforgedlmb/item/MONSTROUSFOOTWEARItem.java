package net.ttg.neoforgedlmb.item;

import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.*;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.ttg.neoforgedlmb.client.model.ModelCustomArmor;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/**
 * FIX (conversão 1.20.1 -> 1.21.1):
 * <p>
 * 1) ArmorMaterial não é mais uma interface implementável com métodos como
 * getDurabilityForType/getDefenseForType/getEnchantmentValue/etc. — agora é um record,
 * registrado como Holder<ArmorMaterial> (ver ModArmorMaterials). Por isso removemos o
 * "new ArmorMaterial() { ... }" inteiro e o construtor passou a receber esse Holder.
 * <p>
 * 2) appendHoverText mudou de (ItemStack, Level, List<Component>, TooltipFlag) para
 * (ItemStack, Item.TooltipContext, List<Component>, TooltipFlag). Item.TooltipContext
 * encapsula o Level (entre outras infos) — use context.level() se precisar dele.
 */
public abstract class MONSTROUSFOOTWEARItem extends ArmorItem {

    public MONSTROUSFOOTWEARItem(Holder<ArmorMaterial> material, ArmorItem.Type type, Item.Properties properties) {
        super(material, type, properties);
    }

    public static class Boots extends MONSTROUSFOOTWEARItem {
        // FIX: DeferredRegister.Items#registerItem exige um construtor que RECEBA
        // Item.Properties de fora (Function<Item.Properties, ? extends Item>), por isso
        // Boots::new como referência de metodo só bate se o construtor tiver esse parâmetro.
        // Nesta build, ArmorMaterial não tem mais campo de durabilidade — ela é definida
        // aqui, complementando o Properties recebido (mesma conta do original: 13 * 800
        // para o slot BOOTS).
        public Boots(Item.Properties properties) {
            super(ModArmorMaterials.MONSTROUS_FOOTWEAR, ArmorItem.Type.BOOTS,
                    properties.durability(13 * 45));
        }

        @Override
        public void initializeClient(Consumer<IClientItemExtensions> consumer) {
            consumer.accept(new IClientItemExtensions() {
                @Override
                @OnlyIn(Dist.CLIENT)
                public HumanoidModel<?> getHumanoidArmorModel(LivingEntity living, ItemStack stack, EquipmentSlot slot, HumanoidModel<?> defaultModel) {
                    HumanoidModel<?> armorModel = new HumanoidModel<>(new ModelPart(Collections.emptyList(),
                            Map.of("left_leg", new ModelCustomArmor(Minecraft.getInstance().getEntityModels().bakeLayer(ModelCustomArmor.LAYER_LOCATION)).armorLeftBoot, "right_leg",
                                    new ModelCustomArmor(Minecraft.getInstance().getEntityModels().bakeLayer(ModelCustomArmor.LAYER_LOCATION)).armorRightBoot, "head", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "hat",
                                    new ModelPart(Collections.emptyList(), Collections.emptyMap()), "body", new ModelPart(Collections.emptyList(), Collections.emptyMap()), "right_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()),
                                    "left_arm", new ModelPart(Collections.emptyList(), Collections.emptyMap()))));
                    armorModel.crouching = living.isShiftKeyDown();
                    armorModel.riding = defaultModel.riding;
                    armorModel.young = living.isBaby();
                    return armorModel;
                }
            });
        }

        @Override
        public boolean isDamageable(ItemStack stack) {
            return false;
        }

        @Override
        public void appendHoverText(ItemStack itemstack, Item.TooltipContext context, List<Component> list, TooltipFlag flag) {
            super.appendHoverText(itemstack, context, list, flag);
            list.add(Component.translatable("item.neoforgedlmb.monstrousfootwear_boots.description_0"));
        }

        // getArmorTexture(ItemStack, Entity, EquipmentSlot, ArmorMaterial.Layer, boolean innerModel)
        // já está correto no padrão 1.21.1 (movido de IClientItemExtensions para IItemExtension,
        // que Item já implementa nativamente).
        @Override
        public ResourceLocation getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, ArmorMaterial.Layer layer, boolean innerModel) {
            return ResourceLocation.parse("neoforgedlmb:textures/entity/pisantes.png");
        }
    }
}