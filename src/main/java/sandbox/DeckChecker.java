package sandbox;

import java.util.HashMap;

public class DeckChecker {

    public static boolean isValidDeck(String rawDeckInput) {

        String[] decklistAsArray = rawDeckInput.split("(?<=\"),\\s*(?=\\d)");

        HashMap<String, Integer> cardNameToCountMap = new HashMap<>();

        for (String currentDecklistEntry : decklistAsArray) {
            String[] currentDecklistEntryCountAndCardName = currentDecklistEntry.split(" ", 2);

            cardNameToCountMap.put(currentDecklistEntryCountAndCardName[1], Integer.parseInt(currentDecklistEntryCountAndCardName[0]));
        }

        if (cardNameToCountMap.values().stream().mapToInt(Integer::intValue).sum() != 100) {
            return false;
        }

        return true;

    }

}
