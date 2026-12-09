package org.key0.decorator.Kawiarnia;

public class PolewaCzekoladowa extends DodatekDekorator {
    public PolewaCzekoladowa(Ciastko ciastko) {
        super(ciastko);
    }

    @Override
    public String pobierzOpis() {
        return ciastko.pobierzOpis() + ", Polewa czekoladowa";
    }

    @Override
    public double koszt() {
        return ciastko.koszt() + 3.00;
    }
}
