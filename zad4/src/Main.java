import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Zadania04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int[] tabParzysta = {10, 20, 30, 40, 50, 60};
        String[] tabNieparzysta = {"a", "b", "c", "d", "e"};
        for (int i = 0; i < tabParzysta.length; i += 2) {
            System.out.print(tabParzysta[i] + " ");
        }
        System.out.println();
        for (int i = 0; i < tabNieparzysta.length; i += 2) {
            System.out.print(tabNieparzysta[i] + " ");
        }
        System.out.println();

        int[] liczbyMax = {12, -5, 48, 3, 99, 24};
        int max = liczbyMax[0];
        for (int liczba : liczbyMax) {
            if (liczba > max) {
                max = liczba;
            }
        }
        System.out.println(max);

        String[] slowaUpper = {"java", "tablice", "programowanie", "kod"};
        for (String slowo : slowaUpper) {
            System.out.println(slowo.toUpperCase());
        }

        String[] piecSlow = new String[5];
        for (int i = 0; i < piecSlow.length; i++) {
            piecSlow[i] = scanner.next();
        }
        for (int i = piecSlow.length - 1; i >= 0; i--) {
            String odwrocone = new StringBuilder(piecSlow[i]).reverse().toString();
            System.out.print(odwrocone + (i > 0 ? ", " : "\n"));
        }

        int[] doSortowania = new int[8];
        for (int i = 0; i < doSortowania.length; i++) {
            doSortowania[i] = scanner.nextInt();
        }
        for (int i = 0; i < doSortowania.length - 1; i++) {
            for (int j = 0; j < doSortowania.length - 1 - i; j++) {
                if (doSortowania[j] > doSortowania[j + 1]) {
                    int temp = doSortowania[j];
                    doSortowania[j] = doSortowania[j + 1];
                    doSortowania[j + 1] = temp;
                }
            }
        }
        for (int i = 0; i < doSortowania.length; i++) {
            System.out.print(doSortowania[i] + (i < doSortowania.length - 1 ? ", " : "\n"));
        }

        int[] doSilni = new int[5];
        for (int i = 0; i < doSilni.length; i++) {
            doSilni[i] = scanner.nextInt();
        }
        for (int n : doSilni) {
            long silnia = 1;
            for (int j = 2; j <= n; j++) {
                silnia *= j;
            }
            System.out.println(n + "! = " + silnia);
        }

        String[] tabA = {"Ala", "ma", "kota"};
        String[] tabB = {"Ala", "ma", "kota"};
        boolean takieSame = Arrays.equals(tabA, tabB);
        System.out.println(takieSame ? "Tablice sa takie same" : "Tablice sa rozne");

        int[] losowe10 = new int[10];
        int min8 = Integer.MAX_VALUE;
        int max8 = Integer.MIN_VALUE;
        int suma8 = 0;
        for (int i = 0; i < losowe10.length; i++) {
            losowe10[i] = random.nextInt(21) - 10;
            System.out.print(losowe10[i] + " ");
            if (losowe10[i] < min8) min8 = losowe10[i];
            if (losowe10[i] > max8) max8 = losowe10[i];
            suma8 += losowe10[i];
        }
        System.out.println();
        double srednia = (double) suma8 / losowe10.length;
        int mniejsze = 0;
        int wieksze = 0;
        for (int liczba : losowe10) {
            if (liczba < srednia) mniejsze++;
            else if (liczba > srednia) wieksze++;
        }
        System.out.println("Min: " + min8 + ", Max: " + max8);
        System.out.printf("Srednia: %.2f%n", srednia);
        System.out.println("Mniejszych: " + mniejsze + ", Wiekszych: " + wieksze);
        for (int i = losowe10.length - 1; i >= 0; i--) {
            System.out.print(losowe10[i] + " ");
        }
        System.out.println();

        int[] losowe20 = new int[20];
        int[] licznik = new int[11];
        for (int i = 0; i < losowe20.length; i++) {
            losowe20[i] = random.nextInt(10) + 1;
            licznik[losowe20[i]]++;
        }
        System.out.println(Arrays.toString(losowe20));
        for (int i = 1; i <= 10; i++) {
            System.out.println(i + " - " + licznik[i]);
        }

        scanner.close();
    }
}
