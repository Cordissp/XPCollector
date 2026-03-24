package com.xpcollector;

import org.bukkit.plugin.java.JavaPlugin;

public class XPCollector extends JavaPlugin {

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(new XPCollectorListener(), this);
    }

    @Override
    public void onDisable() {}
}
