package net.darkhax.gamestages.addons.crt;

import net.darkhax.gamestages.GameStageHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

import minetweaker.api.minecraft.MineTweakerMC;
import minetweaker.api.player.IPlayer;
import stanhebben.zenscript.annotations.ZenExpansion;
import stanhebben.zenscript.annotations.ZenMethod;

@ZenExpansion("minetweaker.player.IPlayer")
public class PlayerStageExpansion {

    // Checks if the player has the passed stage.
    @ZenMethod
    public static boolean hasGameStage(IPlayer player, String stage) {

        final EntityPlayer actualPlayer = MineTweakerMC.getPlayer(player);
        return GameStageHelper.hasStage(actualPlayer, stage);
    }

    // Checks if the player has any of the passed stages. They only need one.
    @ZenMethod
    public static boolean hasAnyGameStages(IPlayer player, String... stages) {

        final EntityPlayer actualPlayer = MineTweakerMC.getPlayer(player);
        return GameStageHelper.hasAnyOf(actualPlayer, stages);
    }

    // Checks if the player has all the passed stages.
    @ZenMethod
    public static boolean hasAllGameStages(IPlayer player, String... stages) {

        final EntityPlayer actualPlayer = MineTweakerMC.getPlayer(player);
        return GameStageHelper.hasAllOf(actualPlayer, stages);
    }

    // Unlocks a stage for a player.
    @ZenMethod
    public static void addGameStage(IPlayer player, String stage) {

        final EntityPlayer actualPlayer = MineTweakerMC.getPlayer(player);
        GameStageHelper.addStage((EntityPlayerMP) actualPlayer, stage);
        GameStageHelper.syncPlayer((EntityPlayerMP) actualPlayer);
    }

    // Locks a stage for a player.
    @ZenMethod
    public static void removeGameStage(IPlayer player, String stage) {

        final EntityPlayer actualPlayer = MineTweakerMC.getPlayer(player);
        GameStageHelper.removeStage((EntityPlayerMP) actualPlayer, stage);
        GameStageHelper.syncPlayer((EntityPlayerMP) actualPlayer);
    }
}
