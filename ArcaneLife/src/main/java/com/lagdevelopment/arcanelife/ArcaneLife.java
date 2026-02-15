package com.lagdevelopment.arcanelife;

import com.lagdevelopment.arcanelife.commands.ArcaneCommand;
import com.lagdevelopment.arcanelife.listeners.PlayerListener;
import com.lagdevelopment.arcanelife.managers.LifeManager;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;

public class ArcaneLife extends JavaPlugin {

    private LifeManager lifeManager;

    @Override
    public void onEnable() {
        this.lifeManager = new LifeManager();
        setupTeams();
        getServer().getPluginManager().registerEvents(new PlayerListener(lifeManager), this);
        getCommand("arcane").setExecutor(new ArcaneCommand(lifeManager));
        getLogger().info("ArcaneLife Enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("ArcaneLife Disabled!");
    }

    private void setupTeams() {
        Scoreboard scoreboard = Bukkit.getScoreboardManager().getMainScoreboard();

        // Clean up existing teams first
        String[] teamNames = {"darkgreen", "green", "yellow", "red"};
        for (String name : teamNames) {
            Team existing = scoreboard.getTeam(name);
            if (existing != null) {
                existing.unregister();
            }
        }

        // Create fresh teams
        Team darkGreen = scoreboard.registerNewTeam("darkgreen");
        darkGreen.color(NamedTextColor.DARK_GREEN);
        Team green = scoreboard.registerNewTeam("green");
        green.color(NamedTextColor.GREEN);
        Team yellow = scoreboard.registerNewTeam("yellow");
        yellow.color(NamedTextColor.YELLOW);
        Team red = scoreboard.registerNewTeam("red");
        red.color(NamedTextColor.RED);
    }
}