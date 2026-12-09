package org.key0.decorator.Kawiarnia;

public abstract class DodatekDekorator extends Ciastko {
    protected Ciastko ciastko;

    public DodatekDekorator(Ciastko ciastko) {
        this.ciastko = ciastko;
    }

    @Override
    public abstract String pobierzOpis();
}
