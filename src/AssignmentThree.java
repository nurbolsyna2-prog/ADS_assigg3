import java.util.Scanner;

public class AssignmentThree {

    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);

        System.out.print("Enter first word: ");
        String firstWord = inputScanner.nextLine();

        System.out.print("Enter second word: ");
        String secondWord = inputScanner.nextLine();

        boolean areAnagrams = checkIfStringsAreAnagrams(firstWord, secondWord);

        if (areAnagrams) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

    public static boolean checkIfStringsAreAnagrams(String firstWord, String secondWord) {
        // Step 1: normalize (lowercase)
        firstWord = firstWord.toLowerCase();
        secondWord = secondWord.toLowerCase();

        // Step 2: if lengths differ → not anagram
        if (firstWord.length() != secondWord.length()) {
            return false;
        }

        // Step 3: convert to char arrays
        char[] firstLetters = firstWord.toCharArray();
        char[] secondLetters = secondWord.toCharArray();

        // Step 4: sort both arrays manually
        sortCharactersAscending(firstLetters);
        sortCharactersAscending(secondLetters);

        // Step 5: compare arrays
        for (int index = 0; index < firstLetters.length; index++) {
            if (firstLetters[index] != secondLetters[index]) {
                return false;
            }
        }

        return true;
    }

    public static void sortCharactersAscending(char[] letters) {
        int arrayLength = letters.length;

        for (int i = 0; i < arrayLength - 1; i++) {
            for (int j = 0; j < arrayLength - i - 1; j++) {
                if (letters[j] > letters[j + 1]) {
                    char temporaryCharacter = letters[j];
                    letters[j] = letters[j + 1];
                    letters[j + 1] = temporaryCharacter;
                }
            }
        }
    }
}