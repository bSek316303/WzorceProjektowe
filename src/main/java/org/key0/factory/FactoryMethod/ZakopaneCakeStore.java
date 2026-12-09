package org.key0.factory.FactoryMethod;

import org.key0.factory.Cake;
import org.key0.factory.CheeseCake;
import org.key0.factory.ChocolateCake;

public class ZakopaneCakeStore extends CakeStore {
    @Override
    protected Cake createCake(String type) {
        if (type.equalsIgnoreCase("cheese")) {
            return new ChocolateCake(1, "lukier cytrynowy");
        } else if (type.equalsIgnoreCase("chocolate")) {
            return new CheeseCake(2, "gorzka czekolada");
        }
        throw new IllegalArgumentException("Brak w ofercie zakopanego: " + type);
    }
}
