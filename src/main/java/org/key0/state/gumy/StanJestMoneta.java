package org.key0.state.gumy;

import java.util.Random;

public class StanJestMoneta implements State {
    Random randomWinner = new Random();
    MaszynaGumDoZucia maszynaGumDoZucia;

    public StanJestMoneta(MaszynaGumDoZucia maszynaGumDoZucia) {
        this.maszynaGumDoZucia = maszynaGumDoZucia;
    }

    @Override
    public void wkladanieMonety() {
        System.out.println("Nie możesz włożyć kolejnej monety");
    }

    @Override
    public void zwracanieMonety() {
        System.out.println("Moneta zwrócona");
        maszynaGumDoZucia.setState(maszynaGumDoZucia.getStanNieMaMonety());
    }

    @Override
    public void przekrecanieGalki() {
        System.out.println("Przekręciłeś gałkę...");
        int winner = randomWinner.nextInt(10);
        if (winner == 0 && maszynaGumDoZucia.getCount() >= 3) {
            maszynaGumDoZucia.setState(maszynaGumDoZucia.getStanWygrana());
        } else {
            maszynaGumDoZucia.setState(maszynaGumDoZucia.getStanGumaSprzedana());
        }
    }

    @Override
    public void wydawanieGumy() {
        System.out.println("Nie wydano gumy do żucia");
    }

    @Override
    public String toString() {
        return "Jest moneta";
    }
}



