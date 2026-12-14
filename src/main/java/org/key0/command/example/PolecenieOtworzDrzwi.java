package org.key0.command.example;

public class PolecenieOtworzDrzwi implements Polecenie{
    private Winda winda;

    public PolecenieOtworzDrzwi(Winda winda) {
        this.winda = winda;
    }
    @Override
    public void wykonaj() {
        winda.otworzDrzwi();
    }

    @Override
    public void wycofaj() {
        winda.zamknijDrzwi();
    }
}
