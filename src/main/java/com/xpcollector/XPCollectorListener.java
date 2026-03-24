package com.xpcollector;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class XPCollectorListener implements Listener {

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        Player dead = event.getEntity();
        Player killer = dead.getKiller();

        if (killer == null) return;

        int droppedExp = event.getDroppedExp();
        if (droppedExp <= 0) return;

        event.setDroppedExp(0);
        killer.giveExp(droppedExp);
    }
}
