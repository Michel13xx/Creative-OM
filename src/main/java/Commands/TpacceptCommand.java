package Commands;

import gg.dsh.om.creativeom.CreativeOM;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class TpacceptCommand implements CommandExecutor {
    public TpacceptCommand() {
    }

    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        Player p = (Player)sender;
        if (args.length == 0) {
            Player p2 = (Player) CreativeOM.tpa.get(p);
            p2.teleport(p.getLocation());
            p.sendMessage( CreativeOM.prefix + " Spieler §3" + p2.getName() + " §7wurde zu dir §3Teleportet!");
            p2.sendMessage( CreativeOM.prefix + " §7Du wurdest zu §3" + p.getName() + " §3Teleportet!");
        } else {
            p.sendMessage( CreativeOM.prefix + " Benutze /tpaccept");
        }

        return false;
    }
}