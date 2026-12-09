package org.key0.factory.AbstractFactory.factory;

import org.key0.factory.AbstractFactory.flavor.ClassicCheeseFlavor;
import org.key0.factory.AbstractFactory.flavor.Flavor;
import org.key0.factory.AbstractFactory.flavor.MilkChocolateFlavor;
import org.key0.factory.AbstractFactory.frosting.ButterGanacheFrosting;
import org.key0.factory.AbstractFactory.frosting.CreamCheeseFrosting;
import org.key0.factory.AbstractFactory.frosting.Frosting;

public class ClassicCakeIngredientFactory implements CakeIngredientFactory {
    @Override
    public Flavor createCheeseFlavor() { return new ClassicCheeseFlavor(); }

    @Override
    public Frosting createCheeseFrosting() { return new CreamCheeseFrosting(); }

    @Override
    public Flavor createChocolateFlavor() { return new MilkChocolateFlavor(); }

    @Override
    public Frosting createChocolateFrosting() { return new ButterGanacheFrosting(); }
}
