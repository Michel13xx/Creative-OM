package gg.dsh.om.creativeom;

import Commands.*;
import Listner.ConectionListener;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreativeOM extends JavaPlugin {

    public static String prefix = "§8[§bO §7 & §b M§8]§7";
    public static String noperm = "§cJa Klar,als ob du das könntest 0,o";
    public static String noPlayer = "§7 Der Spieler ist leider nicht Online!";
    public static HashMap<Player, Player> tpa = new HashMap();
    public static final List<Player> commandspyList = new ArrayList();

    @Override
    public void onEnable() {
        if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {

        }
        Bukkit.getConsoleSender().sendMessage(CreativeOM.prefix + "");
        System.out.println(" §2Dieses tolle Plugin wurde jetzt gestartet! ");
        Bukkit.getConsoleSender().sendMessage(CreativeOM.prefix + "§aDas Plugin wurde erfolgreich gestartet!");
        Bukkit.getConsoleSender().sendMessage(CreativeOM.prefix + "§1Build by Michel");
        Bukkit.getConsoleSender().sendMessage(CreativeOM.prefix + "");
        // Plugin startup logic
        getServer().getPluginManager().registerEvents(new ConectionListener(), this);
        this.getCommand("gamemode").setExecutor(new GamemodeCommand());
        getCommand("color").setExecutor(new Color());
        this.getCommand("spawn").setExecutor(new Spawn());
        this.getCommand("setspawn").setExecutor(new setspawn());
        this.getCommand("weather").setExecutor(new Weather());
        this.getCommand("warp").setExecutor(new Warp());
        this.getCommand("gm").setExecutor(new GamemodeCommand());
        getCommand("day").setExecutor(new day());
        getCommand("Tag").setExecutor(new day());
        getCommand("Kopf").setExecutor(new Kopf());
        getCommand("TP").setExecutor(new TP());
        getCommand("Tphere").setExecutor(new Tphere());
        this.getCommand("tpa").setExecutor(new TpaCommand());
        this.getCommand("tpaccept").setExecutor(new TpacceptCommand());
        this.getCommand("commandspy").setExecutor(new CommandSpy());




    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
        Bukkit.getConsoleSender().sendMessage(CreativeOM.prefix + "§aDas Plugin wurde erfolgreich gestop!");
        Bukkit.getConsoleSender().sendMessage(CreativeOM.prefix + "§1Build by Michel");
    }
}
