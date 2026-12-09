package org.key0.singleton.FabrykaCzekolady;

public class Demo{
    public static void main(String[] args) {
        Kociol kociol1 = Kociol.pobierzInstancje();
        kociol1.wypelnij();
        kociol1.ugotuj();

        Kociol kociol2 = Kociol.pobierzInstancje();

        System.out.println("Czy kociol1 i kociol2 to ta sama instancja? " + (kociol1 == kociol2));

        kociol2.wypelnij();

        kociol1.oproznij();
        kociol2.wypelnij();
        kociol2.ugotuj();
        kociol1.oproznij();
    }
}
