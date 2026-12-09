package org.key0.FacadeAdapterObservator;

public class JavaToTxtExportObserver implements SaveListener {
    private final TextDocument sourceDocument; // Tu wpinamy nasz Adapter!
    private final FileFacade fileFacade;     // Tu wpinamy naszą Fasadę!
    private final String outputTxtPath;

    public JavaToTxtExportObserver(TextDocument sourceDocument, FileFacade fileFacade, String outputTxtPath) {
        this.sourceDocument = sourceDocument;
        this.fileFacade = fileFacade;
        this.outputTxtPath = outputTxtPath;
    }

    @Override
    public void onSave() {
        // 1. Adapter odczytuje i formatuje kod z pliku .java
        String contentToSave = sourceDocument.getPlainText();

        // 2. Fasada zapisuje wynik do fizycznego pliku .txt
        fileFacade.writeText(outputTxtPath, contentToSave);

        System.out.println("[Observer] Przepisano zawartość do pliku: " + outputTxtPath);
    }
}
