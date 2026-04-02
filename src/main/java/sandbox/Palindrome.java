package sandbox;

public class Palindrome {

    public static boolean isPalindrome(String inputString) {
        for (int currentCharacterIndex = 0; currentCharacterIndex < inputString.length(); currentCharacterIndex++) {
            inputString = inputString.toLowerCase().replace(" ", "");
            if (inputString.charAt(currentCharacterIndex) != inputString.charAt(inputString.length() - 1 - currentCharacterIndex)) {
                return false;
            }
        }

        return true;

    }

    public static boolean betterPalindromeTest(String inputString) {

        return true;
    }

}
