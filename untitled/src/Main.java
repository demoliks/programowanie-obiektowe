//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
//1
    function wypiszCoDrugiElement (tab) {
    for (let i = 0; i < tab.length; i += 2)
        console.log(tab[i]);
    }
    //2
    function najwieksza (tab) {
    if (tab.lenght == = 0) {
        return null;
    }
    let maksimum = tab[0];
    for (let i = 1; i < tab.length; i++) {
        if (tab[i] > mksimum) {
        }
    }
    return maksimum;
    }

    //3
    function policz (tekst) {
    if (tekst.length == = 0) {
        return 0;
    }
        const ostatni = tekst[tekst.length - 1];
    let licznik = 0;
    for (let i = 0; i < tekst.length; i++) {
        if (tekst[i] == = ostatni) {

        }
    }
    return licznik;
    }
    //4
    function czyPalindrom(slowo){
        const slowoZ = slowo.toLowerCase();
        let li = 0;
        let pi =slowoZ.length - 1;
        while (li < pi){
            if (slowoZ[li] !== slowoZ[pi]){
                return false;
            }
            li++;
            pi--;
        }
        return true;
    }

    wypiszCoDrugiElement([1, 2, 3, 4, 5, 6]);

    console.log(najwieksza([4, 9, -1, 10, 3]));

    console.log(policzostatni("Abrakadabra"));

    console.log(czyPalindrom("rower"));
    console.log(czyPalindrom("kajak"));
}