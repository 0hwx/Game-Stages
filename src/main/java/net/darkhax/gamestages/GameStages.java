package net.darkhax.gamestages;

import net.darkhax.gamestages.addons.crt.PlayerStageExpansion;
import net.darkhax.gamestages.command.GameStageCommands;
import net.darkhax.gamestages.data.GameStageSaveHandler;
import net.darkhax.gamestages.data.IStageData;
import net.darkhax.gamestages.packet.GameStagesPacketHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.util.EnumChatFormatting;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.common.MinecraftForge;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.Loader;
import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPostInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.event.FMLServerStartingEvent;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;
import cpw.mods.fml.relauncher.Side;
import cpw.mods.fml.relauncher.SideOnly;
import minetweaker.MineTweakerAPI;

@Mod(modid = GameStages.MOD_ID, name = GameStages.NAME, version = "1.0.0")
public class GameStages {

    public static final String MOD_ID = "gamestages";
    public static final String NAME = "Game Stages";
    public static final Logger LOG = LogManager.getLogger("Game Stages");
    public static final GameStagesPacketHandler NETWORK = new GameStagesPacketHandler();

    private static boolean isMinetweakerLoaded;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        GameStageSaveHandler.reloadFakePlayers();
        GameStageSaveHandler.reloadKnownStages();
        MinecraftForge.EVENT_BUS.register(new GameStageSaveHandler());
        FMLCommonHandler.instance()
            .bus()
            .register(new GameStageSaveHandler());
        if (event.getSide()
            .isClient()) {
            MinecraftForge.EVENT_BUS.register(this);
        }
        isMinetweakerLoaded = Loader.isModLoaded("MineTweaker3");
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        if (isMinetweakerLoaded) {
            MineTweakerAPI.registerClass(PlayerStageExpansion.class);
        }
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        if (event.getSide()
            .isClient()) {
            if (Minecraft.getMinecraft()
                .getResourceManager() instanceof IReloadableResourceManager Listener) {
                Listener.registerReloadListener(new GameStageReloader());
            }
        }
    }

    @Mod.EventHandler
    public void serverStarting(FMLServerStartingEvent event) {
        // In 1.7.10, commands are registered here
        event.registerServerCommand(new GameStageCommands());
    }

    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void onDebugText(RenderGameOverlayEvent.Text event) {
        Minecraft mc = Minecraft.getMinecraft();

        // 1.7.10 check for debug screen
        if (mc.gameSettings.showDebugInfo) {

            if (Minecraft.isGuiEnabled() && mc.thePlayer.isSneaking()) {
                IStageData data = GameStageHelper.getPlayerData(mc.thePlayer);

                if (data != null) {
                    event.right.add(EnumChatFormatting.GOLD + "" + EnumChatFormatting.UNDERLINE + "GameStages");
                    event.right.add(
                        "Count: " + data.getStages()
                            .size());
                    event.right.add(
                        "Type: " + data.getClass()
                            .getSimpleName());
                    event.right.add(
                        "Stages: " + data.getStages()
                            .toString());
                }
            } else {
                event.right.add(EnumChatFormatting.GOLD + "" + EnumChatFormatting.UNDERLINE + "GameStages [Shift]");
            }
        }
    }
}
