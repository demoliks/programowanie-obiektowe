import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ZadaniaFunkcje {
    public static void main(String[] args) {
        System.out.println(silniaIteracyjnie(5));
        System.out.println(silniaRekurencyjnie(5));

        System.out.println(fibonacciIteracyjnie(5));
        System.out.println(fibonacciRekurencyjnie(5));

        System.out.println(strpos("Ala ma kota", 'm'));
        System.out.println(flipCase("Ala Ma Kota 123"));

        System.out.println(strfind("Ala ma kota", "ma"));
        System.out.println(strfind("Ala ma kota", "Ala ma kota"));
        System.out.println(strfind("Ala ma kota", ""));
        System.out.println(strfind("Pies", "jakis napis"));
        System.out.println(strfind("Ala ma kota", "pies"));

        System.out.println(wordCount("  Ala   ma\tkota\ni psa  "));
        System.out.println(Arrays.toString(podzielNaSlowa("  Ala   ma\tkota\ni psa  ")));

        System.out.println(strFindAndCount("Ala ma kota", "ma"));
        System.out.println(strFindAndCount("mama ma kota", "ma"));
        System.out.println(strFindAndCount("Ala mmaa ma kota", "ma"));
        System.out.println(strFindAndCount("Ala ma kota", "Asia"));
    }

    public static long silniaIteracyjnie(int n) {
        long wynik = 1;
        for (int i = 2; i <= n; i++) {
            wynik *= i;
        }
        return wynik;
    }

    public static long silniaRekurencyjnie(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * silniaRekurencyjnie(n - 1);
    }

    public static long fibonacciIteracyjnie(int n) {
        if (n == 0) return 1;
        if (n == 1) return 2;
        long prev2 = 1;
        long prev1 = 2;
        long current = 0;
        for (int i = 2; i <= n; i++) {
            current = prev2 + prev1;
            prev2 = prev1;
            prev1 = current;
        }
        return current;
    }

    public static long fibonacciRekurencyjnie(int n) {
        if (n == 0) return 1;
        if (n == 1) return 2;
        return fibonacciRekurencyjnie(n - 2) + fibonacciRekurencyjnie(n - 1);
    }

    public static int strpos(String text, char z) {
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == z) {
                return i;
            }
        }
        return -1;
    }

    public static String flipCase(String text) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (Character.isLowerCase(c)) {
                sb.append(Character.toUpperCase(c));
            } else if (Character.isUpperCase(c)) {
                sb.append(Character.toLowerCase(c));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public static int strfind(String gdzie, String co) {
        if (co.isEmpty()) {
            return 0;
        }
        if (co.length() > gdzie.length()) {
            return -1;
        }
        for (int i = 0; i <= gdzie.length() - co.length(); i++) {
            boolean dopasowano = true;
            for (int j = 0; j < co.length(); j++) {
                if (gdzie.charAt(i + j) != co.charAt(j)) {
                    dopasowano = false;
                    break;
                }
            }
            if (dopasowano) {
                return i;
            }
        }
        return -1;
    }

    public static int wordCount(String text) {
        int count = 0;
        boolean inWord = false;
        for (int i = 0; i < text.length(); i++) {
            if (!Character.isWhitespace(text.charAt(i))) {
                if (!inWord) {
                    count++;
                    inWord = true;
                }
            } else {
                inWord = false;
            }
        }
        return count;
    }

    public static String[] podzielNaSlowa(String tekst) {
        List<String> slowa = new ArrayList<>();
        StringBuilder aktualneSlowo = new StringBuilder();
        for (int i = 0; i < tekst.length(); i++) {
            char c = tekst.charAt(i);
            if (!Character.isWhitespace(c)) {
                aktualneSlowo.append(c);
            } else if (aktualneSlowo.length() > 0) {
                slowa.add(aktualneSlowo.toString());
                aktualneSlowo.setLength(0);
            }
        }
        if (aktualneSlowo.length() > 0) {
            slowa.add(aktualneSlowo.toString());
        }
        return slowa.toArray(new String[0]);
    }

    public static int strFindAndCount(String gdzie, String co) {
        if (co.isEmpty() || co.length() > gdzie.length()) {
            return 0;
        }
        int count = 0;
        for (int i = 0; i <= gdzie.length() - co.length(); i++) {
            boolean dopasowano = true;
            for (int j = 0; j < co.length(); j++) {
                if (gdzie.charAt(i + j) != co.charAt(j)) {
                    dopasowano = false;
                    break;
                }
            }
            if (dopasowano) {
                count++;
                i += co.length() - 1;
            }
        }
        return count;
    }
}
