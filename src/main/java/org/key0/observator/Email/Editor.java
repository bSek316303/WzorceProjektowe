package org.key0.observator.Email;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class Editor {
    public EventManager events;
    private Path file;

    public Editor() {
        this.events = new EventManager();
    }

    public void openFile(String filePath) {
        this.file = Path.of(filePath);
        events.notify("open", file.getFileName().toString());
    }

    public void saveFile() {
        try {
            if (file != null) {
                Files.writeString(file, "Treść pliku", StandardOpenOption.CREATE, StandardOpenOption.APPEND);
                events.notify("save", file.getFileName().toString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
