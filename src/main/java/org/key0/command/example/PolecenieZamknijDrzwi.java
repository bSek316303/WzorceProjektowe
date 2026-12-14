package org.key0.command.example;

public class PolecenieZamknijDrzwi implements Polecenie{
    Winda winda;

    public PolecenieZamknijDrzwi(Winda winda){
        this.winda = winda;
    }
    @Override
    public void wykonaj() {
        winda.zamknijDrzwi();
    }

    @Override
    public void wycofaj() {
        winda.otworzDrzwi();
    }
}
