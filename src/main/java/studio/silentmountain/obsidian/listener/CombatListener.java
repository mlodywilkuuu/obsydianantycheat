package studio.silentmountain.obsidian.listener;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import studio.silentmountain.obsidian.ObsidianAntiCheat;
import studio.silentmountain.obsidian.check.impl.KillAuraCheck;
import studio.silentmountain.obsidian.check.impl.ReachCheck;

public final class CombatListener implements Listener {
    private final ObsidianAntiCheat plugin;
    private final KillAuraCheck killAuraCheck;
    private final ReachCheck reachCheck;

    public CombatListener(ObsidianAntiCheat plugin, KillAuraCheck killAuraCheck, ReachCheck reachCheck) {
        this.plugin = plugin;
        this.killAuraCheck = killAuraCheck;
        this.reachCheck = reachCheck;
    }

    @EventHandler(ignoreCancelled = true)
    public void onEntityDamage(EntityDamageByEntityEvent event) {
        if (!(event.getDamager() instanceof Player)) return;
        if (!(event.getEntity() instanceof Player)) return;
        Player attacker = (Player) event.getDamager();
        Player target = (Player) event.getEntity();
        killAuraCheck.handleAttack(attacker, target, plugin.getServerTick());
        reachCheck.handleHit(attacker, target);
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        killAuraCheck.clear(event.getPlayer());
        reachCheck.clear(event.getPlayer());
        plugin.getViolationManager().clear(event.getPlayer().getUniqueId());
    }
}