package net.ttg.neoforgedlmb.actions;

import dev.kosmx.playerAnim.api.layered.IAnimation;
import dev.kosmx.playerAnim.api.layered.ModifierLayer;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationAccess;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationFactory;
import dev.kosmx.playerAnim.minecraftApi.PlayerAnimationRegistry;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.ttg.neoforgedlmb.ReforgedLMod;

@EventBusSubscriber(modid = "neoforgedlmb", bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class SetupAnimations {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        PlayerAnimationFactory.ANIMATION_DATA_FACTORY.registerFactory(
                ResourceLocation.fromNamespaceAndPath("neoforgedlmb", "player_animation"),
                1000,
                SetupAnimations::registerPlayerAnimations
        );
    }

    private static IAnimation registerPlayerAnimations(net.minecraft.client.player.AbstractClientPlayer player) {
        return new ModifierLayer<>();
    }

    @OnlyIn(Dist.CLIENT)
    public static void setAnimationClientside(Player player, String anim, boolean override) {
        if (player instanceof net.minecraft.client.player.AbstractClientPlayer player_) {
            var animation = (ModifierLayer<IAnimation>) PlayerAnimationAccess
                    .getPlayerAssociatedData(player_)
                    .get(ResourceLocation.fromNamespaceAndPath("neoforgedlmb", "player_animation"));

            if (animation == null) return;

            var playable = PlayerAnimationRegistry.getAnimation(
                    ResourceLocation.fromNamespaceAndPath("neoforgedlmb", anim)
            );

            if (playable == null) return; // evita a NullPointerException comum dessa lib quando o JSON não é achado

            if (override || !animation.isActive()) {
                animation.setAnimation(playable.playAnimation());
            }
        }
    }

    public static class NeoforgedlmbModAnimationMessage implements CustomPacketPayload {

        public static final Type<NeoforgedlmbModAnimationMessage> TYPE =
                new Type<>(ResourceLocation.fromNamespaceAndPath(ReforgedLMod.MOD_ID, "animation_message"));

        public static final StreamCodec<RegistryFriendlyByteBuf, NeoforgedlmbModAnimationMessage> STREAM_CODEC = StreamCodec.composite(
                ComponentSerialization.STREAM_CODEC, msg -> msg.animation,
                ByteBufCodecs.INT, msg -> msg.target,
                ByteBufCodecs.BOOL, msg -> msg.override,
                NeoforgedlmbModAnimationMessage::new
        );

        final Component animation;
        final int target;
        final boolean override;

        public NeoforgedlmbModAnimationMessage(Component animation, int target, boolean override) {
            this.animation = animation;
            this.target = target;
            this.override = override;
        }

        public static void handler(NeoforgedlmbModAnimationMessage message, IPayloadContext context) {
            context.enqueueWork(() -> {
                Level level = context.player().level();
                if (level.getEntity(message.target) != null) {
                    Player player = (Player) level.getEntity(message.target);
                    setAnimationClientside(player, message.animation.getString(), message.override);
                }
            });
        }

        public static void registerMessage(PayloadRegistrar registrar) {
            registrar.playBidirectional(TYPE, STREAM_CODEC, NeoforgedlmbModAnimationMessage::handler);
        }

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }
    }
}