public class Okrag {
    double promien;
    Punkt srodek;

    public Okrag() {
        this.promien = 0.0;
        this.srodek = new Punkt();
    }

    public Okrag(double promien, Punkt srodek) {
        this.promien = promien;
        this.srodek = srodek;
    }

    public double pole() {
        return Math.PI * promien * promien;
    }

    public double obwod() {
        return 2 * Math.PI * promien;
    }

    public void przesun(double dx, double dy) {
        this.srodek.przesun(dx, dy);
    }


    public boolean zawiera(Punkt punkt) {
        double dx = punkt.x - this.srodek.x;
        double dy = punkt.y - this.srodek.y;
        double odlegloscKwadrat = dx * dx + dy * dy;
        return odlegloscKwadrat <= this.promien * this.promien;
    }

    public boolean przecina(Okrag inny) {
        double dx = inny.srodek.x - this.srodek.x;
        double dy = inny.srodek.y - this.srodek.y;
        double odleglosc = Math.sqrt(dx * dx + dy * dy);

        double sumaPromieni = this.promien + inny.promien;
        double roznicaPromieni = Math.abs(this.promien - inny.promien);


        return odleglosc <= sumaPromieni && odleglosc >= roznicaPromieni;
    }
}
