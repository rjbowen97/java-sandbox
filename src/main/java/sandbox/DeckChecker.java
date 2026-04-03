package sandbox;

import java.util.HashMap;
import java.util.Set;

public class DeckChecker {

    public static boolean isValidDeck(String rawDeckInput) {

        Set<String> basicLandNames = Set.of("Plains", "Island", "Swamp", "Mountain", "Forest");

        String[] decklistAsArray = rawDeckInput.split("(?<=\"),\\s*(?=\\d)");

        HashMap<String, Integer> cardNameToCountMap = new HashMap<>();

        for (String currentDecklistEntry : decklistAsArray) {
            String[] currentDecklistEntryCountAndCardName = currentDecklistEntry.split(" ", 2);

            String currentCardName = currentDecklistEntryCountAndCardName[1].replace("\"", "");
            int currentCardCount = Integer.parseInt(currentDecklistEntryCountAndCardName[0]);

            cardNameToCountMap.merge(currentCardName, currentCardCount, Integer::sum);
        }

        if (cardNameToCountMap.values().stream().mapToInt(Integer::intValue).sum() != 100) {
            return false;
        }

        for (String currentCardName : cardNameToCountMap.keySet()) {
            if (!basicLandNames.contains(currentCardName)) {
                int currentCardCount = cardNameToCountMap.get(currentCardName);
                if (currentCardCount > 1) {
                    return false;
                }
            }
        }

        return true;

    }

}
