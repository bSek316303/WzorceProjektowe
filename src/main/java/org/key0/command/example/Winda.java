package org.key0.command.example;

import java.sql.SQLOutput;

public class Winda {
    private int aktualnePietro;
    public Winda(int aktualnePietro) {
        this.aktualnePietro = aktualnePietro;
    }

    public int getPietro() {
        return aktualnePietro;
    }

    public void jedzNa(int pietro) {
        System.out.println("Winda jedzie z pietra " + aktualnePietro + " na pietro " + pietro);
        this.aktualnePietro = pietro;
    }

    public void otworzDrzwi(){
        System.out.println("Winda otwiera drzwi");
    }

    public void zamknijDrzwi(){
        System.out.println("Winda zamyka drzwi");
    }
}
