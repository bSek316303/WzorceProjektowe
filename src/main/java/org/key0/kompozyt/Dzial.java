package org.key0.kompozyt;

import java.util.ArrayList;
import java.util.List;

public class Dzial extends ElementOrganizacji {
    private List<ElementOrganizacji> podwladni = new ArrayList<>();
    private String nazwaDzialu;

    public Dzial(String nazwaDzialu) {
        this.nazwaDzialu = nazwaDzialu;
    }

    @Override
    public void dodaj(ElementOrganizacji element) {
        podwladni.add(element);
    }

    @Override
    public void usun(ElementOrganizacji element) {
        podwladni.remove(element);
    }

    @Override
    public ElementOrganizacji pobierzPotomek(int i) {
        return podwladni.get(i);
    }

    @Override
    public String pobierzNazwe() {
        return nazwaDzialu;
    }

    @Override
    public double pobierzKoszt() {
        double suma = 0;
        for (ElementOrganizacji element : podwladni) {
            suma += element.pobierzKoszt();
        }
        return suma;
    }

    @Override
    public void wyswietlStrukture(String wciecie) {
        System.out.println(wciecie + "+ DZIAŁ: " + nazwaDzialu + " (Łączny koszt: " + pobierzKoszt() + " PLN)");
        for (ElementOrganizacji element : podwladni) {
            element.wyswietlStrukture(wciecie + "   ");
        }
    }
}
