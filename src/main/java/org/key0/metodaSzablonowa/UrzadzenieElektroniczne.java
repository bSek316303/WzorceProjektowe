package org.key0.metodaSzablonowa;

import java.util.Scanner;

public abstract class UrzadzenieElektroniczne {

    public final void zlozUrzadzenie() {
        przygotujObudowe();
        zamontujPodzespoly();
        zainstalujSystem();

        if (czyKlientChceDodatki()) {
            dodajAkcesoria();
        }

        zapakujDoPudelka();
    }

    private void przygotujObudowe() {
        System.out.println("1. Przygotowywanie i czyszczenie obudowy na stanowisku montażowym.");
    }

    private void zapakujDoPudelka() {
        System.out.println("5. Pakowanie gotowego urządzenia do pudełka i naklejanie plomby.");
    }

    protected abstract void zamontujPodzespoly();
    protected abstract void zainstalujSystem();
    protected abstract void dodajAkcesoria();

    protected boolean czyKlientChceDodatki() {
        String odpowiedz = pobierzOdpowiedzUzytkownika();
        return odpowiedz.toLowerCase().startsWith("t") || odpowiedz.toLowerCase().startsWith("y");
    }

    private String pobierzOdpowiedzUzytkownika() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Czy klient życzy sobie dodatkowe akcesoria do tego urządzenia? (tak/nie): ");
        if (scanner.hasNextLine()) {
            return scanner.nextLine();
        }
        return "nie";
    }
}
