package org.key0.builder.model;

import java.util.ArrayList;
import java.util.List;

public class VehicleSpecSheet {
    private final List<String> lines = new ArrayList<>();

    public void addLine(String line) {
        lines.add(line);
    }

    public String printManual() {
        return String.join("\n", lines) + "\n";
    }
}
