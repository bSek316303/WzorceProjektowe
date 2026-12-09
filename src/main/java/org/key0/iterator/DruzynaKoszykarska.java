package org.key0.iterator;

import java.util.Iterator;

public class DruzynaKoszykarska implements Druzyna {
    private static final int MAX_CZLONKOW = 15;
    private int liczbaCzlonkow = 0;
    private CzlonekDruzyny[] czlonkowie;

    public DruzynaKoszykarska() {
        czlonkowie = new CzlonekDruzyny[MAX_CZLONKOW];

        dodajCzlonka("Jeremy Sochan", "Silny skrzydłowy", Rola.ZAWODNIK);
        dodajCzlonka("Mateusz Ponitka", "Rzucający obrońca", Rola.ZAWODNIK);
        dodajCzlonka("Igor Milicić", "Trener główny", Rola.SZTAB_TRENERSKI);
        dodajCzlonka("Anna Nowak", "Fizjoterapeuta", Rola.SZTAB_MEDYCZNY);
        dodajCzlonka("Marek Kowalski", "Dietetyk sportowy", Rola.SZTAB_MEDYCZNY);
    }

    public void dodajCzlonka(String imieNazwisko, String funkcja, Rola rola) {
        if (liczbaCzlonkow >= MAX_CZLONKOW) {
            System.err.println("Brak miejsc w kadrze drużyny koszykarskiej!");
        } else {
            czlonkowie[liczbaCzlonkow] = new CzlonekDruzyny(imieNazwisko, funkcja, rola);
            liczbaCzlonkow++;
        }
    }

    @Override
    public Iterator<CzlonekDruzyny> utworzIterator() {
        return new DruzynaKoszykarskaIterator(czlonkowie);
    }

    @Override
    public Iterator<CzlonekDruzyny> utworzIterator(Rola rola) {
        return new FiltrujacyIterator(utworzIterator(), rola);
    }
}
