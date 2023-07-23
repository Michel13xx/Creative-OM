package Commands;


import de.dyroxplays.scoreboardplus.Main;
import gg.dsh.om.creativeom.CreativeOM;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Color implements CommandExecutor {


    public Color() {
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (sender instanceof Player) {
            Player p = (Player)sender;
            if (!p.hasPermission("Om.system.Color") && !p.hasPermission("Om.system.*")) {
                p.sendMessage(CreativeOM.prefix + CreativeOM.noperm);
                Bukkit.getConsoleSender().sendMessage(PlaceholderAPI.setPlaceholders ( p , "%sbplus_dpname% " )  + CreativeOM.noperm);
            } else {
                p.sendMessage(CreativeOM.prefix + "");
                p.sendMessage("§c===============================");
                p.sendMessage("§f §1&1             §d&d");
                p.sendMessage("§f §2&2             §f&f");
                p.sendMessage("§f §3&3             §l&l");
                p.sendMessage("§f §4&4             §n&n");
                p.sendMessage("§f §5&5             §r&r Rest");
                p.sendMessage("§f §6&6             §k&k §r&k");
                p.sendMessage("§f §7&7             §m&m");
                p.sendMessage("§f §8&8             §o&o");
                p.sendMessage("§f §9&9");
                p.sendMessage("§f §b&b             ");
                p.sendMessage("§c===============================");
                p.sendMessage(CreativeOM.prefix);
            }
        } else {
            sender.sendMessage(CreativeOM.noPlayer);
        }

        return false;
    }
}
