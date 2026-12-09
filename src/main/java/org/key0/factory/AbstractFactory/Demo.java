package org.key0.factory.AbstractFactory;

import org.key0.factory.AbstractFactory.model.CakeFA;

public class Demo {
    public static void main(String[] args) {
        CakeStore classicStore = new ClassicCakeStore();
        CakeStore veganStore = new VeganCakeStore();

        System.out.println("=== 1. ZAMÓWIENIE KLASYCZNEGO TORTU CZEKOLADOWEGO ===");
        CakeFA classicChoco = classicStore.orderCake("chocolate");
        System.out.println("Stan przed krojeniem: " + classicChoco);
        classicChoco.sliceCake(4);
        System.out.println("Stan po ukrojeniu 4 kawałków: " + classicChoco + "\n");

        System.out.println("=== 2. ZAMÓWIENIE WEGAŃSKIEGO SERNIKA ===");
        CakeFA veganCheese = veganStore.orderCake("cheese");
        veganCheese.sliceCake();
        System.out.println("Stan po ukrojeniu 1 kawałka: " + veganCheese + "\n");

        System.out.println("=== 3. TEST WALIDACJI (PRÓBA UKROJENIA ZBYT WIELU KAWAŁKÓW) ===");
        try {
            veganCheese.sliceCake(10);
        } catch (IllegalArgumentException e) {
            System.out.println("Złapano wyjątek: " + e.getMessage());
        }
    }
}
