package studio.silentmountain.obsidian;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;
import studio.silentmountain.obsidian.alert.AlertManager;
import studio.silentmountain.obsidian.check.CheckManager;
import studio.silentmountain.obsidian.check.impl.KillAuraCheck;
import studio.silentmountain.obsidian.check.impl.ReachCheck;
import studio.silentmountain.obsidian.listener.CombatListener;
import studio.silentmountain.obsidian.violation.ViolationManager;

public final class ObsidianAntiCheat extends JavaPlugin {
    private static ObsidianAntiCheat instance;
    private CheckManager checkManager;
    private ViolationManager violationManager;
    private AlertManager alertManager;
    private KillAuraCheck killAuraCheck;
    private ReachCheck reachCheck;
    private long serverTick;
    private BukkitTask tickTask;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();
        violationManager = new ViolationManager();
        alertManager = new AlertManager(this);
        checkManager = new CheckManager();
        killAuraCheck = new KillAuraCheck(this, violationManager, alertManager);
        reachCheck = new ReachCheck(this, violationManager, alertManager);
        checkManager.register(killAuraCheck);
        checkManager.register(reachCheck);
        getServer().getPluginManager().registerEvents(
                new CombatListener(this, killAuraCheck, reachCheck), this);
        tickTask = getServer().getScheduler().runTaskTimer(this, new Runnable() {
            @Override public void run() {
                serverTick++;
                killAuraCheck.tick(serverTick);
            }
        }, 1L, 1L);
        if (getCommand("obsidian") != null) getCommand("obsidian").setExecutor(this);
        getLogger().info("OBSIDIAN 1.0.0 enabled. Created by Silent Mountain.");
        getLogger().info("KillAura and Reach heuristics active in alert-only mode. No automatic punishments.");
    }

    @Override
    public void onDisable() {
        if (tickTask != null) tickTask.cancel();
        getLogger().info("OBSIDIAN disabled.");
        instance = null;
    }

    public static ObsidianAntiCheat getInstance() { return instance; }
    public long getServerTick() { return serverTick; }
    public CheckManager getCheckManager() { return checkManager; }
    public ViolationManager getViolationManager() { return violationManager; }
    public AlertManager getAlertManager() { return alertManager; }
    public String color(String message) { return ChatColor.translateAlternateColorCodes('&', message); }
    public String getPrefix() { return color(getConfig().getString("settings.prefix", "&8[&5OBSIDIAN&8] &7")); }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length == 0 || args[0].equalsIgnoreCase("help")) {
            sender.sendMessage(getPrefix() + color("&fOBSIDIAN &7- Minecraft AntiCheat &8| &f1.0.0"));
            sender.sendMessage(color("&5/obsidian status &8- &7Show plugin status"));
            sender.sendMessage(color("&5/obsidian alerts &8- &7Toggle your detection alerts"));
            sender.sendMessage(color("&5/obsidian reload &8- &7Reload configuration"));
            return true;
        }
        if (args[0].equalsIgnoreCase("status")) {
            sender.sendMessage(getPrefix() + color("&7Version: &f" + getDescription().getVersion()));
            sender.sendMessage(getPrefix() + color("&7Developer: &fSilent Mountain"));
            sender.sendMessage(getPrefix() + color("&7Registered checks: &f" + checkManager.getChecks().size()));
            sender.sendMessage(getPrefix() + color("&7KillAura: " + (killAuraCheck.isEnabled() ? "&aenabled" : "&cdisabled")));
            sender.sendMessage(getPrefix() + color("&7Reach: " + (reachCheck.isEnabled() ? "&aenabled" : "&cdisabled")));
            sender.sendMessage(getPrefix() + color("&7Punishments: &cdisabled"));
            return true;
        }
        if (args[0].equalsIgnoreCase("alerts")) {
            if (!(sender instanceof Player)) {
                sender.sendMessage(getPrefix() + color("&cThis command can only be used by a player."));
                return true;
            }
            if (!sender.hasPermission(getConfig().getString("alerts.permission", "obsidian.alerts"))) {
                sender.sendMessage(getPrefix() + color("&cYou do not have permission."));
                return true;
            }
            boolean enabled = alertManager.toggle((Player) sender);
            sender.sendMessage(getPrefix() + color(enabled ? "&aAlerts enabled." : "&cAlerts disabled."));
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