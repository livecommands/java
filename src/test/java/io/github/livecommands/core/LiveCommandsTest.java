package io.github.livecommands.core;

import io.github.livecommands.core.LiveCommands;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for LiveCommands placeholder
 */
public class LiveCommandsTest {

    @Test
    public void testWelcomeMessage() {
        String message = LiveCommands.welcome();
        assertTrue(message.contains(LiveCommands.VERSION),
                    "Welcome message should contain version");
        assertTrue(message.contains(LiveCommands.SPECIFICATION_URL),
                    "Welcome message should contain specification URL");
    }

    @Test
    public void testVersionConstant() {
        assertEquals("0.1.0", LiveCommands.VERSION);
    }
}

