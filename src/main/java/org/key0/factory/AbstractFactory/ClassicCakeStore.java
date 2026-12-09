package org.key0.factory.AbstractFactory;

import org.key0.factory.AbstractFactory.factory.CakeIngredientFactory;
import org.key0.factory.AbstractFactory.factory.ClassicCakeIngredientFactory;
import org.key0.factory.AbstractFactory.model.CakeFA;
import org.key0.factory.AbstractFactory.model.CheeseCakeFA;
import org.key0.factory.AbstractFactory.model.ChocolateCakeFA;

public class ClassicCakeStore extends CakeStore {
    @Override
    protected CakeFA createCake(String type) {
        CakeFA cake = null;
        CakeIngredientFactory factory = new ClassicCakeIngredientFactory();

        if (type.equalsIgnoreCase("cheese")) {
            cake = new CheeseCakeFA(factory);
            cake.setName("Sernik Klasyczny");
        } else if (type.equalsIgnoreCase("chocolate")) {
            cake = new ChocolateCakeFA(factory);
            cake.setName("Tort Czekoladowy Klasyczny");
        }
        return cake;
    }
}
