package org.key0.decorator.Kawiarnia;

public class BitaSmietana extends DodatekDekorator {
    public BitaSmietana(Ciastko ciastko) {
        super(ciastko);
    }

    @Override
    public String pobierzOpis() {
        return ciastko.pobierzOpis() + ", Bita śmietana";
    }

    @Override
    public double koszt() {
        return ciastko.koszt() + 2.50;
    }
}
