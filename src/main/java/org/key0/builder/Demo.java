package org.key0.builder;

import org.key0.builder.builder.SpecSheetBuilder;
import org.key0.builder.builder.TankBuilder;
import org.key0.builder.director.Director;
import org.key0.builder.model.ArmoredVehicle;
import org.key0.builder.model.VehicleSpecSheet;

public class Demo {
    public static void main(String[] args) {
        Director director = new Director();
        TankBuilder tankBuilder = new TankBuilder();
        SpecSheetBuilder specBuilder = new SpecSheetBuilder();

        director.constructMainBattleTank(tankBuilder);
        ArmoredVehicle mbt = tankBuilder.getResult();
        System.out.println(mbt);

        director.constructTankDestroyer(tankBuilder);
        ArmoredVehicle destroyer = tankBuilder.getResult();
        System.out.println(destroyer);

        director.constructTankDestroyer(specBuilder);
        VehicleSpecSheet manual = specBuilder.getResult();
        System.out.println(manual.printManual());

        tankBuilder.reset();
        tankBuilder.setRole("Prototypowy Moździerz Samobieżny");
        tankBuilder.buildChassis("Kołowe 8x8");
        tankBuilder.installArmor(30);
        tankBuilder.installEngine(500);
        tankBuilder.mountMainGun("Moździerz automatyczny 120 mm");
        ArmoredVehicle mortar = tankBuilder.getResult();
        System.out.println(mortar);
    }
}
