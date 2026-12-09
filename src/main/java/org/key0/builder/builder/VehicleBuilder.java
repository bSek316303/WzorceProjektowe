package org.key0.builder.builder;

public interface VehicleBuilder {
    void reset();
    void setRole(String role);
    void buildChassis(String chassisType);
    void installArmor(int thicknessMm);
    void installEngine(int horsepower);
    void mountTurret(String turretType);
    void mountMainGun(String gun);
    void addOptics(String system);
}
