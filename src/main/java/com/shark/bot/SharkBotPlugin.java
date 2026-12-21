package com.shark.bot;

import org.bukkit.plugin.java.JavaPlugin;

public class SharkBotPlugin extends JavaPlugin {

    private static SharkBotPlugin instance;

    @Override
    public void onEnable() {
        instance = this;
        if (getCommand("bot") != null) {
            getCommand("bot").setExecutor(new BotCommand());
        }
        getLogger().info("SharkBotV2 aktif! Ketik /Bot untuk buka menu.");
    }

    @Override
    public void onDisable() {
        BotManager.removeBot();
        getLogger().info("SharkBotV2 dimatikan.");
    }

    public static SharkBotPlugin getInstance() {
        return instance;
    }
}
