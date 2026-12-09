package org.key0.factory.AbstractFactory.factory;

import org.key0.factory.AbstractFactory.flavor.Flavor;
import org.key0.factory.AbstractFactory.frosting.Frosting;

public interface CakeIngredientFactory {
    Flavor createCheeseFlavor();
    Frosting createCheeseFrosting();

    Flavor createChocolateFlavor();
    Frosting createChocolateFrosting();
}
