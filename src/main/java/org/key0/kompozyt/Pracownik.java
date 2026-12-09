package org.key0.kompozyt;

public class Pracownik extends ElementOrganizacji {
    private String imieINazwisko;
    private String stanowisko;
    private double pensja;

    public Pracownik(String imieINazwisko, String stanowisko, double pensja) {
        this.imieINazwisko = imieINazwisko;
        this.stanowisko = stanowisko;
        this.pensja = pensja;
    }

    @Override
    public String pobierzNazwe() {
        return imieINazwisko + " (" + stanowisko + ")";
    }

    @Override
    public double pobierzKoszt() {
        return pensja;
    }

    @Override
    public void wyswietlStrukture(String wciecie) {
        System.out.println(wciecie + "- " + pobierzNazwe() + " | Pensja: " + pensja + " PLN");
    }
}
