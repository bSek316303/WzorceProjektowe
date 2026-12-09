package org.key0.factory.AbstractFactory.factory;

import org.key0.factory.AbstractFactory.flavor.DarkOatChocolateFlavor;
import org.key0.factory.AbstractFactory.flavor.Flavor;
import org.key0.factory.AbstractFactory.flavor.VeganTofuCheeseFlavor;
import org.key0.factory.AbstractFactory.frosting.AvocadoMousseFrosting;
import org.key0.factory.AbstractFactory.frosting.CoconutFrosting;
import org.key0.factory.AbstractFactory.frosting.Frosting;

public class VeganCakeIngredientFactory implements CakeIngredientFactory {
    @Override
    public Flavor createCheeseFlavor() { return new VeganTofuCheeseFlavor(); }

    @Override
    public Frosting createCheeseFrosting() { return new CoconutFrosting(); }

    @Override
    public Flavor createChocolateFlavor() { return new DarkOatChocolateFlavor(); }

    @Override
    public Frosting createChocolateFrosting() { return new AvocadoMousseFrosting(); }
}