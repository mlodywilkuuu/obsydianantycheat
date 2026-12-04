package studio.silentmountain.obsidian.violation;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Thread-safe violation level storage.
 * This class records evidence only; it does not punish players.
 */
public final class ViolationManager {

    private final Map<UUID, Map<String, Integer>> violations =
            new ConcurrentHashMap<UUID, Map<String, Integer>>();

    public int addViolation(UUID playerId, String checkName) {
        Map<String, Integer> playerViolations = violations.get(playerId);
        if (playerViolations == null) {
            Map<String, Integer> fresh = new ConcurrentHashMap<String, Integer>();
            Map<String, Integer> previous = violations.putIfAbsent(playerId, fresh);
            playerViolations = previous == null ? fresh : previous;
        }

        Integer current = playerViolations.get(checkName);
        int next = (current == null ? 0 : current) + 1;
        playerViolations.put(checkName, next);
        return next;
    }

    public int getViolations(UUID playerId, String checkName) {
        Map<String, Integer> playerViolations = violations.get(playerId);
        if (playerViolations == null) {
            return 0;
        }
        Integer value = playerViolations.get(checkName);
        return value == null ? 0 : value;
    }

    public void clear(UUID playerId) {
        violations.remove(playerId);
    }
}