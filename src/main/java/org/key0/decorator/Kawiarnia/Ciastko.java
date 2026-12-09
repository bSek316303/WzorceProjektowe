package org.key0.decorator.Kawiarnia;

public abstract class Ciastko {
    protected String opis = "Nieznane ciastko";

    public String pobierzOpis() {
        return opis;
    }

    public abstract double koszt();
}
