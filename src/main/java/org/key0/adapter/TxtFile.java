package org.key0.adapter;

import java.nio.file.Path;

public class TxtFile implements TextDocument {
    private final Path txtFilePath;
    private final FileFacade fileFacade;

    public TxtFile(Path txtFilePath, FileFacade fileFacade) {
        this.txtFilePath = txtFilePath;
        this.fileFacade = fileFacade;
    }

    @Override
    public String getPlainText() {
        return fileFacade.readText(txtFilePath);
    }
}
