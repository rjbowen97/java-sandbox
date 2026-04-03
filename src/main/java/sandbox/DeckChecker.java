package sandbox;

import java.util.Arrays;
import java.util.HashMap;

public class DeckChecker {

    public static boolean isValidDeck(String rawDeckInput) {

        String[] decklistAsArray = rawDeckInput.split("(?<=\"),\\s*(?=\\d)");

        System.out.println("decklistAsArray=" + Arrays.toString(decklistAsArray));

        for (String currentDecklistItem : decklistAsArray) {
            System.out.println("currentDecklistItem=" + currentDecklistItem);
        }

        HashMap<String, Integer> cardNameToCountMap = new HashMap<>();

        for (String currentDecklistEntry : decklistAsArray) {
            String[] currentDecklistEntryCountAndCardName = currentDecklistEntry.split(" ", 2);
            System.out.println("currentDecklistEntryCountAndCardName=" + Arrays.toString(currentDecklistEntryCountAndCardName));

            cardNameToCountMap.put(currentDecklistEntryCountAndCardName[1], Integer.parseInt(currentDecklistEntryCountAndCardName[0]));
        }

        System.out.println("cardNameToCountMap=" + cardNameToCountMap);

        return true;

    }

}
