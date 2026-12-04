package studio.silentmountain.obsidian.alert;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import studio.silentmountain.obsidian.ObsidianAntiCheat;

public final class AlertManager {
    private final ObsidianAntiCheat plugin;
    private final Set<UUID> optedOut = ConcurrentHashMap.newKeySet();

    public AlertManager(ObsidianAntiCheat plugin) { this.plugin = plugin; }

    public boolean toggle(Player player) {
        if (optedOut.remove(player.getUniqueId())) return true;
        optedOut.add(player.getUniqueId());
        return false;
    }

    public void send(Player suspect, String checkName, int violationLevel) {
        if (!plugin.getConfig().getBoolean("alerts.enabled", true)) return;
        String permission = plugin.getConfig().getString("alerts.permission", "obsidian.alerts");
        String format = plugin.getConfig().getString("alerts.format",
                "&8[&5OBSIDIAN&8] &d%player% &7may be using &c%check% &8(&fVL %vl%&8)");
        String message = plugin.color(format.replace("%player%", suspect.getName())
                .replace("%check%", checkName).replace("%vl%", String.valueOf(violationLevel)));
        for (Player online : Bukkit.getOnlinePlayers()) {
            if (online.hasPermission(permission) && !optedOut.contains(online.getUniqueId())) {
                online.sendMessage(message);
            }
        }
        plugin.getLogger().info("[ALERT] " + suspect.getName() + " | " + checkName + " | VL " + violationLevel);
    }
}