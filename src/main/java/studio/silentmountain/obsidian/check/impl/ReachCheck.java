package studio.silentmountain.obsidian.check.impl;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import studio.silentmountain.obsidian.ObsidianAntiCheat;
import studio.silentmountain.obsidian.alert.AlertManager;
import studio.silentmountain.obsidian.check.Check;
import studio.silentmountain.obsidian.violation.ViolationManager;

/**
 * Conservative Reach heuristic. Uses horizontal player-center distance and
 * repeated successful hits; it is evidence for staff review, not proof.
 */
public final class ReachCheck implements Check {
    private static final String NAME = "Reach";
    private final ObsidianAntiCheat plugin;
    private final ViolationManager violations;
    private final AlertManager alerts;
    private final Map<UUID, HitEvidence> evidence = new HashMap<UUID, HitEvidence>();

    public ReachCheck(ObsidianAntiCheat plugin, ViolationManager violations, AlertManager alerts) {
        this.plugin = plugin;
        this.violations = violations;
        this.alerts = alerts;
    }

    @Override public String getName() { return NAME; }
    @Override public String getDescription() { return "Repeated successful hits beyond the configured horizontal reach"; }
    @Override public boolean isEnabled() {
        return plugin.getConfig().getBoolean("checks.reach.enabled", true);
    }

    public void handleHit(Player attacker, Player target) {
        if (!isEnabled() || attacker == null || target == null || attacker.equals(target)) return;

        double maxDistance = Math.max(3.0D,
                plugin.getConfig().getDouble("checks.reach.max-distance", 3.6D));
        Location from = attacker.getLocation();
        Location to = target.getLocation();
        if (from.getWorld() == null || !from.getWorld().equals(to.getWorld())) return;

        double dx = from.getX() - to.getX();
        double dz = from.getZ() - to.getZ();
        // Subtract a conservative hitbox allowance to avoid flagging edge hits.
        double horizontalDistance = Math.sqrt(dx * dx + dz * dz) - 0.30D;
        long now = System.currentTimeMillis();
        long window = Math.max(1, plugin.getConfig().getInt(
                "checks.reach.evidence-window-seconds", 5)) * 1000L;
        HitEvidence state = evidence.get(attacker.getUniqueId());

        if (horizontalDistance <= maxDistance) {
            // A normal-range hit breaks the consecutive suspicious sequence.
            if (state != null) state.streak = 0;
            return;
        }

        if (state == null || now - state.lastSuspiciousHit > window) {
            state = new HitEvidence();
            evidence.put(attacker.getUniqueId(), state);
        }
        state.lastSuspiciousHit = now;
        state.streak++;

        int required = Math.max(2, plugin.getConfig().getInt("checks.reach.required-hits", 3));
        if (state.streak >= required) {
            int vl = violations.addViolation(attacker.getUniqueId(), NAME);
            alerts.send(attacker, NAME, vl);
            state.streak = 0;
        }
    }

    public void clear(Player player) {
        if (player != null) evidence.remove(player.getUniqueId());
    }

    private static final class HitEvidence {
        private long lastSuspiciousHit;
        private int streak;
    }
}