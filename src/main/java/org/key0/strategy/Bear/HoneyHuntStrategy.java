package org.key0.strategy.Bear;

public class HoneyHuntStrategy implements HuntStrategy {
    @Override
    public boolean hunt() {
        System.out.println("Hunting honey");
        return Math.random() % 2 == 0;
    }
}
