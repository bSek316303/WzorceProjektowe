package org.key0.decorator.Szyfr;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

public class FileDataSource implements DataSource {
    private final String filename;

    public FileDataSource(String filename) {
        this.filename = filename;
    }

    @Override
    public void writeData(String data) {
        try {
            Files.writeString(Path.of(filename), data, StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.err.println("Błąd zapisu do pliku: " + e.getMessage());
        }
    }

    @Override
    public String readData() {
        try {
            return Files.readString(Path.of(filename), StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.err.println("Błąd odczytu z pliku: " + e.getMessage());
            return "";
        }
    }

    @Override
    public String getSourceInfo() {
        return "Plik[" + filename + "]";
    }
}
