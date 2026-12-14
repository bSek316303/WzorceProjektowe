package org.key0.command.example;

public class PolecenieJedzNaPietro implements Polecenie {
    private Winda winda;
    private int pietroDocelowe;
    private int pietroPoprzednie;
    public PolecenieJedzNaPietro(Winda winda, int pietroDocelowe) {
        this.winda = winda;
        this.pietroDocelowe = pietroDocelowe;
    }
    @Override
    public void wykonaj() {
        this.pietroPoprzednie = winda.getPietro();
        winda.jedzNa(pietroDocelowe);
    }

    @Override
    public void wycofaj() {
        winda.jedzNa(pietroPoprzednie);
    }
}
