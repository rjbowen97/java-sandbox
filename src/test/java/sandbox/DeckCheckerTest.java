package sandbox;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("DeckChecker")
class DeckCheckerTest {

    private static String formatDeckEntry(int count, String cardName) {
        return count + " \"" + cardName + "\"";
    }

    @Test
    @DisplayName("valid deck: 99 Plains and 1 Sol Ring")
    void isValidDeck_shouldReturnTrue_whenNinetyNinePlainsAndOneSolRing() {
        String deck = formatDeckEntry(99, "Plains") + ", " + formatDeckEntry(1, "Sol Ring");

        assertTrue(DeckChecker.isValidDeck(deck));
    }

    @Test
    @DisplayName("valid deck: 50 Island and 50 Mountain")
    void isValidDeck_shouldReturnTrue_whenFiftyIslandAndFiftyMountain() {
        String deck = formatDeckEntry(50, "Island") + ", " + formatDeckEntry(50, "Mountain");

        assertTrue(DeckChecker.isValidDeck(deck));
    }

    @Test
    @DisplayName("invalid deck: duplicate non-basic card")
    void isValidDeck_shouldReturnFalse_whenDuplicateNonBasicCardExists() {
        String deck = formatDeckEntry(98, "Forest") + ", "
                + formatDeckEntry(2, "Llanowar Elves");

        assertFalse(DeckChecker.isValidDeck(deck));
    }

    @Test
    @DisplayName("invalid deck: wrong size")
    void isValidDeck_shouldReturnFalse_whenSizeIsNot100() {
        String deck = formatDeckEntry(60, "Swamp") + ", " + formatDeckEntry(1, "Dark Ritual");

        assertFalse(DeckChecker.isValidDeck(deck));
    }
}

