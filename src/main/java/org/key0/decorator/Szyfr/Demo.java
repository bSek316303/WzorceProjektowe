package org.key0.decorator.Szyfr;

public class Demo {
    public static void main(String[] args) {
        String secretMessage = "Tajne dane finansowe: Przychód Q4 = 1 250 000 PLN. "
                + "Powtarzający się tekst dla lepszej kompresji: AAAAAAAAAAAAAAAAAAAAA!";

        DataSource secureStorage = new LoggingDecorator(
                new ChecksumDecorator(
                        new EncryptionDecorator(
                                new CompressionDecorator(
                                        new FileDataSource("dane_projektu.dat")
                                ), 42
                        )
                )
        );

        System.out.println("Konfiguracja potoku: " + secureStorage.getSourceInfo());
        System.out.println("--------------------------------------------------");

        secureStorage.writeData(secretMessage);

        DataSource rawFile = new FileDataSource("dane_projektu.dat");
        System.out.println("\nSurowa zawartość pliku na dysku:\n" + rawFile.readData());
        System.out.println("--------------------------------------------------");

        String decodedMessage = secureStorage.readData();
        System.out.println("\nOdczytana treść po przejściu przez dekoratory:\n" + decodedMessage);
    }
}
