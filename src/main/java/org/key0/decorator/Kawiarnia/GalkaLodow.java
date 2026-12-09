package org.key0.decorator.Kawiarnia;

public class GalkaLodow extends DodatekDekorator {
    public GalkaLodow(Ciastko ciastko) {
        super(ciastko);
    }

    @Override
    public String pobierzOpis() {
        return ciastko.pobierzOpis() + ", Gałka lodów waniliowych";
    }

    @Override
    public double koszt() {
        return ciastko.koszt() + 5.00;
    }
}
