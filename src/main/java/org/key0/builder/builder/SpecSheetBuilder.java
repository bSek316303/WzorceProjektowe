package org.key0.builder.builder;

import org.key0.builder.model.VehicleSpecSheet;

public class SpecSheetBuilder implements VehicleBuilder {
    private VehicleSpecSheet sheet;
    private boolean hasTurret;

    public SpecSheetBuilder() {
        this.reset();
    }

    @Override
    public void reset() {
        this.sheet = new VehicleSpecSheet();
        this.hasTurret = false;
    }

    @Override
    public void setRole(String role) {
        sheet.addLine("[DOKUMENTACJA TECHNICZNA: " + role + "]");
    }

    @Override
    public void buildChassis(String chassisType) {
        sheet.addLine("- Układ jezdny: " + chassisType + ".");
    }

    @Override
    public void installArmor(int thicknessMm) {
        sheet.addLine("- Ochrona balistyczna do " + thicknessMm + " mm RHA.");
    }

    @Override
    public void installEngine(int horsepower) {
        sheet.addLine("- Jednostka napędowa o mocy " + horsepower + " KM.");
    }

    @Override
    public void mountTurret(String turretType) {
        this.hasTurret = true;
        sheet.addLine("- Obrotowa wieża typu: " + turretType + " (pole ostrzału 360°).");
    }

    @Override
    public void mountMainGun(String gun) {
        String note = hasTurret
                ? "w wieży"
                : "w nieruchomej kazamacie (ograniczony kąt ostrzału)";
        sheet.addLine("- Uzbrojenie główne: " + gun + " zamontowane " + note + ".");
    }

    @Override
    public void addOptics(String system) {
        sheet.addLine("- Wyposażenie dodatkowe: " + system + ".");
    }

    public VehicleSpecSheet getResult() {
        VehicleSpecSheet product = this.sheet;
        this.reset();
        return product;
    }
}
