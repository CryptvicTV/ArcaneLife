package com.lagdevelopment.arcanelife.data;

import java.util.UUID;

public class LifeData {

    private UUID playerUuid;
    private int lives;
    private int deaths;

    public LifeData(UUID playerUuid) {
        this.playerUuid = playerUuid;
        this.lives = 5;
        this.deaths = 0;
}

    public UUID getPlayerUuid() {
        return playerUuid;
    }
    public int getLives() {
        return lives;
    }
    public int getDeaths() {
        return deaths;
    }
    public void setLives(int lives) {
        this.lives = lives;
                
    }
    public void setDeaths(int deaths) {
        this.deaths = deaths;

    }

}