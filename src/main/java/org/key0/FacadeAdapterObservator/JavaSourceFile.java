package org.key0.FacadeAdapterObservator;

import java.nio.file.Path;

public class JavaSourceFile {
    private final Path javaFilePath;

    public JavaSourceFile(Path javaFilePath) {
        this.javaFilePath = javaFilePath;
    }

    public Path getJavaFilePath() {
        return javaFilePath;
    }
}
