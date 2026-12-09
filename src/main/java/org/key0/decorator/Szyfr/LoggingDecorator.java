package org.key0.decorator.Szyfr;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class LoggingDecorator extends DataSourceDecorator {
    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");

    public LoggingDecorator(DataSource source) {
        super(source);
    }

    @Override
    public void writeData(String data) {
        System.out.println("[LOG " + LocalTime.now().format(TIME_FMT) + "] Zapisywanie " + data.length() + " znaków...");
        super.writeData(data);
    }

    @Override
    public String readData() {
        System.out.println("[LOG " + LocalTime.now().format(TIME_FMT) + "] Odczytywanie danych...");
        return super.readData();
    }

    @Override
    public String getSourceInfo() {
        return "Logger -> " + super.getSourceInfo();
    }
}
