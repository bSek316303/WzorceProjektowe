package org.key0.metodaSzablonowa;

public class Telefon extends UrzadzenieElektroniczne {

    @Override
    protected void zamontujPodzespoly() {
        System.out.println("2. Wlutowanie układu SoC, podłączenie baterii oraz przyklejenie ekranu OLED.");
    }

    @Override
    protected void zainstalujSystem() {
        System.out.println("3. Wgrywanie systemu Android/iOS oraz konfiguracja modemu 5G.");
    }

    @Override
    protected void dodajAkcesoria() {
        System.out.println("4. Dołączanie etui ochronnego, szkła hartowanego i ładowarki szybkiego ładowania.");
    }
}
