package Commands;

import gg.dsh.om.creativeom.CreativeOM;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class CommandSpy implements CommandExecutor {
    public CommandSpy() {
    }

    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (sender instanceof Player) {
            Player p = (Player)sender;
            if (p.hasPermission("Om.crea.spy")) {
                if (CreativeOM.commandspyList.contains(p)) {
                    CreativeOM.commandspyList.remove(p);
                    p.sendMessage(CreativeOM.prefix + "Du siehst nun Keine Befehle mehr!");
                } else {
                    CreativeOM.commandspyList.add(p);
                    p.sendMessage(CreativeOM.prefix + "§3Du siehst nun alle Befehle von anderen im Chat!");
                }
            } else {
                p.sendMessage(CreativeOM.noperm);
            }
        }

        return false;
    }
}
