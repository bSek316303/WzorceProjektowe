package org.key0.state.gumy;

public class StanBrakGum implements State {
    MaszynaGumDoZucia maszynaGumDoZucia;

    public StanBrakGum(MaszynaGumDoZucia maszynaGumDoZucia) {
        this.maszynaGumDoZucia = maszynaGumDoZucia;
    }

    @Override
    public void wkladanieMonety() {
        System.out.println("Nie możesz włożyć monety, guma jest wyprzedana");
    }

    @Override
    public void zwracanieMonety() {
        System.out.println("Nie możesz wyciągnąć monety, nie włożyłeś jeszcze monety");
    }

    @Override
    public void przekrecanieGalki() {
        System.out.println("Przekręciłeś gałkę, ale nie ma już gum do żucia w automacie");
    }

    @Override
    public void wydawanieGumy() {
        System.out.println("Nie wydano gumy do żucia");
    }

    @Override
    public String toString() {
        return "Brak gum";
    }
}
