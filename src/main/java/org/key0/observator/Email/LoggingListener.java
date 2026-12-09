package org.key0.observator.Email;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class LoggingListener implements EventListener {
    private String message;
    private String logFilePath;

    public LoggingListener(String logFilename, String message) {
        this.logFilePath = System.getProperty("user.home") + java.io.File.separator + "Desktop" + java.io.File.separator + logFilename;
        this.message = message;
    }

    @Override
    public void update(String filename) {
        String logMessage = message.replace("%s", filename) + System.lineSeparator();
        writeToFile(logMessage);
    }

    public void writeToFile(String logMessage) {
        try {
            Path path = Path.of(logFilePath);
            Files.writeString(
                    path,
                    logMessage + System.lineSeparator(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
            System.out.println("Zapisano log do pliku: " + logFilePath);
        } catch (IOException e) {
            System.err.println("Błąd podczas zapisu do pliku logów: " + e.getMessage());
        }
    }
}
