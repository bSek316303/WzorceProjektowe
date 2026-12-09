package org.key0.FacadeAdapterObservator;

import java.nio.file.Path;

public class Demo {
    public static void main(String[] args) {
        // 1. FASADA: upraszcza niskopoziomowy odczyt i zapis plików
        FileFacade facade = new FileFacadeImplementation();

        // 2. ADAPTER: dostosowuje plik .java do interfejsu TextDocument
        JavaSourceFile javaFile = new JavaSourceFile(Path.of("src/main/java/org/key0/facade/Demo.java"));
        TextDocument adaptedDocument = new JavaToTxtAdapter(javaFile, facade);

        // 3. OBSERWATOR: reaguje na sygnał użytkownika i wykonuje eksport
        SaveEventPublisher publisher = new SaveEventPublisher();
        SaveListener exportObserver = new JavaToTxtExportObserver(
                adaptedDocument,
                facade,
                "Demo_kopia.txt"
        );

        // Rejestracja obserwatora i start nasłuchiwania
        publisher.subscribe(exportObserver);
        publisher.startListening();
    }
}