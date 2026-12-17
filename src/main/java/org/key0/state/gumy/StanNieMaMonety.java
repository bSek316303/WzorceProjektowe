package org.key0.state.gumy;

public class StanNieMaMonety implements State {
    MaszynaGumDoZucia maszynaGumDoZucia;

    public StanNieMaMonety(MaszynaGumDoZucia maszynaGumDoZucia) {
        this.maszynaGumDoZucia = maszynaGumDoZucia;
    }

    @Override
    public void wkladanieMonety() {
        System.out.println("Włożyłeś monetę");
        maszynaGumDoZucia.setState(maszynaGumDoZucia.getStanJestMoneta());
    }

    @Override
    public void zwracanieMonety() {
        System.out.println("Nie włożyłeś monety");
    }

    @Override
    public void przekrecanieGalki() {
        System.out.println("Przekręciłeś gałkę, ale nie włożyłeś monety");
    }

    @Override
    public void wydawanieGumy() {
        System.out.println("Musisz najpierw zapłacić");
    }

    @Override
    public String toString() {
        return "Nie ma monety";
    }
}
