package net.darkhax.gamestages.packet;

import java.util.ArrayList;
import java.util.Collection;

import net.darkhax.gamestages.data.GameStageSaveHandler;
import net.darkhax.gamestages.data.IStageData;
import net.darkhax.gamestages.data.StageData;
import net.darkhax.gamestages.event.StagesSyncedEvent;
import net.minecraft.client.Minecraft;
import net.minecraftforge.common.MinecraftForge;

import cpw.mods.fml.common.network.ByteBufUtils;
import cpw.mods.fml.common.network.simpleimpl.IMessage;
import cpw.mods.fml.common.network.simpleimpl.IMessageHandler;
import cpw.mods.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;

public class MessageStages implements IMessage {

    private Collection<String> stages;

    public MessageStages() {}

    public MessageStages(Collection<String> stages) {
        this.stages = stages;
    }

    @Override
    public void fromBytes(ByteBuf buf) {
        int size = buf.readInt();
        this.stages = new ArrayList<String>(size);
        for (int i = 0; i < size; i++) {
            this.stages.add(ByteBufUtils.readUTF8String(buf));
        }
    }

    @Override
    public void toBytes(ByteBuf buf) {
        buf.writeInt(this.stages.size());
        for (String stage : this.stages) {
            ByteBufUtils.writeUTF8String(buf, stage);
        }
    }

    public static class Handler implements IMessageHandler<MessageStages, IMessage> {

        @Override
        public IMessage onMessage(final MessageStages message, MessageContext ctx) {
            Minecraft.getMinecraft()
                .func_152344_a(() -> {
                    IStageData clientData = new StageData();

                    for (String stageName : message.stages) {
                        clientData.addStage(stageName);
                    }

                    GameStageSaveHandler.setClientData(clientData);

                    // Alert listeners on the forge bus
                    MinecraftForge.EVENT_BUS.post(new StagesSyncedEvent(clientData));
                });
            return null;
        }
    }
}
