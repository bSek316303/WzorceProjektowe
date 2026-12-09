package org.key0.strategy;

public class Bear {
    public boolean hunt(HuntStrategy strategy){
        return strategy.hunt();
    }
}
