package org.key0.factory.CakeFactory;

import org.key0.factory.Cake;

public class CakeStore {
    public Cake orderCake(String type) {
        Cake cake = SimpleCakeFactory.createCake(type);

        cake.prepare();
        cake.bake();
        cake.decorate();
        cake.box();

        return cake;
    }
}
