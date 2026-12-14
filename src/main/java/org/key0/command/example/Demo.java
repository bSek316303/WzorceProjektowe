package org.key0.command.example;

public class Demo {
    public static void main(String[] args) {
        Winda winda = new Winda(0);
        KontrolerWindy kontroler = new KontrolerWindy();

        kontroler.dodajPolecenie(new PolecenieJedzNaPietro(winda, 3));
        kontroler.dodajPolecenie(new PolecenieJedzNaPietro(winda, 7));
        kontroler.dodajPolecenie(new PolecenieJedzNaPietro(winda, 1));

        kontroler.wykonajWszystkie();
        kontroler.cofnijOstatnie();
    }
}