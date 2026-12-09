package org.key0.factory.CakeFactory;

import org.key0.factory.Cake;
import org.key0.factory.CarrotCake;
import org.key0.factory.CheeseCake;
import org.key0.factory.ChocolateCake;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class SimpleCakeFactory {
    private static final Map<String, Supplier<Cake>> STRATEGIES = new HashMap<>();

    static {
        STRATEGIES.put("cheese", () -> new CheeseCake(1, "cream cheese frosting"));
        STRATEGIES.put("chocolate", () -> new ChocolateCake(1, "chocolate frosting"));
        STRATEGIES.put("carrot", () -> new CarrotCake(1, "carrot cream frosting"));
    }

    public static void registerCake(String type, Supplier<Cake> strategy) {
        STRATEGIES.put(type.toLowerCase(), strategy);
    }

    public static Cake createCake(String type) {
        if (type == null || !STRATEGIES.containsKey(type.toLowerCase())) {
            throw new IllegalArgumentException("Nieznany rodzaj ciasta: " + type);
        }
        return STRATEGIES.get(type.toLowerCase()).get();
    }
}

//Rozumiem, że powinienem zrobić osobne pliki do tych klas i interface'u, aczkolwiek w ramach laboratorium zrobiłem to w jednym pliku, w celu uproszczenia sprawdzania kodu.

interface CakeCreationStrategy {
    Cake create();
}

class CheeseCakeStrategy implements CakeCreationStrategy {
    @Override
    public Cake create() {
        return new CheeseCake(1, "cream cheese frosting");
    }
}

class ChocolateCakeStrategy implements CakeCreationStrategy {
    @Override
    public Cake create() {
        return new ChocolateCake(1, "chocolate frosting");
    }
}

class CarrotCakeStrategy implements CakeCreationStrategy {
    @Override
    public Cake create() {
        return new CarrotCake(1, "carrot cream frosting");
    }
}
