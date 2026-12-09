package org.key0.strategy.Bear;

public class AnimalHuntStrategy implements HuntStrategy {
    @Override
    public boolean hunt(){
        System.out.println("Hunting animals");
        return Math.random() % 4 == 0;
    }
}
