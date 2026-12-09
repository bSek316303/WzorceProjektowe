package org.key0.strategy.Bear;

public class Demo {
    public static void main(String args[]){
        Bear bear = new Bear();
        FishHuntStrategy fishHuntStrategy = new FishHuntStrategy();
        bear.hunt(fishHuntStrategy);
    }
}
