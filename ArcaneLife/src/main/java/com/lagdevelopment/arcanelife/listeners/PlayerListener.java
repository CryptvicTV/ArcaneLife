package com.lagdevelopment.arcanelife.listeners;



import com.lagdevelopment.arcanelife.data.LifeData;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import com.lagdevelopment.arcanelife.managers.LifeManager;

    public class PlayerListener implements Listener {


        private LifeManager lifeManager;

        public PlayerListener(LifeManager lifeManager) {
            this.lifeManager = lifeManager;
        }

        @EventHandler
        public void onPlayerDeath(PlayerDeathEvent event) {
            Player player = event.getEntity();
            LifeData lifeData = lifeManager.getLifeData(player.getUniqueId());
            if (lifeData == null) return;
            lifeData.setLives(lifeData.getLives() - 1);
            lifeData.setDeaths(lifeData.getDeaths() + 1);
            if (lifeData.getLives() == 0) {
                player.setGameMode(GameMode.SPECTATOR);
            }

        }
    }



