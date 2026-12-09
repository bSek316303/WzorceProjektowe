package org.key0.iterator;

public enum Rola {
    ZAWODNIK("Zawodnik"),
    SZTAB_TRENERSKI("Sztab trenerski"),
    SZTAB_MEDYCZNY("Sztab medyczny");

    private final String opis;

    Rola(String opis) {
        this.opis = opis;
    }

    public String getOpis() {
        return opis;
    }
}
