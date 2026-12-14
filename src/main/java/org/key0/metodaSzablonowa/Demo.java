package org.key0.metodaSzablonowa;

public class Demo {
    public static void main(String[] args) {
        System.out.println("SKŁADANIE KOMPUTERA");
        UrzadzenieElektroniczne komputer = new Komputer();
        komputer.zlozUrzadzenie();

        System.out.println("\n");
        System.out.println("SKŁADANIE TELEFONU");
        UrzadzenieElektroniczne telefon = new Telefon();
        telefon.zlozUrzadzenie();
    }
}
