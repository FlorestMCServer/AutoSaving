package ru.florestdev.autoSaving;

import org.bukkit.Bukkit;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.plugin.java.JavaPlugin;

public final class AutoSaving extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("Created task!");
        getServer().getScheduler().runTaskTimer(this, this::save, 20L, 6000L);
    }

    public void save() {
        Bukkit.savePlayers(); // Сохраняет данные игроков
        for (org.bukkit.World world : Bukkit.getWorlds()) {
            world.save(); // Сохраняет миры
        }
        getLogger().info("Server data saved!");
    }

    @Override
    public void onDisable() {
        getLogger().info("Bye!");
    }
}