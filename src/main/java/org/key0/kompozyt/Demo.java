package org.key0.kompozyt;

public class Demo {
    public static void main(String[] args) {
        ElementOrganizacji calaFirma = new Dzial("TechCorp S.A.");
        ElementOrganizacji dzialIT = new Dzial("Dział IT");
        ElementOrganizacji dzialMarketingu = new Dzial("Dział Marketingu");

        ElementOrganizacji zespolBackend = new Dzial("Zespół Backend");
        zespolBackend.dodaj(new Pracownik("Jan Kowalski", "Senior Java Dev", 18000));
        zespolBackend.dodaj(new Pracownik("Anna Nowak", "Mid Java Dev", 13000));
        zespolBackend.dodaj(new Urzadzenie("Serwer Produkcyjny AWS", "SRV-01", 4500));
        zespolBackend.dodaj(new Urzadzenie("MacBook Pro M3 (x2)", "MBP-992", 1200));

        ElementOrganizacji zespolBazDanych = new Dzial("Zespół Baz Danych");
        zespolBazDanych.dodaj(new Pracownik("Tomasz Wójcik", "DBA Specialist", 16000));
        zespolBazDanych.dodaj(new Urzadzenie("Klaster Oracle DB", "ORA-774", 3200));

        zespolBackend.dodaj(zespolBazDanych);

        dzialIT.dodaj(new Pracownik("Piotr Wiśniewski", "IT Manager", 20000));
        dzialIT.dodaj(new Urzadzenie("Ekspres do kawy IT", "CAFE-01", 300));
        dzialIT.dodaj(zespolBackend);

        dzialMarketingu.dodaj(new Pracownik("Katarzyna Zielińska", "SEO Specialist", 9000));
        dzialMarketingu.dodaj(new Urzadzenie("Licencja Adobe Creative Cloud", "SUB-441", 400));

        calaFirma.dodaj(dzialIT);
        calaFirma.dodaj(dzialMarketingu);
        calaFirma.dodaj(new Pracownik("Marek Prezes", "CEO", 30000));

        System.out.println("=== RAPORT CAŁEJ FIRMY ===");
        DzialHR hrFirma = new DzialHR(calaFirma);
        hrFirma.drukujRaport();

        System.out.println("\n=== RAPORT TYLKO DLA ZESPOŁU BACKEND ===");
        DzialHR hrBackend = new DzialHR(zespolBackend);
        hrBackend.drukujRaport();
    }
}
