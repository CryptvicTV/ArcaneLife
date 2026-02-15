package com.lagdevelopment.arcanelife.managers;

import com.lagdevelopment.arcanelife.data.LifeData;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scoreboard.Scoreboard;
import org.bukkit.scoreboard.Team;

import java.util.HashMap;
import java.util.UUID;

public class LifeManager {
    private HashMap<UUID, LifeData> playerLives;
    public LifeManager() {
        playerLives = new HashMap<>();

    }
    public void addPlayer(UUID uuid) {
        playerLives.put(uuid, new LifeData(uuid));
    }
    public void removePlayer(UUID uuid) {
        playerLives.remove(uuid);
    }
    public LifeData getLifeData(UUID uuid) {
        return playerLives.get(uuid);
    }
    public void updatePlayerTeam(Player player) {
        Scoreboard scoreboard = Bukkit.getScoreboardManager().getMainScoreboard();
        LifeData lifeData = getLifeData(player.getUniqueId());
        if (lifeData == null) return;
        int lives = lifeData.getLives();

        switch (lives) {
            case 5:
            case 4:
                Team darkGreen = scoreboard.getTeam("darkgreen");
                if (darkGreen != null) darkGreen.addPlayer(player);
                break;
            case 3:
                Team green = scoreboard.getTeam("green");
                if (green != null) green.addPlayer(player);
                break;
            case 2:
                Team yellow = scoreboard.getTeam("yellow");
                if (yellow != null) yellow.addPlayer(player);
                break;
            case 1:
                Team red = scoreboard.getTeam("red");
                if (red != null) red.addPlayer(player);
                break;
        }
    }

    }
