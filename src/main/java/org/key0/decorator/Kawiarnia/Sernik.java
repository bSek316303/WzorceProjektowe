package org.key0.decorator.Kawiarnia;

public class Sernik extends Ciastko {
    public Sernik() {
        opis = "Sernik krakowski";
    }

    @Override
    public double koszt() {
        return 14.00;
    }
}
