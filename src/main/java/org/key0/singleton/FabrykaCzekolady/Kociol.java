package org.key0.singleton.FabrykaCzekolady;

public class Kociol {
    private boolean pusty;
    private boolean ugotowany;

    private static volatile Kociol unikalnaInstancja;

    private Kociol() {
        pusty = true;
        ugotowany = false;
    }

    public static Kociol pobierzInstancje() {
        if (unikalnaInstancja == null) {
            synchronized (Kociol.class) {
                if (unikalnaInstancja == null) {
                    unikalnaInstancja = new Kociol();
                }
            }
        }
        return unikalnaInstancja;
    }

    public void wypelnij() {
        if (jestPusty()) {
            pusty = false;
            ugotowany = false;
            System.out.println("Wypełniamy kocioł mieszanką mleczno-czekoladową.");
        } else {
            System.out.println("BŁĄD: Nie można wypełnić – kocioł nie jest pusty!");
        }
    }

    public void ugotuj() {
        if (!jestPusty() && !jestUgotowany()) {
            ugotowany = true;
            System.out.println("Gotujemy zawartość kotła.");
        } else {
            System.out.println("BŁĄD: Nie można gotować (kocioł jest pusty lub zawartość już ugotowana)!");
        }
    }

    public void oproznij() {
        if (!jestPusty() && jestUgotowany()) {
            pusty = true;
            ugotowany = false;
            System.out.println("Opróżniamy kocioł.");
        } else {
            System.out.println("BŁĄD: Nie można opróżnić (kocioł jest pusty lub zawartość niegotowa)!");
        }
    }

    public boolean jestPusty() {
        return pusty;
    }

    public boolean jestUgotowany() {
        return ugotowany;
    }
}
