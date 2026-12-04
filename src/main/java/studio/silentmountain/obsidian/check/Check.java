package studio.silentmountain.obsidian.check;

/**
 * Base contract for all OBSIDIAN detection checks.
 * Checks must be conservative and validated before being enabled by default.
 */
public interface Check {

    String getName();

    String getDescription();

    boolean isEnabled();
}