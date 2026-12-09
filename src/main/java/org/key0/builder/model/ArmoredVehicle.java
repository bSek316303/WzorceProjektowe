package org.key0.builder.model;

import java.util.ArrayList;
import java.util.List;

public class ArmoredVehicle {
    private String role = "Nieokreślony pojazd";
    private String chassis;
    private int armorMm;
    private int engineHp;
    private String turret;
    private String mainGun;
    private final List<String> optics = new ArrayList<>();

    public void setRole(String role) { this.role = role; }
    public void setChassis(String chassis) { this.chassis = chassis; }
    public void setArmorMm(int armorMm) { this.armorMm = armorMm; }
    public void setEngineHp(int engineHp) { this.engineHp = engineHp; }
    public void setTurret(String turret) { this.turret = turret; }
    public void setMainGun(String mainGun) { this.mainGun = mainGun; }
    public void addOptics(String system) { this.optics.add(system); }

    @Override
    public String toString() {
        String turretInfo = (turret != null) ? turret : "BRAK (kazamata / kadłub stały)";
        String opticsInfo = optics.isEmpty() ? "Podstawowe" : String.join(", ", optics);

        return "=== " + role.toUpperCase() + " ===\n" +
                "  Podwozie:   " + chassis + "\n" +
                "  Pancerz:    " + armorMm + " mm\n" +
                "  Silnik:     " + engineHp + " KM\n" +
                "  Wieża:      " + turretInfo + "\n" +
                "  Uzbrojenie: " + mainGun + "\n" +
                "  Systemy:    " + opticsInfo + "\n";
    }
}
