package net.ttg.neoforgedlmb;
// You were expecting a line of code. But it was me, DIO!!
/*
⣿⣿⣿⣿⣿⣿⣿⣿⣿⡆⢿⣿⣿⣿⣿⣿⣧⣿⠈⣴⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⢿⣿⣿⣿⣦⡙⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿
⣿⣿⣿⣿⣿⣿⣿⣿⣿⢃⣼⣿⣿⣿⣿⣿⠛⣿⡰⣿⣿⣿⣿⡟⠟⢹⣿⣿⠙⢿⣿⣌⢿⣿⣿⣿⣿⣮⡻⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷
⣿⣿⣿⣿⣿⣿⣿⣿⣯⠸⢿⣿⣿⣿⣿⣿⣧⣽⡷⠙⣿⠿⢿⣷⠠⡈⠻⣿⣧⠈⠻⣿⣆⠹⣿⣿⣿⣿⣿⣦⡙⠿⣿⣿⣿⣿⣿⣿⣿⡛
⣿⣿⣿⣿⣯⠉⣙⣛⣋⣴⣾⣿⣿⣿⣿⢣⡈⠘⠇⠀⢿⢠⣆⢻⡆⣿⠆⠈⠛⢧⠻⣦⣍⡓⠀⠶⢶⣶⣶⣶⣶⡶⠚⠿⣿⣿⣿⣿⣿⣿
⣿⣿⣿⣿⣿⣷⣌⣛⡛⢿⣿⣿⣿⣿⣿⡆⢁⠀⣤⣶⠘⢸⣿⡎⠇⢫⡞⣰⣿⣶⡄⠙⠛⣿⣷⣆⠀⠽⢿⠟⣫⡶⢛⣁⢹⣿⣿⣿⣿⣿
⣿⣿⣿⣿⣿⣿⣿⡿⢡⠘⣿⣿⡟⣷⠸⡿⠀⣼⣿⣿⣇⠀⠟⠃⠠⠟⠐⠋⢀⣈⠀⣠⣾⣿⣿⣿⣿⣿⠸⢸⣿⢀⣙⢿⠸⣿⣿⣿⣿⣿
⣿⣿⣿⣿⣿⣿⣿⠁⢃⢸⣿⣿⣧⢸⠀⠀⠀⡙⠻⠘⣿⠐⠀⠃⠀⠀⣴⡀⠂⠉⢰⣿⣿⣿⣿⣿⣿⣿⡄⣸⡿⢸⠟⣸⡇⢻⣿⣿⣿⠟
⣿⣿⣿⣿⣿⣿⣿⣦⣬⣌⠛⠉⣿⠀⣤⠀⡄⠈⠑⠂⢹⣷⣀⣠⣄⣤⣶⣶⣴⣶⣿⣿⣿⣿⣿⣿⣿⣿⣦⣿⣧⡀⣼⣿⠃⣾⣿⣿⣿⢎
⣿⣿⣿⣿⣿⣿⣿⡿⠟⢋⠅⠀⡟⠲⢿⣧⢀⡀⢀⣀⠈⢻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⢷⡿⢁⣼⣿⣿⣿⣧⡻
⣿⣿⣿⣿⣿⣿⣿⣿⣶⣶⣾⡇⢠⠁⢈⠻⡆⣿⣿⣿⠀⣾⠿⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⢰⢰⣶⣿⣿⣿⣿⣿⢯⣕
⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣼⣷⣼⣿⣦⠸⣿⣿⣦⣙⣶⣶⣾⣿⣿⣿⣿⣿⡟⢹⣿⣿⣿⣿⣿⣿⣿⡇⣼⣆⢻⣿⣿⣿⣿⣿⣟⢿
⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣦⠹⣿⣿⡟⠛⠛⢛⡭⠵⠖⠂⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⡇⢻⣿⣦⠀⣿⢻⣿⣿⣿⣦
⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣧⡙⣿⣷⣆⠉⣤⠖⣫⣴⣶⣾⠇⣿⣿⣿⣿⣿⣿⣿⠟⡡⢾⣿⣿⢡⠇⣼⣿⣿⣿⣿
⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣌⠻⣿⣷⠀⠸⠿⠿⠿⡋⢀⣿⣿⣿⣿⣿⠟⣡⣾⠇⣿⡿⢃⣠⣆⢿⣿⣿⣿⣿
⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣌⢻⣦⣍⣛⣚⡩⢴⣿⣿⣿⣿⢟⣵⣾⣿⡟⣸⣿⣿⣿⣿⣿⡆⠶⢶⡏⢱
⣿⠿⠛⣩⣭⡍⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣦⠹⣿⣤⣴⣶⣿⣿⡿⢛⣵⣿⣿⣿⣿⣡⣿⣿⣿⣿⣿⣿⣿⡌⢃⣴⣿
⣴⢢⣾⣿⣿⣿⡎⢿⡿⢋⣵⣶⣶⣦⠸⣿⣿⣿⣿⣿⣿⣿⣿⣿⡧⠻⠿⠿⠿⢛⣩⣴⣿⣿⣿⣿⣿⣿⣿⣿⠿⠿⣛⣛⣩⣵⡾⢟⣩⣴
⣶⣶⣶⣶⣦⢹⣿⡈⣴⣿⣿⡿⢋⣥⣾⣿⣿⣿⣿⣿⣿⠟⣋⠥⣒⣣⣤⡐⣿⢸⣿⣿⠿⠿⣛⣻⣭⣭⣶⣶⣿⠿⠿⣛⣫⣵⣾⣿⣿⣿
⣌⣻⣿⣿⣿⢸⡿⢃⡙⢿⠏⣴⣿⣿⣿⣿⣿⣿⣿⣿⡇⠰⠤⣬⣛⣛⢿⣧⢹⡸⠟⣡⡾⠟⣛⣛⣩⣭⣭⣶⣶⣿⣿⣿⣿⣿⣿⣿⣿⣿
⣿⣷⣿⣿⣿⢠⣴⣿⣿⠆⣸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣆⢷⣶⣦⣝⢢⢻⣌⢃⣼⢋⣴⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿
⣿⡿⣿⡿⢋⣼⣿⣿⢇⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⣸⣿⣿⣿⣦⡇⢡⡟⣡⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿
⣿⠄⣭⣴⣿⣿⣿⢏⣼⣿⣿⣿⣿⣿⣿⣿⠿⠿⣟⣛⣛⣃⢿⣿⣿⣿⣿⢡⡟⣰⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿
⣧⣾⣿⣿⣿⣿⢏⣾⣿⣿⡿⠟⣻⣭⣵⣶⣿⣿⣿⣿⣿⣿⣷⡝⢿⣿⡏⡞⣸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿
⣿⣿⣿⣿⡿⠃⠾⣛⣩⣵⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠿⠂⠋⢁⣠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿
⣿⣿⡿⠟⣡⣶⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡟⠃⢠⣴⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿
 */

