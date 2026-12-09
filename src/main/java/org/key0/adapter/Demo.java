package org.key0.adapter;

import java.nio.file.Path;
import java.util.List;

public class Demo {
    public static void main(String[] args){
        FileFacade facade = new FileFacadeImplementation();

        TextDocument normalTxt = new TxtFile(Path.of("notatki.txt"), facade);

        // 2. Plik .java — wymaga Adaptera, żeby udawać TextDocument
        JavaSourceFile rawJava = new JavaSourceFile(Path.of("src/main/java/org/key0/facade/Demo.java"));
        TextDocument adaptedJava = new JavaToTxtAdapter(rawJava, facade);

        // 3. Klient traktuje oba obiekty identycznie (polimorfizm)
        List<TextDocument> documents = List.of(normalTxt, adaptedJava);

        for (TextDocument doc : documents) {
            System.out.println(doc.getPlainText());
        }
    }
}
