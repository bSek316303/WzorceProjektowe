package org.key0.FacadeAdapterObservator;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileFacadeImplementation implements FileFacade {
    @Override
    public String readText(Path path) {
        StringBuilder content = new StringBuilder();

        try (InputStream in = Files.newInputStream(path);
             BufferedReader reader = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return content.toString();
    }

    @Override
    public void writeText(String filePath, String content) {
        try (OutputStream out = new FileOutputStream(filePath);
             OutputStreamWriter osw = new OutputStreamWriter(out, StandardCharsets.UTF_8);
             BufferedWriter writer = new BufferedWriter(osw)) {

            writer.write(content);
        } catch (IOException e) {
            throw new RuntimeException("Błąd zapisu pliku: " + filePath, e);
        }
    }
}
