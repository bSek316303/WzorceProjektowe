package org.key0.command.example;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class KontrolerWindy {
    private Queue<Polecenie> kolejkaZadan = new LinkedList<>();
    private Deque<Polecenie> historia = new ArrayDeque<>();

    public void dodajPolecenie(Polecenie polecenie) {
        kolejkaZadan.offer(polecenie);
        System.out.println("Dodano nowe polecenie do kolejki.");
    }

    public void wykonajNastepne() {
        Polecenie polecenie = kolejkaZadan.poll();

        if (polecenie != null) {
            polecenie.wykonaj();
            historia.push(polecenie);
        } else {
            System.out.println("Brak oczekujących poleceń.");
        }
    }

    public void wykonajWszystkie() {
        while (!kolejkaZadan.isEmpty()) {
            wykonajNastepne();
        }
    }

    public void cofnijOstatnie() {
        if (!historia.isEmpty()) {
            Polecenie ostatnie = historia.pop();
            ostatnie.wycofaj();
        } else {
            System.out.println("Brak poleceń do cofnięcia.");
        }
    }
}
