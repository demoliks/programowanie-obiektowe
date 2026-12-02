import java.util.Scanner;

public class Zadania02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Zadanie 1
        int z1 = scanner.nextInt();
        System.out.println(z1 % 3 == 0 ? "Podzielna przez 3" : "Niepodzielna przez 3");

        // Zadanie 2
        double a2 = scanner.nextDouble();
        double b2 = scanner.nextDouble();
        double c2 = scanner.nextDouble();
        System.out.println((a2 > 0 && b2 > 0 && c2 > 0 && a2 + b2 > c2 && a2 + c2 > b2 && b2 + c2 > a2) ? "Mozna zbudowac trojkat" : "Nie mozna zbudowac trojkata");

        // Zadanie 3
        double a3 = scanner.nextDouble();
        double b3 = scanner.nextDouble();
        System.out.println(a3 >= b3 ? a3 : b3);

        // Zadanie 4
        double a4 = scanner.nextDouble();
        double b4 = scanner.nextDouble();
        double c4 = scanner.nextDouble();
        double max4 = a4;
        if (b4 > max4) max4 = b4;
        if (c4 > max4) max4 = c4;
        System.out.println(max4);

        // Zadanie 5
        int miesiac = scanner.nextInt();
        switch (miesiac) {
            case 1 -> System.out.println("Styczen");
            case 2 -> System.out.println("Luty");
            case 3 -> System.out.println("Marzec");
            case 4 -> System.out.println("Kwiecien");
            case 5 -> System.out.println("Maj");
            case 6 -> System.out.println("Czerwiec");
            case 7 -> System.out.println("Lipiec");
            case 8 -> System.out.println("Sierpien");
            case 9 -> System.out.println("Wrzesien");
            case 10 -> System.out.println("Pazdziernik");
            case 11 -> System.out.println("Listopad");
            case 12 -> System.out.println("Grudzien");
            default -> System.out.println("Nieprawidlowy numer miesiaca");
        }

        // Zadanie 6
        scanner.nextLine();
        String imie = scanner.nextLine();
        System.out.println(imie.equals("Kacper") ? "Takie samo imie" : "Rozne imiona");

        // Zadanie 7
        int wiek = scanner.nextInt();
        boolean pelnoletni = wiek >= 18 ? true : false;
        System.out.println(pelnoletni);

        // Zadanie 8
        int rok = scanner.nextInt();
        System.out.println(((rok % 4 == 0 && rok % 100 != 0) || (rok % 400 == 0)) ? "Rok przestepny" : "Rok nieprzestepny");

        // Zadanie 9
        double waga = scanner.nextDouble();
        double wzrost = scanner.nextDouble();
        double bmi = waga / (wzrost * wzrost);
        if (bmi < 18.5) {
            System.out.println("niedowaga");
        } else if (bmi <= 24.9) {
            System.out.println("waga prawidlowa");
        } else {
            System.out.println("nadwaga");
        }

        // Zadanie 10
        double cena;
        int raty;
        while (true) {
            cena = scanner.nextDouble();
            if (cena >= 100 && cena <= 10000) break;
        }
        while (true) {
            raty = scanner.nextInt();
            if (raty >= 6 && raty <= 48) break;
        }
        double oprocentowanie = (raty <= 12) ? 0.025 : (raty <= 24 ? 0.05 : 0.10);
        System.out.printf("%.2f%n", (cena * (1 + oprocentowanie)) / raty);

        // Zadanie 11
        System.out.println("Kalkulator: +, -, *, /");
        double a11 = scanner.nextDouble();
        char op = scanner.next().charAt(0);
        double b11 = scanner.nextDouble();
        switch (op) {
            case '+' -> System.out.println(a11 + b11);
            case '-' -> System.out.println(a11 - b11);
            case '*' -> System.out.println(a11 * b11);
            case '/' -> System.out.println(b11 == 0 ? "Nie mozna dzielic przez zero" : (a11 / b11));
            default -> System.out.println("Nieprawidlowy symbol dzialania");
        }

        scanner.close();
    }
}
