package org.key0.iterator;

import java.util.Iterator;

public class DruzynaKoszykarskaIterator implements Iterator<CzlonekDruzyny> {
    private CzlonekDruzyny[] czlonkowie;
    private int pozycja = 0;

    public DruzynaKoszykarskaIterator(CzlonekDruzyny[] czlonkowie) {
        this.czlonkowie = czlonkowie;
    }

    @Override
    public boolean hasNext() {
        return pozycja < czlonkowie.length && czlonkowie[pozycja] != null;
    }

    @Override
    public CzlonekDruzyny next() {
        CzlonekDruzyny czlonek = czlonkowie[pozycja];
        pozycja++;
        return czlonek;
    }
}
