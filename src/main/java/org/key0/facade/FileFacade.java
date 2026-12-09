package org.key0.facade;

import java.nio.file.Path;

public interface FileFacade {
    public String readText(Path path);
    void writeText(String filePath, String content);
}
