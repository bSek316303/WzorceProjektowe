package org.key0.builder.director;

import org.key0.builder.builder.VehicleBuilder;

public class Director {
    public void constructMainBattleTank(VehicleBuilder builder) {
        builder.reset();
        builder.setRole("Czołg Podstawowy (MBT)");
        builder.buildChassis("Gąsienicowe ciężkie (7 par kół nośnych)");
        builder.installArmor(750);
        builder.installEngine(1500);
        builder.mountTurret("Wieża spawana z pancerzem kompozytowym");
        builder.mountMainGun("Armata gładkolufowa 120 mm L/55");
        builder.addOptics("Termowizja 3. generacji");
        builder.addOptics("System obrony aktywnej (APS)");
    }

    public void constructTankDestroyer(VehicleBuilder builder) {
        builder.reset();
        builder.setRole("Niszczyciel Czołgów (Bezwieżowy)");
        builder.buildChassis("Gąsienicowe niskoprofilowe");
        builder.installArmor(300);
        builder.installEngine(800);
        // Pomijamy builder.mountTurret() — brak wieży oznacza montaż działa w kadłubie
        builder.mountMainGun("Długolufowa armata przeciwpancerna 128 mm PaK");
        builder.addOptics("Dalmierz laserowy dalekiego zasięgu");
        builder.addOptics("Siatka maskująca multispektralna");
    }

    public void constructLightReconTank(VehicleBuilder builder) {
        builder.reset();
        builder.setRole("Czołg Lekki / Rozpoznawczy");
        builder.buildChassis("Gąsienicowe lekkie (pływające)");
        builder.installArmor(60);
        builder.installEngine(600);
        builder.mountTurret("Lekka wieża dwuosobowa");
        builder.mountMainGun("Armata automatyczna 40 mm + PPK");
        builder.addOptics("Radar pola walki");
    }
}
