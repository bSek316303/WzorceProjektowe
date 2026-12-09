package org.key0.factory.FactoryMethod;

import org.key0.factory.Cake;
import org.key0.factory.CheeseCake;
import org.key0.factory.ChocolateCake;

public class WarsawCakeStore extends CakeStore {
    @Override
    protected Cake createCake(String type) {
        if (type.equalsIgnoreCase("cheese")) {
            return new CheeseCake(1, "kratka z ciasta i rodzynki");
        } else if (type.equalsIgnoreCase("chocolate")) {
            return new ChocolateCake(1, "krem śmietankowy");
        }
        throw new IllegalArgumentException("Brak w ofercie warszawy: " + type);
    }
}
