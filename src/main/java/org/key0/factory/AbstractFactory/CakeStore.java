package org.key0.factory.AbstractFactory;

import org.key0.factory.AbstractFactory.model.CakeFA;

public abstract class CakeStore {
    public CakeFA orderCake(String type) {
        CakeFA cake = createCake(type);

        if (cake == null) {
            throw new IllegalArgumentException("Nieznany rodzaj ciasta: " + type);
        }

        cake.prepare();
        cake.bake();
        cake.decorate();
        cake.box();

        return cake;
    }

    protected abstract CakeFA createCake(String type);
}
