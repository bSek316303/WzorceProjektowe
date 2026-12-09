package org.key0.iterator;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class FiltrujacyIterator implements Iterator<CzlonekDruzyny> {
    private Iterator<CzlonekDruzyny> bazowyIterator;
    private Rola szukanaRola;
    private CzlonekDruzyny nastepnyPasujacy;

    public FiltrujacyIterator(Iterator<CzlonekDruzyny> bazowyIterator, Rola szukanaRola) {
        this.bazowyIterator = bazowyIterator;
        this.szukanaRola = szukanaRola;
        znajdzNastepny();
    }

    private void znajdzNastepny() {
        nastepnyPasujacy = null;
        while (bazowyIterator.hasNext()) {
            CzlonekDruzyny kandydat = bazowyIterator.next();
            if (kandydat.getRola() == szukanaRola) {
                nastepnyPasujacy = kandydat;
                break;
            }
        }
    }

    @Override
    public boolean hasNext() {
        return nastepnyPasujacy != null;
    }

    @Override
    public CzlonekDruzyny next() {
        if (nastepnyPasujacy == null) {
            throw new NoSuchElementException();
        }
        CzlonekDruzyny wynik = nastepnyPasujacy;
        znajdzNastepny();
        return wynik;
    }
}
