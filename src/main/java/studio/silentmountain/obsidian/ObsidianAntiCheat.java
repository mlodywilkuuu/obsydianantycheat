package studio.silentmountain.obsidian;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;

public final class ObsidianAntiCheat extends JavaPlugin {

    private static ObsidianAntiCheat instance;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();

        if (getCommand("obsidian") != null) {
            getCommand("obsidian").setExecutor(this);
        }

        getLogger().info("OBSIDIAN enabled. Created by Silent Mountain.");
        getLogger().info("Detection checks are not enabled yet; no players will be punished.");
    }

    @Override
    public void onDisable() {
        getLogger().info("OBSIDIAN disabled.");
        instance = null;
    }

    public static ObsidianAntiCheat getInstance() {
        return instance;
    }

    public String color(String message) {
        return ChatColor.translateAlternateColorCodes('&', message);
    }

    public String getPrefix() {
        return color(getConfig().getString("settings.prefix", "&8[&5OBSIDIAN&8] &7"));
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0 || args[0].equalsIgnoreCase("help")) {
            sender.sendMessage(getPrefix() + color("&fOBSIDIAN &7- Minecraft AntiCheat"));
            sender.sendMessage(color("&5/obsidian status &8- &7Show plugin status"));
            sender.sendMessage(color("&5/obsidian reload &8- &7Reload configuration"));
            return true;
        }

        if (args[0].equalsIgnoreCase("status")) {
            sender.sendMessage(getPrefix() + color("&7Version: &f" + getDescription().getVersion()));
            sender.sendMessage(getPrefix() + color("&7Developer: &fSilent Mountain"));
            sender.sendMessage(getPrefix() + color("&7Detection checks: &cnot active yet"));
            return true;
        }

        if (args[0].equalsIgnoreCase("reload")) {
            if (!sender.hasPermission("obsidian.admin")) {
                sender.sendMessage(getPrefix() + color("&cYou do not have permission."));
                return true;
            }

            reloadConfig();
            sender.sendMessage(getPrefix() + color("&aConfiguration reloaded."));
            return true;
        }

        sender.sendMessage(getPrefix() + color("&cUnknown subcommand. Use /obsidian help."));
        return true;
    }
}