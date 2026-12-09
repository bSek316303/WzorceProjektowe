package org.key0.strategy.Bear;

public class FishHuntStrategy implements HuntStrategy {
    @Override
    public boolean hunt() {
        System.out.println("Hunting fishes");
        return Math.random() % 3 == 0;
    }
}
