package org.key0.factory.AbstractFactory.model;

import org.key0.factory.AbstractFactory.factory.CakeIngredientFactory;
import org.key0.factory.Cake;

public class CheeseCakeFA extends CakeFA {
    private final CakeIngredientFactory ingredientFactory;

    public CheeseCakeFA(CakeIngredientFactory ingredientFactory) {
        this.ingredientFactory = ingredientFactory;
    }

    @Override
    public void prepare() {
        setFlavor(ingredientFactory.createCheeseFlavor());
        setFrosting(ingredientFactory.createCheeseFrosting());
        setLayers(1);
        System.out.println("Przygotowywanie: " + getName());
    }
}
