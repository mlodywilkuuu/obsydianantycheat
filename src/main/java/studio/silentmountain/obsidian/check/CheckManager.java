package studio.silentmountain.obsidian.check;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class CheckManager {

    private final List<Check> checks = new ArrayList<Check>();

    public void register(Check check) {
        if (check != null) {
            checks.add(check);
        }
    }

    public List<Check> getChecks() {
        return Collections.unmodifiableList(checks);
    }
}