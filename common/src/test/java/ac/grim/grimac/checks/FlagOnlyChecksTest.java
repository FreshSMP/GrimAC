package ac.grim.grimac.checks;

import ac.grim.grimac.api.config.ConfigManager;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * A config written before the setting existed has to get the default list, and one that has it is what counts.
 *
 * @author Jake Lucas - 23/12/2026
 */
class FlagOnlyChecksTest {

    @Test
    void fallsBackToTheDefaultList() {
        ConfigManager config = mock(ConfigManager.class);
        when(config.getStringListElse(anyString(), any())).thenAnswer(call -> call.getArgument(1));

        assertTrue(FlagOnlyChecks.contains(config, "PacketOrderJ"));
        assertTrue(FlagOnlyChecks.contains(config, "MultiActionsF"));
        assertFalse(FlagOnlyChecks.contains(config, "Reach"));
    }

    @Test
    void anEmptyListBlocksAgain() {
        ConfigManager config = mock(ConfigManager.class);
        when(config.getStringListElse(anyString(), any())).thenReturn(List.of());

        assertFalse(FlagOnlyChecks.contains(config, "PacketOrderJ"));
    }
}
