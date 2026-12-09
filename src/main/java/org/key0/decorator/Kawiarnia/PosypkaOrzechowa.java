package org.key0.decorator.Kawiarnia;

public class PosypkaOrzechowa extends DodatekDekorator {
    public PosypkaOrzechowa(Ciastko ciastko) {
        super(ciastko);
    }

    @Override
    public String pobierzOpis() {
        return ciastko.pobierzOpis() + ", Posypka orzechowa";
    }

    @Override
    public double koszt() {
        return ciastko.koszt() + 2.00;
    }
}
