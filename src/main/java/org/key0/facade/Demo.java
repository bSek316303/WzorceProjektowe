package org.key0.facade;

import java.nio.file.Path;

// Ten wzorzec ucina nam pełną biblioteke dając nam jedynie elementy, których potrzebujemy jednocześnie ułatwiając korzystanie z takiej biblioteki

public class Demo {
    public static void main(String[] args) {
        FileFacade fileFacade = new FileFacadeImplementation();
        String content = fileFacade.readText(Path.of("src/main/java/org/key0/facade/Demo.java"));
        System.out.println(content);
    }
}
