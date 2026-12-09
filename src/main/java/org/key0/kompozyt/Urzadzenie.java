package org.key0.kompozyt;

public class Urzadzenie extends ElementOrganizacji {
    private String nazwa;
    private String numerSeryjny;
    private double kosztMiesieczny;

    public Urzadzenie(String nazwa, String numerSeryjny, double kosztMiesieczny) {
        this.nazwa = nazwa;
        this.numerSeryjny = numerSeryjny;
        this.kosztMiesieczny = kosztMiesieczny;
    }

    @Override
    public String pobierzNazwe() {
        return nazwa + " [SN: " + numerSeryjny + "]";
    }

    @Override
    public double pobierzKoszt() {
        return kosztMiesieczny;
    }

    @Override
    public void wyswietlStrukture(String wciecie) {
        System.out.println(wciecie + "* [SPRZĘT] " + pobierzNazwe() + " | Koszt: " + kosztMiesieczny + " PLN");
    }
}
