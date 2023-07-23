package Commands;

import gg.dsh.om.creativeom.CreativeOM;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class TpaCommand implements CommandExecutor {
    public TpaCommand() {
    }

    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        Player p = (Player)sender;
        if (args.length == 1) {
            try {
                Player p2 = Bukkit.getPlayer(args[0]);
                CreativeOM.tpa.put(p2, p);
                p2.sendMessage(CreativeOM.prefix + "§3" + p.getName() + " §7hat dir eine Tpa anfrage gesendet!");
                p2.sendMessage(CreativeOM.prefix + "§7 Nehme die mit /tpaccept an");
                p.sendMessage(CreativeOM.prefix + "§7Tpa Anfrage an §3" + p2.getName() + " §7Gesendet!");
            } catch (Exception var7) {
                p.sendMessage(CreativeOM.prefix + " Spieler nicht Online!");
            }
        } else {
            p.sendMessage(CreativeOM.prefix + " Benutze §7/Tpa (Spieler)");
        }

        return false;
    }
}
