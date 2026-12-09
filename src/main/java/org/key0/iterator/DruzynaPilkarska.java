package org.key0.iterator;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class DruzynaPilkarska implements Druzyna {
    private List<CzlonekDruzyny> czlonkowie;

    public DruzynaPilkarska() {
        czlonkowie = new ArrayList<>();

        dodajCzlonka("Robert Lewandowski", "Napastnik", Rola.ZAWODNIK);
        dodajCzlonka("Wojciech Szczęsny", "Bramkarz", Rola.ZAWODNIK);
        dodajCzlonka("Michał Probierz", "Trener główny", Rola.SZTAB_TRENERSKI);
        dodajCzlonka("Sebastian Mila", "Asystent trenera", Rola.SZTAB_TRENERSKI);
        dodajCzlonka("dr Jacek Jaroszewski", "Lekarz kadry", Rola.SZTAB_MEDYCZNY);
    }

    public void dodajCzlonka(String imieNazwisko, String funkcja, Rola rola) {
        czlonkowie.add(new CzlonekDruzyny(imieNazwisko, funkcja, rola));
    }

    @Override
    public Iterator<CzlonekDruzyny> utworzIterator() {
        return czlonkowie.iterator();
    }

    @Override
    public Iterator<CzlonekDruzyny> utworzIterator(Rola rola) {
        return new FiltrujacyIterator(utworzIterator(), rola);
    }
}