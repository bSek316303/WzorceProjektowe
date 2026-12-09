package org.key0.iterator;

import java.util.Iterator;

public interface Druzyna {
    Iterator<CzlonekDruzyny> utworzIterator();
    Iterator<CzlonekDruzyny> utworzIterator(Rola rola);
}
