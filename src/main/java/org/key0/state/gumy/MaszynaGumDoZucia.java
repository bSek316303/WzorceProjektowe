package org.key0.state.gumy;

public class MaszynaGumDoZucia {
    State stanBrakGum;
    State stanNieMaMonety;
    State stanJestMoneta;
    State stanGumaSprzedana;
    State stanWygrana;

    State state;
    int count = 0;

    public MaszynaGumDoZucia(int liczbaGum) {
        stanBrakGum = new StanBrakGum(this);
        stanNieMaMonety = new StanNieMaMonety(this);
        stanJestMoneta = new StanJestMoneta(this);
        stanGumaSprzedana = new StanGumaSprzedana(this);
        stanWygrana = new StanWygrana(this);

        this.count = liczbaGum;
        if (liczbaGum > 0) {
            state = stanNieMaMonety;
        } else {
            state = stanBrakGum;
        }
    }

    public void wkladanieMonety() {
        state.wkladanieMonety();
    }

    public void zwracanieMonety() {
        state.zwracanieMonety();
    }

    public void przekrecanieGalki() {
        state.przekrecanieGalki();
        state.wydawanieGumy();
    }

    void wydajGume() {
        System.out.println("Guma wysuwa się z automatu");
        if (count > 0) {
            count = count - 1;
        }
    }

    public void napelnij(int count) {
        this.count += count;
        System.out.println("Automat został uzupełniony. Liczba gum: " + this.count);
        if (this.count > 0) {
            state = stanNieMaMonety;
        }
    }

    void setState(State state) {
        this.state = state;
    }

    public State getState() {
        return state;
    }

    public int getCount() {
        return count;
    }

    public State getStanBrakGum() {
        return stanBrakGum;
    }

    public State getStanNieMaMonety() {
        return stanNieMaMonety;
    }

    public State getStanJestMoneta() {
        return stanJestMoneta;
    }

    public State getStanGumaSprzedana() {
        return stanGumaSprzedana;
    }

    public State getStanWygrana() {
        return stanWygrana;
    }

    @Override
    public String toString() {
        return "MaszynaGumDoZucia{" + "stan=" + state + ", liczbaGum=" + count + '}';
    }
}
