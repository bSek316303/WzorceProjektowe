package org.key0.factory.CakeFactory;

import org.key0.factory.Cake;
import org.key0.factory.ChocolateCake;

public class Demo {
    public static void main(String[] args) {
        CakeStore store = new CakeStore();

        System.out.println("=== ZAMÓWIENIE 1 ===");
        Cake cake1 = store.orderCake("Cheese");
        System.out.println("Wydano: " + cake1.getName() + "\n");

        System.out.println("=== ZAMÓWIENIE 2 ===");
        Cake cake2 = store.orderCake("chocolate");
        System.out.println("Wydano: " + cake2.getName() + "\n");

        System.out.println("=== ZAMÓWIENIE 3 (NOWA STRATEGIA W LOCIE) ===");
        SimpleCakeFactory.registerCake("wedding_chocolate", () -> new ChocolateCake(3, "white ganache"));
        Cake cake3 = store.orderCake("wedding_chocolate");
        System.out.println("Wydano: " + cake3.getName() + "\n");

        System.out.println("=== ZAMÓWIENIE 4 (BŁĄD) ===");
        try {
            store.orderCake("strawberry");
        } catch (IllegalArgumentException e) {
            System.out.println("Błąd zamówienia: " + e.getMessage());
        }
    }
}
