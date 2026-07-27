package net.ttg.neoforgedlmb.actions;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(value = {Dist.CLIENT})
public class NeoforgedlmbModKeyMappings {
    public static final KeyMapping BOOTS_HABILITY = new KeyMapping("key.neoforgedlmb.boots_hability", GLFW.GLFW_KEY_R, "key.categories.lmb") {
        private boolean isDownOld = false;

        @Override
        public void setDown(boolean isDown) {
            super.setDown(isDown);
            if (isDownOld != isDown && isDown) {
                PacketDistributor.sendToServer(new BootsHabilityMessage(0, 0));
                if (Minecraft.getInstance().player != null) {
                    BootsHabilityMessage.pressAction(Minecraft.getInstance().player, 0, 0);
                }
            }
            isDownOld = isDown;
        }
    };
    /*public static final KeyMapping TAUNT = new KeyMapping("key.neoforgedlmb.taunt", GLFW.GLFW_KEY_G, "key.categories.lmb") {
        private boolean isDownOld = false;

        @Override
        public void setDown(boolean isDown) {
            super.setDown(isDown);
            if (isDownOld != isDown && isDown) {
                PacketDistributor.sendToServer(new TauntMessage(0, 0));
                TauntMessage.pressAction(Minecraft.getInstance().player, 0, 0);
            }
            isDownOld = isDown;
        }
    };
    public static final KeyMapping C = new KeyMapping("key.neoforgedlmb.c", GLFW.GLFW_KEY_C, "key.categories.lmb") {
        private boolean isDownOld = false;

        @Override
        public void setDown(boolean isDown) {
            super.setDown(isDown);
            if (isDownOld != isDown && isDown) {
                PacketDistributor.sendToServer(new CMessage(0, 0));
                CMessage.pressAction(Minecraft.getInstance().player, 0, 0);
            }
            isDownOld = isDown;
        }
    };
    */

    @SubscribeEvent
    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(BOOTS_HABILITY);
       /* event.register(TAUNT);
        event.register(C);*/
    }

    @EventBusSubscriber(value = {Dist.CLIENT})
    public static class KeyEventListener {
        @SubscribeEvent
        public static void onClientTick(ClientTickEvent.Post event) {
            if (Minecraft.getInstance().screen == null) {
                BOOTS_HABILITY.consumeClick();
               /* TAUNT.consumeClick();
                C.consumeClick(); */
            }
        }
    }
}