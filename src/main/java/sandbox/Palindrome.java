package sandbox;

public class Palindrome {

    public static boolean isPalindrome(String inputString) {
        inputString = inputString.toLowerCase().replace(" ", "");
        for (int currentCharacterIndex = 0; currentCharacterIndex < inputString.length() / 2; currentCharacterIndex++) {
            if (inputString.charAt(currentCharacterIndex) != inputString.charAt(inputString.length() - 1 - currentCharacterIndex)) {
                return false;
            }
        }

        return true;

    }

}
