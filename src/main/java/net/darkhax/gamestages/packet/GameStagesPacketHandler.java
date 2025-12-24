package net.darkhax.gamestages.packet;

import net.darkhax.gamestages.GameStages;
import net.minecraft.entity.player.EntityPlayerMP;

import cpw.mods.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import cpw.mods.fml.relauncher.Side;

public class GameStagesPacketHandler {

    private final SimpleNetworkWrapper channel = new SimpleNetworkWrapper(GameStages.MOD_ID);

    public GameStagesPacketHandler() {
        channel.registerMessage(MessageStages.Handler.class, MessageStages.class, 1, Side.CLIENT);
    }

    public void syncPlayerStages(EntityPlayerMP player, MessageStages msg) {
        if (msg != null && player != null) {
            channel.sendTo(msg, player);
        }
    }
}
