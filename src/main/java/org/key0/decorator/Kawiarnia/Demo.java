package org.key0.decorator.Kawiarnia;

public class Demo {
    public static void main(String[] args) {
        Ciastko zamowienie1 = new Croissant();
        System.out.printf("%s -> %.2f zł%n", zamowienie1.pobierzOpis(), zamowienie1.koszt());

        Ciastko zamowienie2 = new Szarlotka();
        zamowienie2 = new GalkaLodow(zamowienie2);
        zamowienie2 = new BitaSmietana(zamowienie2);
        zamowienie2 = new PosypkaOrzechowa(zamowienie2);
        zamowienie2 = new PosypkaOrzechowa(zamowienie2);

        System.out.printf("%s -> %.2f zł%n", zamowienie2.pobierzOpis(), zamowienie2.koszt());
    }
}
