package org.key0.state.gumy;

public class Demo {
    public static void main(String[] args) {
        MaszynaGumDoZucia maszyna = new MaszynaGumDoZucia(15);
        System.out.println(maszyna);

        maszyna.wkladanieMonety();
        maszyna.przekrecanieGalki();
        System.out.println(maszyna);

        maszyna.wkladanieMonety();
        maszyna.zwracanieMonety();
        maszyna.przekrecanieGalki();
        System.out.println(maszyna);

        for (int i = 0; i < 10; i++) {
            maszyna.wkladanieMonety();
            maszyna.przekrecanieGalki();
            System.out.println(maszyna);
        }

        maszyna.napelnij(10);
        System.out.println(maszyna);

        maszyna.wkladanieMonety();
        maszyna.przekrecanieGalki();
        System.out.println(maszyna);
    }
}
