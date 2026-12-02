public class ZadaniaMetody {
    public static void main(String[] args) {
        System.out.println(getWiek());
        System.out.println(getImie());
        obliczDzialania(10, 4);
        System.out.println(czyParzysta(8));
        System.out.println(czyPodzielnaPrzez3I5(15));
        System.out.println(doPotegiTrzeciej(3));
        System.out.println(pierwiastekKwadratowy(25));
        System.out.println(czyTrojkatProstokatny(3, 4, 5));
        System.out.println(ostatniZnak("Witaj"));
        System.out.println(czyPalindrom("Kajak"));
        System.out.println(sumaTablicy(new int[]{1, 7, 20, 100}));
        int liczbaLiterA = zliczWystapienia("Ala ma kota", 'a');
        System.out.println(liczbaLiterA);
    }

    public static int getWiek() {
        return 25;
    }

    public static String getImie() {
        return "Kacper";
    }

    public static void obliczDzialania(double a, double b) {
        System.out.println("Suma: " + (a + b));
        System.out.println("Roznica: " + (a - b));
        System.out.println("Iloczyn: " + (a * b));
    }

    public static boolean czyParzysta(int liczba) {
        return liczba % 2 == 0;
    }

    public static boolean czyPodzielnaPrzez3I5(int liczba) {
        return liczba % 3 == 0 && liczba % 5 == 0;
    }

    public static double doPotegiTrzeciej(double liczba) {
        return Math.pow(liczba, 3);
    }

    public static double pierwiastekKwadratowy(double liczba) {
        return Math.sqrt(liczba);
    }

    public static boolean czyTrojkatProstokatny(double a, double b, double c) {
        if (a <= 0 || b <= 0 || c <= 0) {
            return false;
        }
        double a2 = a * a;
        double b2 = b * b;
        double c2 = c * c;
        return a2 + b2 == c2 || a2 + c2 == b2 || b2 + c2 == a2;
    }

    public static char ostatniZnak(String tekst) {
        return tekst.charAt(tekst.length() - 1);
    }

    public static boolean czyPalindrom(String tekst) {
        String czysty = tekst.toLowerCase();
        String odwrocony = new StringBuilder(czysty).reverse().toString();
        return czysty.equals(odwrocony);
    }

    public static int sumaTablicy(int[] tablica) {
        int suma = 0;
        for (int liczba : tablica) {
            suma += liczba;
        }
        return suma;
    }

    public static int zliczWystapienia(String tekst, char znak) {
        int licznik = 0;
        for (int i = 0; i < tekst.length(); i++) {
            if (tekst.charAt(i) == znak) {
                licznik++;
            }
        }
        return licznik;
    }
}
