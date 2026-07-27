package net.ttg.neoforgedlmb.bossbar;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.CustomizeGuiOverlayEvent;

import java.util.UUID;

@EventBusSubscriber(value = Dist.CLIENT, modid = "neoforgedlmb")
public class CopperBossBar {

    // Chave de tradução em vez do texto fixo. O texto real fica no en_us.json.
    private static final String COPPER_BOSS_NAME_KEY = "entity.neoforgedlmb.monstrosity";

    private static final ResourceLocation CUSTOM_BAR_BG = ResourceLocation.fromNamespaceAndPath("neoforgedlmb", "textures/screens/copper_bossbar.png");
    private static final ResourceLocation CUSTOM_BAR_FILL = ResourceLocation.fromNamespaceAndPath("neoforgedlmb", "textures/screens/copper_bossbar_color.png");

    @SubscribeEvent
    public static void onRenderBossBar(CustomizeGuiOverlayEvent.BossEventProgress event) {
        // Filtro inicial: compara com o texto traduzido da chave, não com uma string fixa em inglês
        String copperBossName = Component.translatable(COPPER_BOSS_NAME_KEY).getString();
        if (event.getBossEvent().getName().getString().contains(copperBossName)) {
            event.setCanceled(true);

            Minecraft mc = Minecraft.getInstance();
            GuiGraphics guiGraphics = event.getGuiGraphics();

            int x = event.getX();
            int y = event.getY();
            int barWidth = 189;
            int barHeight = 32;

            // Renderiza o fundo
            guiGraphics.blit(CUSTOM_BAR_BG, x, y, 0, 0, barWidth, barHeight, barWidth, barHeight);

            // Renderiza o preenchimento
            float progress = event.getBossEvent().getProgress();
            int progressWidth = (int) (barWidth * progress);

            if (progressWidth > 0) {
                guiGraphics.blit(CUSTOM_BAR_FILL, x, y, 0, 0, progressWidth, barHeight, barWidth, barHeight);
            }

            // --- LÓGICA PARA FORÇAR O NOME REAL ---
            Component nameToShow = event.getBossEvent().getName();
            UUID bossId = event.getBossEvent().getId();

            // Tenta encontrar a entidade no mundo cliente para pegar o nome atualizado (etiqueta/renomeado)
            if (mc.level != null) {
                for (Entity entity : mc.level.entitiesForRendering()) {
                    // Verifica se o ID da barra bate com o ID da entidade
                    if (entity.getUUID().equals(bossId)) {
                        nameToShow = entity.getDisplayName();
                        break;
                    }
                }
            }

            // Centraliza o texto
            int textWidth = mc.font.width(nameToShow);
            int textX = mc.getWindow().getGuiScaledWidth() / 2 - textWidth / 2;
            int textY = y - 10;

            // Desenha o nome em CIANO (0x00FFFF) com sombra (true)
            guiGraphics.drawString(mc.font, nameToShow, textX, textY, 0x00FFFF, true);
        }
    }
}