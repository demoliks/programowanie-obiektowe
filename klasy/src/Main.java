public class Main {
    public static void main(String[] args) {
        // Testy Zadania 1 i 2
        Prostokat prostokat1 = new Prostokat(3, 4);
        System.out.println("Pole prostokata: " + prostokat1.pole());
        System.out.println("Obwod prostokata: " + prostokat1.obwod());

        // Testy Zadania 3, 4 i 5
        Punkt p1 = new Punkt(2, 3);
        System.out.println("\nPunkt przed przesunieciem: " + p1);
        p1.przesun(5, -1);
        System.out.println("Punkt po przesunieciu o [5, -1]: " + p1);

        Prostokat prostokat2 = new Prostokat(10, 6, new Punkt(0, 0));
        prostokat2.przesun(2, 2);
        System.out.println("Nowy srodek prostokata2: " + prostokat2.srodek);


        Okrag okrag1 = new Okrag(5, new Punkt(0, 0));
        System.out.println("\nPole okregu: " + okrag1.pole());
        System.out.println("Obwod okregu: " + okrag1.obwod());

        Punkt punktWewnatrz = new Punkt(3, 2);
        Punkt punktNaZewnatrz = new Punkt(20, 20);
        System.out.println("\nCzy prostokat2 zawiera (3,2)? " + prostokat2.zawiera(punktWewnatrz));
        System.out.println("Czy okrag1 zawiera (20,20)? " + okrag1.zawiera(punktNaZewnatrz));


        Okrag okrag2 = new Okrag(4, new Punkt(7, 0));   // przecina okrag1
        Okrag okrag3 = new Okrag(1, new Punkt(20, 20)); // rozłączny z okrag1
        System.out.println("\nCzy okrag1 przecina okrag2? " + okrag1.przecina(okrag2));
        System.out.println("Czy okrag1 przecina okrag3? " + okrag1.przecina(okrag3));


        Prostokat prostokatTest = new Prostokat(4, 4, new Punkt(0, 0)); // X: [-2, 2], Y: [-2, 2]
        Okrag okragBoczny = new Okrag(2, new Punkt(3.5, 0));            // przecina prawy bok
        Okrag okragNarozny = new Okrag(1, new Punkt(3, 3));             // za daleko od rogu (2,2)
        System.out.println("\nCzy prostokatTest przecina okragBoczny? " + prostokatTest.przecina(okragBoczny));
        System.out.println("Czy prostokatTest przecina okragNarozny? " + prostokatTest.przecina(okragNarozny));
    }
}