import com.mojang.logging.LogUtils;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
//import net.ttg.neoforgedlmb.actions.BootsHabilityMessage;
import net.ttg.neoforgedlmb.actions.SetupAnimations;
import net.ttg.neoforgedlmb.block.ModBlocks;
import net.ttg.neoforgedlmb.entity.ModEntities;
import net.ttg.neoforgedlmb.entity.ModMobEffects;
import net.ttg.neoforgedlmb.item.ModArmorMaterials;
import net.ttg.neoforgedlmb.item.ModCreativeModeTabs;
import net.ttg.neoforgedlmb.item.ModItems;
import net.ttg.neoforgedlmb.potion.ModPotions;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(ReforgedLMod.MOD_ID)
public class ReforgedLMod {
    // Define mod id in a common place for everything to reference
    public static final String MOD_ID = "neoforgedlmb";
    // Directly reference a slf4j logger
    public static final Logger LOGGER = LogUtils.getLogger();
    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public ReforgedLMod(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::registerPayloads);
        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ExampleMod) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);


        ModCreativeModeTabs.register(modEventBus);

        ModItems.register(modEventBus);

        ModArmorMaterials.register(modEventBus);

        ModBlocks.register(modEventBus);

        ModEntities.register(modEventBus);

        ModAttributes.REGISTRY.register(modEventBus);

        ModMobEffects.REGISTRY.register(modEventBus);

        ModPotions.REGISTRY.register(modEventBus);

        // Register the item to a creative tab


        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {

    }

    // Add the example block item to the building blocks tab

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

    private void registerPayloads(RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("1");
        //BootsHabilityMessage.registerMessage(registrar);
        SetupAnimations.NeoforgedlmbModAnimationMessage.registerMessage(registrar);
        // TauntMessage.registerMessage(registrar);
        // CMessage.registerMessage(registrar);
    }

    @EventBusSubscriber(modid = MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void clientSetup(FMLClientSetupEvent event) {

        }
    }
}
