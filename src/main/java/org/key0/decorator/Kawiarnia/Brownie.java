package org.key0.decorator.Kawiarnia;

public class Brownie extends Ciastko {
    public Brownie() {
        opis = "Brownie czekoladowe";
    }

    @Override
    public double koszt() {
        return 13.00;
    }
}
