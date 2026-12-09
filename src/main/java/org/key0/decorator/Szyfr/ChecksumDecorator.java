package org.key0.decorator.Szyfr;

public class ChecksumDecorator extends DataSourceDecorator {

    public ChecksumDecorator(DataSource source) {
        super(source);
    }

    @Override
    public void writeData(String data) {
        int checksum = data.hashCode();
        super.writeData(checksum + "|" + data);
    }

    @Override
    public String readData() {
        String raw = super.readData();
        String[] parts = raw.split("\\|", 2);
        if (parts.length < 2) {
            throw new IllegalStateException("Uszkodzony format danych (brak sumy kontrolnej)!");
        }
        int expectedHash = Integer.parseInt(parts[0]);
        String actualData = parts[1];

        if (actualData.hashCode() != expectedHash) {
            throw new SecurityException("Błąd integralności danych! Dane zostały zmodyfikowane.");
        }
        return actualData;
    }

    @Override
    public String getSourceInfo() {
        return "SumaKontrolna -> " + super.getSourceInfo();
    }
}