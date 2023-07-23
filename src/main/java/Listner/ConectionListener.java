package Listner;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;

public class ConectionListener implements Listener {


    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Bukkit.getConsoleSender().sendMessage(event.getPlayer().getDisplayName() + " Hat denn  Server Betreden");

        //event.setJoinMessage(event.getPlayer().getDisplayName() + "Hat denn server betreden");
        event.setJoinMessage(null);
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        Bukkit.getConsoleSender().sendMessage(event.getPlayer().getDisplayName() + " Hat denn  Server Verlassen");

        event.setQuitMessage(null);
        //Bukkit.broadcastMessage(event.getPlayer().getDisplayName() + "§2Hat denn server Verlasen");

    }

}