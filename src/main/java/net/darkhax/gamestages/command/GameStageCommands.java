package net.darkhax.gamestages.command;

import java.util.List;

import net.darkhax.gamestages.GameStageHelper;
import net.darkhax.gamestages.data.GameStageSaveHandler;
import net.darkhax.gamestages.data.IStageData;
import net.minecraft.command.CommandBase;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.ChatComponentTranslation;

public class GameStageCommands extends CommandBase {

    @Override
    public String getCommandName() {
        return "gamestage";
    }

    @Override
    public int getRequiredPermissionLevel() {
        return 2;
    }

    @Override
    public String getCommandUsage(ICommandSender sender) {
        return "commands.gamestage.usage";
    }

    @Override
    public void processCommand(ICommandSender sender, String[] args) {
        if (args.length < 1) {
            throw new WrongUsageException(this.getCommandUsage(sender));
        }

        String sub = args[0].toLowerCase();

        if (sub.equals("reload")) {
            GameStageSaveHandler.reloadFakePlayers();
            GameStageSaveHandler.reloadKnownStages();
            sender.addChatMessage(new ChatComponentTranslation("commands.gamestage.reload.success"));
            return;
        }

        if (sub.equals("info")) {
            EntityPlayerMP target = args.length > 1 ? getPlayer(sender, args[1]) : getCommandSenderAsPlayer(sender);
            IStageData data = GameStageHelper.getPlayerData(target);
            String stages = data.getStages()
                .toString();
            sender.addChatMessage(
                new ChatComponentTranslation("commands.gamestage.info.stages", target.getCommandSenderName(), stages));
            return;
        }

        if (sub.equals("add") || sub.equals("remove")) {
            if (args.length < 3) throw new WrongUsageException(this.getCommandUsage(sender));

            EntityPlayerMP target = getPlayer(sender, args[1]);
            String stage = args[2];
            boolean adding = sub.equals("add");

            if (adding) {
                GameStageHelper.addStage(target, stage);
            } else {
                GameStageHelper.removeStage(target, stage);
            }

            sender.addChatMessage(
                new ChatComponentTranslation(
                    "commands.gamestage." + sub + ".success",
                    stage,
                    target.getCommandSenderName()));
            return;
        }

        if (sub.equals("clear")) {
            EntityPlayerMP target = args.length > 1 ? getPlayer(sender, args[1]) : getCommandSenderAsPlayer(sender);
            GameStageHelper.clearStages(target);
            sender.addChatMessage(
                new ChatComponentTranslation("commands.gamestage.clear.success", target.getCommandSenderName()));
            return;
        }
    }

    @Override
    public List addTabCompletionOptions(ICommandSender sender, String[] args) {
        if (args.length == 1) {
            return getListOfStringsMatchingLastWord(args, "add", "remove", "info", "clear", "reload", "check");
        }

        if (args.length == 2) {
            return getListOfStringsMatchingLastWord(
                args,
                MinecraftServer.getServer()
                    .getAllUsernames());
        }

        if (args.length == 3 && (args[0].equalsIgnoreCase("add") || args[0].equalsIgnoreCase("remove")
            || args[0].equalsIgnoreCase("check"))) {
            return getListOfStringsFromIterableMatchingLastWord(args, GameStageHelper.getKnownStages());
        }

        return null;
    }

    @Override
    public boolean isUsernameIndex(String[] args, int index) {
        return index == 1;
    }
}
