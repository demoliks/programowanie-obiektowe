public class Prostokat {
    double dlugosc;   // wymiar wzdłuż osi X
    double szerokosc; // wymiar wzdłuż osi Y
    Punkt srodek;

    public Prostokat() {
        this.dlugosc = 0.0;
        this.szerokosc = 0.0;
        this.srodek = new Punkt();
    }

    public Prostokat(double dlugosc, double szerokosc) {
        this.dlugosc = dlugosc;
        this.szerokosc = szerokosc;
        this.srodek = new Punkt();
    }

    public Prostokat(double dlugosc, double szerokosc, Punkt srodek) {
        this.dlugosc = dlugosc;
        this.szerokosc = szerokosc;
        this.srodek = srodek;
    }

    public double pole() {
        return dlugosc * szerokosc;
    }

    
    public double obwod() {
        return 2 * (dlugosc + szerokosc);
    }


    public void przesun(double u, double v) {
        this.srodek.przesun(u, v);
    }


    public boolean zawiera(Punkt punkt) {
        double polowaDlugosci = dlugosc / 2.0;
        double polowaSzerokosci = szerokosc / 2.0;

        boolean wZakresieX = Math.abs(punkt.x - srodek.x) <= polowaDlugosci;
        boolean wZakresieY = Math.abs(punkt.y - srodek.y) <= polowaSzerokosci;

        return wZakresieX && wZakresieY;
    }


    public boolean przecina(Okrag okrag) {
        double polowaDlugosci = this.dlugosc / 2.0;
        double polowaSzerokosci = this.szerokosc / 2.0;

        // Odległość między środkami figur w rzucie na oś X i Y
        double dystansX = Math.abs(okrag.srodek.x - this.srodek.x);
        double dystansY = Math.abs(okrag.srodek.y - this.srodek.y);


        if (dystansX > (polowaDlugosci + okrag.promien)) return false;
        if (dystansY > (polowaSzerokosci + okrag.promien)) return false;


        if (dystansX <= polowaDlugosci) return true;
        if (dystansY <= polowaSzerokosci) return true;


        double naroznikDx = dystansX - polowaDlugosci;
        double naroznikDy = dystansY - polowaSzerokosci;
        double dystansDoRoguKwadrat = (naroznikDx * naroznikDx) + (naroznikDy * naroznikDy);

        return dystansDoRoguKwadrat <= (okrag.promien * okrag.promien);
    }
}
