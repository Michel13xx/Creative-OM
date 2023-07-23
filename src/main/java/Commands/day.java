package Commands;

import de.dyroxplays.scoreboardplus.Main;
import gg.dsh.om.creativeom.CreativeOM;
import me.clip.placeholderapi.PlaceholderAPI;
import me.clip.placeholderapi.PlaceholderAPIPlugin;
import me.clip.placeholderapi.PlaceholderHook;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class day implements CommandExecutor {
    @Override
    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        if (sender instanceof Player) {
            Player p = (Player)sender;
            if (!p.hasPermission("Om.system.day") && !p.hasPermission("Om.system.system.*")) {
                p.sendMessage(CreativeOM.prefix + CreativeOM.noperm);
                Bukkit.getConsoleSender().sendMessage(PlaceholderAPI.setPlaceholders ( p , "%sbplus_dpname% " )  + CreativeOM.noperm);
            } else {
                p.getWorld().setTime(0L);
                p.sendMessage(CreativeOM.prefix + "§7Du hast die Zeit auf §eTag §7gestellt.");
            }
        } else {
            sender.sendMessage(CreativeOM.noPlayer);
        }

        return false;
    }
}
