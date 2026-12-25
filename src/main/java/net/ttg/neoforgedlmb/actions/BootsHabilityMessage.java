package net.ttg.neoforgedlmb.actions;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.ttg.neoforgedlmb.ReforgedLMod;
/*
public class BootsHabilityMessage implements CustomPacketPayload {

    public static final Type<BootsHabilityMessage> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(ReforgedLMod.MOD_ID, "boots_hability"));

    public static final StreamCodec<FriendlyByteBuf, BootsHabilityMessage> STREAM_CODEC = StreamCodec.of(
            (buffer, message) -> {
                buffer.writeInt(message.type);
                buffer.writeInt(message.pressedms);
            },
            buffer -> new BootsHabilityMessage(buffer.readInt(), buffer.readInt())
    );

    int type, pressedms;

    public BootsHabilityMessage(int type, int pressedms) {
        this.type = type;
        this.pressedms = pressedms;
    }

    public static void handler(BootsHabilityMessage message, IPayloadContext context) {
        context.enqueueWork(() -> {
            pressAction((Player) context.player(), message.type, message.pressedms);
        });
    }

    public static void pressAction(Player entity, int type, int pressedms) {
        Level world = entity.level();
        double x = entity.getX();
        double y = entity.getY();
        double z = entity.getZ();
        // security measure to prevent arbitrary chunk generation
        if (!world.hasChunkAt(entity.blockPosition()))
            return;
        if (type == 0) {
            BootsHabilityOnKeyPressed.execute(world, x, y, z, entity);
        }
    }

    public static void registerMessage(PayloadRegistrar registrar) {
        registrar.playBidirectional(TYPE, STREAM_CODEC, BootsHabilityMessage::handler);
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
} */