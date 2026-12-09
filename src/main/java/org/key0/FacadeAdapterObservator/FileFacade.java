package org.key0.FacadeAdapterObservator;

import java.nio.file.Path;

public interface FileFacade {
    public String readText(Path path);
    void writeText(String filePath, String content);
}
