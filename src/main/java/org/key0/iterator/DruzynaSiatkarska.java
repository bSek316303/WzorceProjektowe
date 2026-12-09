package org.key0.iterator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class DruzynaSiatkarska implements Druzyna {
    private Map<String, CzlonekDruzyny> czlonkowie = new HashMap<>();

    public DruzynaSiatkarska() {
        dodajCzlonka("Wilfredo León", "Przyjmujący", Rola.ZAWODNIK);
        dodajCzlonka("Bartosz Kurek", "Atakujący", Rola.ZAWODNIK);
        dodajCzlonka("Nikola Grbić", "Trener główny", Rola.SZTAB_TRENERSKI);
        dodajCzlonka("Paweł Rusek", "Asystent trenera", Rola.SZTAB_TRENERSKI);
        dodajCzlonka("Jan Sokal", "Lekarz kadry", Rola.SZTAB_MEDYCZNY);
    }

    public void dodajCzlonka(String imieNazwisko, String funkcja, Rola rola) {
        CzlonekDruzyny czlonek = new CzlonekDruzyny(imieNazwisko, funkcja, rola);
        czlonkowie.put(czlonek.getImieNazwisko(), czlonek);
    }

    @Override
    public Iterator<CzlonekDruzyny> utworzIterator() {
        return czlonkowie.values().iterator();
    }

    @Override
    public Iterator<CzlonekDruzyny> utworzIterator(Rola rola) {
        return new FiltrujacyIterator(utworzIterator(), rola);
    }
}
