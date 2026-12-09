package org.key0.factory.AbstractFactory.model;

import org.key0.factory.AbstractFactory.factory.CakeIngredientFactory;

public class ChocolateCakeFA extends CakeFA {
    private final CakeIngredientFactory ingredientFactory;

    public ChocolateCakeFA(CakeIngredientFactory ingredientFactory) {
        this.ingredientFactory = ingredientFactory;
    }

    @Override
    public void prepare() {
        setFlavor(ingredientFactory.createChocolateFlavor());
        setFrosting(ingredientFactory.createChocolateFrosting());
        setLayers(2);
        System.out.println("Przygotowywanie: " + getName());
    }
}
