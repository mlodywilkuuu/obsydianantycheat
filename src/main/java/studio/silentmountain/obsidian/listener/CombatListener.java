package studio.silentmountain.obsidian.listener;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import studio.silentmountain.obsidian.ObsidianAntiCheat;
import studio.silentmountain.obsidian.check.impl.KillAuraCheck;

public final class CombatListener implements Listener {
    private final ObsidianAntiCheat plugin;
    private final KillAuraCheck killAuraCheck;

    public CombatListener(ObsidianAntiCheat plugin, KillAuraCheck killAuraCheck) {
        this.plugin = plugin;
        this.killAuraCheck = killAuraCheck;
    }

    @EventHandler(ignoreCancelled = true)
    public void onEntityDamage(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player)) return;
        if (!(event.getEntity() instanceof Player)) return;
        killAuraCheck.handleAttack((Player) event.getDamager(), (Player) event.getEntity(),
                plugin.getServerTick());
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        killAuraCheck.clear(event.getPlayer());
        plugin.getViolationManager().clear(event.getPlayer().getUniqueId());
    }
}