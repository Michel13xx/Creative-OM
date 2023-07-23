package Commands;


import de.dyroxplays.scoreboardplus.Main;
import gg.dsh.om.creativeom.CreativeOM;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class Weather implements CommandExecutor {
    public Weather() {
    }

    public boolean onCommand(CommandSender sender, Command cmd, String label, String[] args) {
        Player p = (Player)sender;
        if (p.hasPermission("Om.system.weather")) {
            if (args.length == 1) {
                if (args[0].equalsIgnoreCase("sun")) {
                    p.getWorld().setStorm(false);
                    p.getWorld().setThundering(false);
                    p.sendMessage(CreativeOM.prefix + "§7Das Wetter ist jetzt sonnig");
                } else if (args[0].equalsIgnoreCase("rain")) {
                    p.getWorld().setStorm(true);
                    p.getWorld().setThundering(false);
                    p.sendMessage(CreativeOM.prefix  + "§7Das Wetter ist jetzt regnerisch");
                } else {
                    p.sendMessage(CreativeOM.prefix + "§7Bitte benutze /weather <sun/rain>");
                }
            } else {
                p.sendMessage(CreativeOM.prefix +  "§7Bitte benutze /weather <sun/rain>");
            }
        } else {
            p.sendMessage(CreativeOM.prefix + CreativeOM.noperm);
            Bukkit.getConsoleSender().sendMessage(PlaceholderAPI.setPlaceholders ( p , "%sbplus_dpname% " )  + CreativeOM.noperm);
        }

        return true;
    }
}
