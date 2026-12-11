//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        //1
        System.out.println("\n=== Zadanie 1 ===");
        String[] sampleWords = {"Jabłko", "Banan", "Cytryna", "Daktyl", "Figa", "Gruszka", "Kiwi"};
        printEveryThirdElement(sampleWords);

        //2
        System.out.println("\n=== Zadanie 2 ===");
        int[] sampleNumbers = {14, -3, 27, 0, -15, 8};
        int minNumber = findMinNumber(sampleNumbers);
        System.out.println("Najmniejsza liczba w tablicy: " + minNumber);

        //3
        System.out.println("\n=== Zadanie 3 ===");
        String wordToCount = "Abrakadabra";
        int firstCharOccurrences = countFirstCharacterOccurrences(wordToCount);
        System.out.println("Pierwszy znak w słowie \"" + wordToCount + "\" występuje: " + firstCharOccurrences + " razy.");

        //4
        System.out.println("\n=== Zadanie 4 ===");
        String phrase1 = "Kamil Ślimak";
        String phrase2 = "Programowanie";
        System.out.println("Czy \"" + phrase1 + "\" to palindrom? " + isPalindrome(phrase1));
        System.out.println("Czy \"" + phrase2 + "\" to palindrom? " + isPalindrome(phrase2));

        //5
        System.out.println("\n=== Zadanie 5 ===");
        generateAndPrintReversedArray();
    }

    //1
    public static void printEveryThirdElement(String[] words) {
        if (words == null || words.length == 0) {
            System.out.println("Tablica jest pusta.");
            return;
        }
        for (int i = 2; i < words.length; i += 3) {
            System.out.println(words[i]);
        }
    }

    //2
    public static int findMinNumber(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            throw new IllegalArgumentException("Tablica nie może być pusta.");
        }
        int minValue = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < minValue) {
                minValue = numbers[i];
            }
        }
        return minValue;
    }

    //3
    public static int countFirstCharacterOccurrences(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }
        char firstChar = text.charAt(0);
        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == firstChar) {
                count++;
            }
        }
        return count;
    }

    //4
    public static boolean isPalindrome(String text) {
        if (text == null) {
            return false;
        }

        String cleanedText = text.replaceAll("\\s+", "").toLowerCase();
        int leftIndex = 0;
        int rightIndex = cleanedText.length() - 1;
        while (leftIndex < rightIndex) {
            if (cleanedText.charAt(leftIndex) != cleanedText.charAt(rightIndex)) {
                return false;
            }
            leftIndex++;
            rightIndex--;
        }
        return true;
    }
        //5
        public static void generateAndPrintReversedArray () {
            int[] randomNumbers = new int[10];
            Random random = new Random();

            for (int i = 0; i < randomNumbers.length; i++) {
                randomNumbers[i] = random.nextInt(11) - 5;
            }

            System.out.print("Tablica od początku: ");
            for (int number : randomNumbers) {
                System.out.print(number + " ");
            }
            System.out.println();

            System.out.print("Tablica od końca:    ");
            for (int i = randomNumbers.length - 1; i >= 0; i--) {
                System.out.print(randomNumbers[i] + " ");
            }
            System.out.println();
        }
    }



