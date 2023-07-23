package Commands;


import gg.dsh.om.creativeom.CreativeOM;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class GamemodeCommand implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender s, Command cmd, String l, String[] args) {
        if (s instanceof Player) {
            Player p = (Player) s;
            if (p.hasPermission("Om.crea.gamemode")) {
                if (args.length == 0) {
                    p.sendMessage(CreativeOM.prefix + "§7  /gamemode 0 | 1 | 2 | 3  <Spieler>");
                } else if (args.length == 1) {

                    if (args[0].equalsIgnoreCase("0")) {
                        p.sendMessage(CreativeOM.prefix + PlaceholderAPI.setPlaceholders ( p , "§7 Du hast %sbplus_dpname%" ) + "§7 im den Gamemode§8: §3Survival");
                        p.setGameMode(GameMode.SURVIVAL);
                    } else if (args[0].equalsIgnoreCase("1")) {
                        if (p.hasPermission("Om.crea.gamemode.1")){
                        p.sendMessage(CreativeOM.prefix + PlaceholderAPI.setPlaceholders ( p , "§7 Du hast %sbplus_dpname%" ) + "§7 im den Gamemode§8: §3Creative");
                        p.setGameMode(GameMode.CREATIVE);}
                    } else if (args[0].equalsIgnoreCase("2")){
                        if (p.hasPermission("Om.crea.gamemode.2")){;
                        p.sendMessage(CreativeOM.prefix  + PlaceholderAPI.setPlaceholders ( p , "§7 Du hast %sbplus_dpname%" ) + "§7 im den Gamemode§8: §3Adventure");
                        p.setGameMode(GameMode.ADVENTURE);}
                    } else if (args[0].equalsIgnoreCase("3")){
                        if (p.hasPermission("Om.crea.gamemode.3")){;
                        p.sendMessage(CreativeOM.prefix  + PlaceholderAPI.setPlaceholders ( p , "§7 Du hast %sbplus_dpname%" ) + "§7 im den Gamemode§8: §3Spectator");
                        p.setGameMode(GameMode.SPECTATOR);}
                    } else {
                        p.sendMessage(CreativeOM.prefix + "§7  /gamemode 0 | 1 | 2 | 3");
                    }

                    if (p.hasPermission("Om.crea.gamemode.oder"));
                } else if (args.length == 2) {
                    Player t = Bukkit.getPlayer(args[1]);
                    if (t != null) {
                        if (args[0].equalsIgnoreCase("0")) {
                            p.sendMessage(CreativeOM.prefix + "§7 Du hast" + args[1] + "§7 Gamemode§c: §3Survival §7gegeben!");
                            t.sendMessage(CreativeOM.prefix + "§7 Du bist nun im Gamemode§8: §eSurvival");
                            t.setGameMode(GameMode.SURVIVAL);
                        } else if (args[0].equalsIgnoreCase("1")) {
                            p.sendMessage(CreativeOM.prefix + "§7 Du hast §e" + args[1] + "§7 Gamemode§c: §3Creative §7gegeben!");
                            t.sendMessage(CreativeOM.prefix + "§7 Du bist nun im Gamemode§e: §8Creative");
                            t.setGameMode(GameMode.CREATIVE);
                        } else if (args[0].equalsIgnoreCase("2")) {
                            p.sendMessage(CreativeOM.prefix + "§7 Du hast §e" + args[1] + "§7 Gamemode§c: §3Adventure §7gegeben!");
                            t.sendMessage(CreativeOM.prefix + "§7 Du bist nun im Gamemode§8: §eAdventure");
                            t.setGameMode(GameMode.ADVENTURE);
                        } else if (args[0].equalsIgnoreCase("3")) {
                            if (p.hasPermission("Om.crea.gamemode.oder.3"));
                            p.sendMessage(CreativeOM.prefix + "§7 Du hast §e" + args[1] + "§7 Gamemode§c: §eSpectator §7gegeben!");
                            t.sendMessage(CreativeOM.prefix + "§7 Du bist nun im Gamemode§8: §3Spectator");
                            t.setGameMode(GameMode.SPECTATOR);
                        } else {
                            p.sendMessage(CreativeOM.prefix + "§7  /gamemode 0 | 1 | 2 | 3");
                        }
                    } else {
                        p.sendMessage(CreativeOM.prefix + "§7 Der Spieler ist leider nicht Online!");
                    }
                } else {
                    p.sendMessage(CreativeOM.prefix + "§7  /gamemode 0 | 1 | 2 | 3 <Spieler>");
                }
            } else {
                p.sendMessage(CreativeOM.prefix + CreativeOM.noperm);
                Bukkit.getConsoleSender().sendMessage(PlaceholderAPI.setPlaceholders ( p , "%sbplus_dpname% " )  + CreativeOM.noperm);
            }
        }
        return false;
    }
}
