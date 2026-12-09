package org.key0.builder.builder;
import org.key0.builder.model.ArmoredVehicle;

public class TankBuilder implements VehicleBuilder {
    private ArmoredVehicle vehicle;

    public TankBuilder() {
        this.reset();
    }

    @Override
    public void reset() {
        this.vehicle = new ArmoredVehicle();
    }

    @Override
    public void setRole(String role) {
        vehicle.setRole(role);
    }

    @Override
    public void buildChassis(String chassisType) {
        vehicle.setChassis(chassisType);
    }

    @Override
    public void installArmor(int thicknessMm) {
        vehicle.setArmorMm(thicknessMm);
    }

    @Override
    public void installEngine(int horsepower) {
        vehicle.setEngineHp(horsepower);
    }

    @Override
    public void mountTurret(String turretType) {
        vehicle.setTurret(turretType);
    }

    @Override
    public void mountMainGun(String gun) {
        vehicle.setMainGun(gun);
    }

    @Override
    public void addOptics(String system) {
        vehicle.addOptics(system);
    }

    public ArmoredVehicle getResult() {
        ArmoredVehicle product = this.vehicle;
        this.reset();
        return product;
    }
}
