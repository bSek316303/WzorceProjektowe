package org.key0.metodaSzablonowa;

public class Komputer extends UrzadzenieElektroniczne {

    @Override
    protected void zamontujPodzespoly() {
        System.out.println("2. Montaż płyty głównej, procesora, pamięci RAM oraz karty graficznej w obudowie ATX.");
    }

    @Override
    protected void zainstalujSystem() {
        System.out.println("3. Instalacja systemu operacyjnego Windows/Linux oraz sterowników.");
    }

    @Override
    protected void dodajAkcesoria() {
        System.out.println("4. Dołączanie do zestawu klawiatury mechanicznej, myszy oraz kabla zasilającego.");
    }
}
