package com.scratchernoobyt.randomdrop;

import org.bukkit.command.*;
import org.bukkit.ChatColor;

public class RandimDropCommand implements CommandExecutor {

    private final Main plugin;

    public RandimDropCommand(Main plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        plugin.toggleEnabled();
        sender.sendMessage(ChatColor.AQUA + "RandimDrop " + (plugin.isEnabledFeature() ? ChatColor.GREEN + "activado" : ChatColor.RED + "desactivado") + ChatColor.AQUA + "!");
        return true;
    }
    
}
