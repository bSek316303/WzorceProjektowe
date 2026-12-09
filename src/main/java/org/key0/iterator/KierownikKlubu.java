package org.key0.iterator;
import java.util.Iterator;

public class KierownikKlubu {
    private Druzyna druzynaPilkarska;
    private Druzyna druzynaKoszykarska;
    private Druzyna druzynaSiatkarska;

    public KierownikKlubu(Druzyna druzynaPilkarska, Druzyna druzynaKoszykarska, Druzyna druzynaSiatkarska) {
        this.druzynaPilkarska = druzynaPilkarska;
        this.druzynaKoszykarska = druzynaKoszykarska;
        this.druzynaSiatkarska = druzynaSiatkarska;
    }

    public void drukujWszystkieKadry() {
        System.out.println("=== CAŁA KADRA: PIŁKA NOŻNA (ArrayList) ===");
        drukuj(druzynaPilkarska.utworzIterator());

        System.out.println("\n=== CAŁA KADRA: KOSZYKÓWKA (Tablica []) ===");
        drukuj(druzynaKoszykarska.utworzIterator());

        System.out.println("\n=== CAŁA KADRA: SIATKÓWKA (HashMap) ===");
        drukuj(druzynaSiatkarska.utworzIterator());
    }

    public void drukujWedlugRoli(Rola rola) {
        System.out.println("\n=== TYLKO: " + rola.getOpis().toUpperCase() + " (PIŁKA NOŻNA) ===");
        drukuj(druzynaPilkarska.utworzIterator(rola));

        System.out.println("=== TYLKO: " + rola.getOpis().toUpperCase() + " (KOSZYKÓWKA) ===");
        drukuj(druzynaKoszykarska.utworzIterator(rola));

        System.out.println("=== TYLKO: " + rola.getOpis().toUpperCase() + " (SIATKÓWKA) ===");
        drukuj(druzynaSiatkarska.utworzIterator(rola));
    }

    private void drukuj(Iterator<CzlonekDruzyny> iterator) {
        while (iterator.hasNext()) {
            CzlonekDruzyny czlonek = iterator.next();
            System.out.println("  • " + czlonek);
        }
    }
}