package org.key0.state.gumy;

public class StanWygrana implements State {
    MaszynaGumDoZucia maszynaGumDoZucia;

    public StanWygrana(MaszynaGumDoZucia maszynaGumDoZucia) {
        this.maszynaGumDoZucia = maszynaGumDoZucia;
    }

    @Override
    public void wkladanieMonety() {
        System.out.println("Proszę czekać na wydanie gum");
    }

    @Override
    public void zwracanieMonety() {
        System.out.println("Już przekręciłeś gałkę, nie można zwrócić monety");
    }

    @Override
    public void przekrecanieGalki() {
        System.out.println("Dwukrotne przekręcenie gałki nie da ci kolejnej gumy!");
    }

    @Override
    public void wydawanieGumy() {
        System.out.println("JESTEŚ ZWYCIĘZCĄ! Otrzymujesz 3 gumy za jedną monetę!");
        for (int i = 0; i < 3; i++) {
            if (maszynaGumDoZucia.getCount() > 0) {
                maszynaGumDoZucia.wydajGume();
            } else {
                break;
            }
        }

        if (maszynaGumDoZucia.getCount() == 0) {
            System.out.println("Ups, brak kulek gumowych!");
            maszynaGumDoZucia.setState(maszynaGumDoZucia.getStanBrakGum());
        } else {
            maszynaGumDoZucia.setState(maszynaGumDoZucia.getStanNieMaMonety());
        }
    }

    @Override
    public String toString() {
        return "Wygrana";
    }
}
