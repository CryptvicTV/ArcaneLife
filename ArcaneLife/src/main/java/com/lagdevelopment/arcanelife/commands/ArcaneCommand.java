package com.lagdevelopment.arcanelife.commands;

import com.lagdevelopment.arcanelife.managers.LifeManager;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.ChatColor;


public class ArcaneCommand implements CommandExecutor {

    private final LifeManager lifeManager;

    public ArcaneCommand(LifeManager lifeManager) {
        this.lifeManager = lifeManager;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0) {
            sender.sendMessage("Usage: /arcane lives|powers distribute");
            return true;
        }
        if (args[0].equalsIgnoreCase("lives")) {
            if (args.length < 2) {
                sender.sendMessage(
                        ChatColor.RED + "Not A Valid Command!"+
                                ChatColor.WHITE+ "Try: /arcane lives distribute aka Crypt is tryna make this look more fancy and is playing around with colors");
                return true;
            }
            if (args[1].equalsIgnoreCase("distribute")) {
                for (Player player : Bukkit.getOnlinePlayers()) {
                    lifeManager.addPlayer(player.getUniqueId());
                }
                sender.sendMessage("Distributed 5 lives to " + Bukkit.getOnlinePlayers().size() + " players! \n Make sure to run /arcane powers distribute to give everyone their abilities!");
            } else {
                sender.sendMessage("Usage: /arcane lives distribute");
            }
        } else if (args[0].equalsIgnoreCase("powers")) {
            if (args.length < 2) {
                sender.sendMessage("Usage: /arcane powers distribute");
                return true;
            }
            if (args[1].equalsIgnoreCase("distribute")) {
                // empty for now
            } else {
                sender.sendMessage("Usage: /arcane powers distribute");
            }
        }
        return true;
    }
}