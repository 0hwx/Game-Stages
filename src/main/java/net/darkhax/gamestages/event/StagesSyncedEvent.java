package net.darkhax.gamestages.event;

import net.darkhax.gamestages.data.IStageData;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.player.PlayerEvent;

public class StagesSyncedEvent extends PlayerEvent {

    private final IStageData data;

    public StagesSyncedEvent(IStageData data) {

        this(data, Minecraft.getMinecraft().thePlayer);
    }

    public StagesSyncedEvent(IStageData data, EntityPlayer player) {

        super(player);
        this.data = data;
    }

    public IStageData getData() {

        return this.data;
    }
}
