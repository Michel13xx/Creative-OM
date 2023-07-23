package Listner;


import java.util.Iterator;

import gg.dsh.om.creativeom.CreativeOM;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;

public class CommandSpyListener implements Listener {
    public CommandSpyListener() {
    }

    @EventHandler
    public void onCommand(PlayerCommandPreprocessEvent event) {
        Iterator var2 = CreativeOM.commandspyList.iterator();

        while(var2.hasNext()) {
            Player player = (Player)var2.next();
            player.sendMessage(CreativeOM.prefix + "§7 " + event.getPlayer().getName() + " §c> §7" + event.getMessage());
        }

    }
}
