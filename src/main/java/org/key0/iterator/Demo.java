package org.key0.iterator;

public class Demo {
    public static void main(String[] args) {
        Druzyna pilkaNozna = new DruzynaPilkarska();
        Druzyna koszykowka = new DruzynaKoszykarska();
        Druzyna siatkowka = new DruzynaSiatkarska();

        KierownikKlubu kierownik = new KierownikKlubu(pilkaNozna, koszykowka, siatkowka);

        kierownik.drukujWszystkieKadry();

        kierownik.drukujWedlugRoli(Rola.SZTAB_TRENERSKI);

        kierownik.drukujWedlugRoli(Rola.SZTAB_MEDYCZNY);
    }
}
