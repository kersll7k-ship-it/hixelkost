package me.hixel.plugin;

import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("Hixel Plugin Enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("Hixel Plugin Disabled!");
    }
}
