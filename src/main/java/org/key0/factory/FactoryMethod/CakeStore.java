package org.key0.factory.FactoryMethod;

import org.key0.factory.Cake;

public abstract class CakeStore {
    public Cake orderCake(String type) {
        Cake cake = createCake(type);

        cake.prepare();
        cake.bake();
        cake.decorate();
        cake.box();

        return cake;
    }

    protected abstract Cake createCake(String type);
}
