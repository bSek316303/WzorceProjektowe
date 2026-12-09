package org.key0.adapter;

// Adapter implementuje interfejs docelowy (TextDocument),
// a w środku trzyma adaptowany obiekt (JavaSourceFile) oraz Twoją Fasadę.
public class JavaToTxtAdapter implements TextDocument {
    private final JavaSourceFile javaFile;
    private final FileFacade fileFacade;

    public JavaToTxtAdapter(JavaSourceFile javaFile, FileFacade fileFacade) {
        this.javaFile = javaFile;
        this.fileFacade = fileFacade;
    }

    @Override
    public String getPlainText() {
        // Adapter tłumaczy wywołanie getPlainText() na wywołanie Fasady
        String rawCode = fileFacade.readText(javaFile.getJavaFilePath());

        // Opcjonalnie: możesz tu dodać prostą transformację, np. nagłówek .txt
        return "=== EKSPORT DO TXT ===\n" + rawCode;
    }
}
