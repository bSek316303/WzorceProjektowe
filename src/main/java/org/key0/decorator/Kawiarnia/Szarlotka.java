package org.key0.decorator.Kawiarnia;

public class Szarlotka extends Ciastko {
    public Szarlotka() {
        opis = "Szarlotka na ciepło";
    }

    @Override
    public double koszt() {
        return 12.50;
    }
}
