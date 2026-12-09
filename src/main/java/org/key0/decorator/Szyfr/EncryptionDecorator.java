package org.key0.decorator.Szyfr;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class EncryptionDecorator extends DataSourceDecorator {
    private final byte key;

    public EncryptionDecorator(DataSource source, int secretKey) {
        super(source);
        this.key = (byte) secretKey;
    }

    @Override
    public void writeData(String data) {
        super.writeData(encode(data));
    }

    @Override
    public String readData() {
        return decode(super.readData());
    }

    private String encode(String data) {
        byte[] bytes = data.getBytes(StandardCharsets.UTF_8);
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] ^= key; // Proste szyfrowanie XOR z kluczem
        }
        return Base64.getEncoder().encodeToString(bytes);
    }

    private String decode(String data) {
        byte[] bytes = Base64.getDecoder().decode(data);
        for (int i = 0; i < bytes.length; i++) {
            bytes[i] ^= key;
        }
        return new String(bytes, StandardCharsets.UTF_8);
    }

    @Override
    public String getSourceInfo() {
        return "Szyfrowanie(XOR) -> " + super.getSourceInfo();
    }
}
