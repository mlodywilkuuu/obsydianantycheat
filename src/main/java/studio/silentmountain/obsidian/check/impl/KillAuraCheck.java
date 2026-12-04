package studio.silentmountain.obsidian.check.impl;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.UUID;
import org.bukkit.entity.Player;
import studio.silentmountain.obsidian.ObsidianAntiCheat;
import studio.silentmountain.obsidian.alert.AlertManager;
import studio.silentmountain.obsidian.check.Check;
import studio.silentmountain.obsidian.violation.ViolationManager;

/** Heuristic evidence for staff review, not definitive proof of cheating. */
public final class KillAuraCheck implements Check {
    private final ObsidianAntiCheat plugin;
    private final ViolationManager violations;
    private final AlertManager alerts;
    private final Map<UUID, HitWindow> windows = new HashMap<UUID, HitWindow>();

    public KillAuraCheck(ObsidianAntiCheat plugin, ViolationManager violations, AlertManager alerts) {
        this.plugin = plugin;
        this.violations = violations;
        this.alerts = alerts;
    }

    @Override public String getName() { return "KillAura"; }
    @Override public String getDescription() { return "Repeated multi-player hits within one server tick"; }
    @Override public boolean isEnabled() {
        return plugin.getConfig().getBoolean("checks.killaura.enabled", true);
    }

    public void handleAttack(Player attacker, Player target, long tick) {
        if (!isEnabled() || attacker == null || target == null || attacker.equals(target)) return;
        UUID id = attacker.getUniqueId();
        HitWindow window = windows.get(id);
        if (window == null) {
            window = new HitWindow(tick);
            windows.put(id, window);
        }
        if (window.tick != tick) {
            window.tick = tick;
            window.targets.clear();
        }
        window.targets.add(target.getUniqueId());
    }

    /** Evaluates completed tick windows from the main server thread. */
    public void tick(long currentTick) {
        for (Map.Entry<UUID, HitWindow> entry : windows.entrySet()) {
            HitWindow window = entry.getValue();
            if (window.tick >= currentTick || window.targets.isEmpty()) continue;
            Player attacker = plugin.getServer().getPlayer(entry.getKey());
            if (attacker != null && attacker.isOnline()) evaluate(attacker, window);
            window.targets.clear();
        }
    }

    private void evaluate(Player attacker, HitWindow window) {
        int targetLimit = Math.max(2, plugin.getConfig().getInt("checks.killaura.targets-per-tick", 3));
        if (window.targets.size() < targetLimit) return;

        long now = System.currentTimeMillis();
        long duration = Math.max(1, plugin.getConfig().getInt(
                "checks.killaura.confirmation-window-seconds", 10)) * 1000L;
        window.confirmations.add(now);
        while (!window.confirmations.isEmpty() && now - window.confirmations.peek() > duration) {
            window.confirmations.remove();
        }

        int required = Math.max(1, plugin.getConfig().getInt("checks.killaura.confirmations", 2));
        if (window.confirmations.size() >= required) {
            int vl = violations.addViolation(attacker.getUniqueId(), getName());
            alerts.send(attacker, getName(), vl);
            window.confirmations.clear();
        }
    }

    public void clear(Player player) { windows.remove(player.getUniqueId()); }

    private static final class HitWindow {
        private long tick;
        private final Set<UUID> targets = new HashSet<UUID>();
        private final Queue<Long> confirmations = new LinkedList<Long>();
        private HitWindow(long tick) { this.tick = tick; }
    }
}