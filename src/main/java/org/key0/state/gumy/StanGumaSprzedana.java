package org.key0.state.gumy;

public class StanGumaSprzedana implements State {
    MaszynaGumDoZucia maszynaGumDoZucia;

    public StanGumaSprzedana(MaszynaGumDoZucia maszynaGumDoZucia) {
        this.maszynaGumDoZucia = maszynaGumDoZucia;
    }

    @Override
    public void wkladanieMonety() {
        System.out.println("Proszę czekać na zakończenie poprzedniej operacji czyli wydania gumy");
    }

    @Override
    public void zwracanieMonety() {
        System.out.println("Już przekręciłeś gałkę i wydano gumę, nie można już zwrócić monety");
    }

    @Override
    public void przekrecanieGalki() {
        System.out.println("Dwukrotne przekręcenie gałki nie da ci kolejnej gumy!");
    }

    @Override
    public void wydawanieGumy() {
        maszynaGumDoZucia.wydajGume();
        if (maszynaGumDoZucia.getCount() > 0) {
            maszynaGumDoZucia.setState(maszynaGumDoZucia.getStanNieMaMonety());
        } else {
            System.out.println("Ups, brak kulek gumowych!");
            maszynaGumDoZucia.setState(maszynaGumDoZucia.getStanBrakGum());
        }
    }

    @Override
    public String toString() {
        return "Guma sprzedana";
    }
}
