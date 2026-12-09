package org.key0.factory.FactoryMethod;

import org.key0.factory.Cake;

public class Demo {
    public static void main(String[] args) {
        CakeStore warsawStore = new WarsawCakeStore();
        CakeStore krakowStore = new ZakopaneCakeStore();

        Cake c1 = warsawStore.orderCake("cheese");
        Cake c2 = krakowStore.orderCake("cheese");
    }
}
