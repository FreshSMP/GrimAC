package ac.grim.grimac.checks;

import ac.grim.grimac.api.config.ConfigManager;
import lombok.experimental.UtilityClass;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * The checks that flag a player without taking the action away or setting them back. By default these are the ones
 * that common crystal and use-key mods trip on ordinary clicks: such a mod clicks at the start of a tick, or hits a
 * crystal and places on the block behind it in one tick, so blocking would eat hits, placements and offhand totems.
 * Overridden by {@code flag-only-checks} in the config.
 *
 * @author Jake Lucas - 23/12/2026
 */
@UtilityClass
public class FlagOnlyChecks {

    private static final String KEY = "flag-only-checks";
    private static final List<String> DEFAULT =
            List.of("PacketOrderE", "PacketOrderG", "PacketOrderI", "PacketOrderJ", "MultiActionsF");

    public static boolean contains(@NotNull ConfigManager configuration, @NotNull String check) {
        return configuration.getStringListElse(KEY, DEFAULT).contains(check);
    }
}
