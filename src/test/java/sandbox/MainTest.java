package sandbox;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Main")
class MainTest {

    @Test
    @DisplayName("buildGreeting returns default message with no args")
    void buildGreeting_shouldReturnDefaultMessage_whenNoArgumentsAreProvided() {
        String greeting = Main.buildGreeting(new String[0]);

        assertEquals("Hello from java-sandbox.", greeting);
    }

    @Test
    @DisplayName("buildGreeting joins provided arguments")
    void buildGreeting_shouldJoinArguments_whenArgumentsAreProvided() {
        String greeting = Main.buildGreeting(new String[]{"VS", "Code"});

        assertEquals("Hello, VS Code.", greeting);
    }
}