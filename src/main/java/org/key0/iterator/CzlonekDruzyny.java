package org.key0.iterator;

public class CzlonekDruzyny {
    private String imieNazwisko;
    private String funkcjaLubPozycja;
    private Rola rola;

    public CzlonekDruzyny(String imieNazwisko, String funkcjaLubPozycja, Rola rola) {
        this.imieNazwisko = imieNazwisko;
        this.funkcjaLubPozycja = funkcjaLubPozycja;
        this.rola = rola;
    }

    public String getImieNazwisko() {
        return imieNazwisko;
    }

    public String getFunkcjaLubPozycja() {
        return funkcjaLubPozycja;
    }

    public Rola getRola() {
        return rola;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s - %s", rola.getOpis(), imieNazwisko, funkcjaLubPozycja);
    }
}
