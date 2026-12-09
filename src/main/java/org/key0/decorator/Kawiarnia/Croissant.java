package org.key0.decorator.Kawiarnia;

public class Croissant extends Ciastko {
    public Croissant() {
        opis = "Croissant maślany";
    }

    @Override
    public double koszt() {
        return 8.50;
    }
}
